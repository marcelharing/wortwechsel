# Offline Geospatial Data

`app/src/main/assets/world.map` contains Natural Earth country borders and coastlines (50m, Public Domain) as well as a selection from OpenStreetMap (`place=city`, ODbL 1.0). The OSM dataset is from December 25, 2026. Nodes, ways, and relations were retrieved via Overpass using the query: `[out:json][timeout:240];(nwr[place=city];);out center;`.
Entries with the same name within a 2 km radius are treated as duplicate OSM representations of the same city; in such cases, relations are prioritized over ways and nodes.

`osm-cities-2026-12-25.json.gz` contains the filtered data, including the OSM type, ID, center point, and—where available—the tags `name:en`, `name:latin`, and `name`. In the current dataset, `name` and `name:en` are present, but `name:latin` is not.
Unnamed locations and locations outside the Web Mercator boundaries are excluded.
City coordinates are rounded to three decimal places, while the
Natural Earth coordinates are not. By default, the Mapsforge writer simplifies
geometries based on the zoom level; the map does not constitute an official
representation of borders.

## Reproduction

Install Python 3 and run `pip install pyshp`; also install Osmosis 0.49.2
along with the Mapsforge Map Writer plugin 0.30.0 (jar-with-dependencies). Download the two Natural Earth files:

* https://naturalearth.s3.amazonaws.com/50m_cultural/ne_50m_admin_0_boundary_lines_land.zip
* https://naturalearth.s3.amazonaws.com/50m_physical/ne_50m_coastline.zip

```text
python tools/geo/prepare.py ne_50m_admin_0_boundary_lines_land.zip ne_50m_coastline.zip tools/geo/osm-cities-2026-12-25.json.gz world.osm
osmosis --read-xml file=world.osm --mapfile-writer file=world.map bbox=-85.0,-180,85.0,180 zoom-interval-conf=4,0,7,9,8,14
```

Copy `world.map` to `app/src/main/assets/world.map`. The 50m dataset
resulted in a 3.45 MB file, compared to 6.30 MB when using 10m data (approximately 45% smaller). Only boundary and coastline lines are rendered; country areas or regional borders are not included.
For distribution, you must comply with the obligations of the ODbL and the Mapsforge LGPL-v3 license, including the linking waiver described therein.