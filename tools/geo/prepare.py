"""Prepare Natural Earth lines and an Overpass city export for mapsforge.

Usage: python tools/geo/prepare.py boundaries.zip coastline.zip cities.json output.osm
Requires pyshp. The input city export must use Overpass `nwr[place=city]; out center;`.
"""
import json
import gzip
import math
import sys
import tempfile
import unicodedata
import zipfile
from pathlib import Path
from xml.sax.saxutils import quoteattr

import shapefile


def city_key(name):
    return " ".join(unicodedata.normalize("NFKC", name).casefold().split())


def city_distance_km(a, b):
    lat1, lon1 = a
    lat2, lon2 = b
    mean_lat = math.radians((lat1 + lat2) / 2)
    return 111.2 * math.hypot(lat1 - lat2, (lon1 - lon2) * math.cos(mean_lat))


def unique_cities(cities):
    """Collapse overlapping OSM node/way/relation representations of a city."""
    priority = {"relation": 0, "way": 1, "node": 2}
    candidates = []
    for city in cities:
        tags = city.get("tags", {})
        center = city if city["type"] == "node" else city.get("center", {})
        name = tags.get("name:en") or tags.get("name:latin") or tags.get("name")
        if not name or "lat" not in center or "lon" not in center:
            continue
        lat, lon = round(center["lat"], 3), round(center["lon"], 3)
        if abs(lat) <= 85.051:
            candidates.append((priority.get(city["type"], 3), city_key(name), lat, lon, name))

    kept = []
    for candidate in sorted(candidates):
        _, key, lat, lon, _ = candidate
        if any(key == other[1] and city_distance_km((lat, lon), (other[2], other[3])) < 2
               for other in kept):
            continue
        kept.append(candidate)
    return [(lat, lon, name) for _, _, lat, lon, name in kept]


def main():
    borders, coast, cities_file, output = map(Path, sys.argv[1:])
    if cities_file.suffix == ".gz":
        with gzip.open(cities_file, "rt", encoding="utf-8") as source:
            cities = json.load(source)["elements"]
    else:
        cities = json.loads(cities_file.read_text(encoding="utf-8"))["elements"]
    with tempfile.TemporaryDirectory() as temp, output.open("w", encoding="utf-8") as out:
        out.write('<?xml version="1.0" encoding="UTF-8"?>\n<osm version="0.6" generator="wortwechsel-geo">\n')
        node_id = 1
        unique = unique_cities(cities)
        city_count = len(unique)
        for lat, lon, name in unique:
            out.write(f'<node id="{node_id}" version="1" timestamp="2026-01-01T00:00:00Z" lat="{lat:.3f}" lon="{lon:.3f}"><tag k="place" v="city"/><tag k="name" v={quoteattr(name)}/></node>\n')
            node_id += 1
        ways = []
        for archive, tag in ((borders, "boundary"), (coast, "natural")):
            folder = Path(temp) / tag
            folder.mkdir()
            with zipfile.ZipFile(archive) as z:
                z.extractall(folder)
            reader = shapefile.Reader(shp=str(next(folder.glob("*.shp"))))
            for shape in reader.iterShapes():
                parts = list(shape.parts) + [len(shape.points)]
                for start, end in zip(parts, parts[1:]):
                    refs = []
                    for lon, lat in shape.points[start:end]:
                        # Web Mercator cannot represent the poles.
                        lat = max(-85.051, min(85.051, lat))
                        out.write(f'<node id="{node_id}" version="1" timestamp="2026-01-01T00:00:00Z" lat="{lat}" lon="{lon}"/>\n')
                        refs.append(node_id)
                        node_id += 1
                    if len(refs) >= 2:
                        ways.append((tag, refs))
            reader.close()
        for way_id, (tag, refs) in enumerate(ways, 1):
            out.write(f'<way id="{way_id}" version="1" timestamp="2026-01-01T00:00:00Z">')
            for ref in refs:
                out.write(f'<nd ref="{ref}"/>')
            if tag == "boundary":
                out.write('<tag k="boundary" v="administrative"/><tag k="admin_level" v="2"/>')
            else:
                out.write('<tag k="natural" v="coastline"/>')
            out.write('</way>\n')
        out.write("</osm>\n")
    print(f"{city_count} named cities, {len(ways)} line segments, {node_id - 1} nodes")


if __name__ == "__main__":
    main()
