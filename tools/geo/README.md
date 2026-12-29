# Offline-Geodaten

`app/src/main/assets/world.map` enthält Natural-Earth-Ländergrenzen und Küsten
(50m, Public Domain) und eine Auswahl aus OpenStreetMap (`place=city`,
© OpenStreetMap-Mitwirkende, ODbL 1.0). Das OSM-Abbild stammt vom
25.12.2026, 20:05:16 UTC. Knoten, Wege und Relationen wurden mit
`[out:json][timeout:240];(nwr[place=city];);out center;` über Overpass
abgerufen. Bei Wegen und Relationen wird die Mitte ihrer Bounding Box benutzt;
sie liegt nicht notwendigerweise im Ortszentrum. Gleiche Namen innerhalb
von 2 km werden als doppelte OSM-Repräsentationen derselben Stadt behandelt;
Relationen werden dabei gegenüber Wegen und Knoten bevorzugt.

`osm-cities-2026-12-25.json.gz` enthält die gefilterten Daten mit OSM-Typ,
ID, Mittelpunkt und höchstens den Tags `name:en`, `name:latin` und `name`.
Im aktuellen Abruf gab es `name` und `name:en`, aber kein `name:latin`.
Nicht benannte Orte und Orte außerhalb der Web-Mercator-Grenze werden nicht dargestellt.
Die Stadtkoordinaten werden auf drei Nachkommastellen gerundet, die
Natural-Earth-Koordinaten nicht. Der Mapsforge-Writer vereinfacht Geometrien
standardmäßig zoomabhängig; die Karte ist keine amtliche Grenzdarstellung.

## Reproduktion

Python 3 und `pip install pyshp` sowie Osmosis 0.49.2 und das Mapsforge
Map-Writer-Plugin 0.30.0 (jar-with-dependencies) installieren. Die beiden
Natural-Earth-Dateien herunterladen:

* https://naturalearth.s3.amazonaws.com/50m_cultural/ne_50m_admin_0_boundary_lines_land.zip
* https://naturalearth.s3.amazonaws.com/50m_physical/ne_50m_coastline.zip

```text
python tools/geo/prepare.py ne_50m_admin_0_boundary_lines_land.zip ne_50m_coastline.zip tools/geo/osm-cities-2026-12-25.json.gz world.osm
osmosis --read-xml file=world.osm --mapfile-writer file=world.map bbox=-85.0,-180,85.0,180 zoom-interval-conf=4,0,7,9,8,14
```

`world.map` nach `app/src/main/assets/world.map` kopieren. Der 50m-Datensatz
ergab hier eine Datei von 3,45 MB, gegenüber 6,30 MB mit 10m-Daten (rund 45 %
kleiner). Es werden nur
Grenz- und Küstenlinien gezeichnet, keine Länderflächen oder Regionalgrenzen.
Für die Verteilung sind die Pflichten der ODbL sowie der LGPL-v3-Lizenz
von Mapsforge einschließlich des dort beschriebenen Linking-Waivers zu beachten.
