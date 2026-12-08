# Pipeline-Vergleich

## Test-Sharding

Vor dem Sharding dauerte die Pipeline 1 Minute und 25 Sekunden. Nach der Aufteilung auf zwei parallele Test-Jobs dauerte sie 1 Minute und 14 Sekunden. Somit war die Pipeline 11 Sekunden schneller.

## Mehrere CPU-Kerne

Ich habe die Jest-Tests mit einem und zwei Workern ausgeführt.

- 1 Worker: 7.679 Sekunden
- 2 Worker: 46.137 Sekunden

Bei meinen Messungen war ein Worker deutlich schneller. Dies kann jedoch auch an unterschiedlichen Startbedingungen oder am Cache liegen, weshalb weitere Messungen für einen zuverlässigen Vergleich nötig wären.

## Reflexion

Durch das Sharding konnte ich die Pipeline etwas beschleunigen. Bei den lokalen Tests war jedoch ein Worker schneller als zwei Worker. Da mein Projekt nur wenige Jest-Tests enthält, bringt eine stärkere Parallelisierung momentan keinen eindeutigen Vorteil. Bei grösseren Projekten könnte sie sinnvoller sein.
