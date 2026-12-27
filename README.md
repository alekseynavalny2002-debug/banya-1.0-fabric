# banya-fabric-v1.0_1.21.1-1.0

Мод «Баня»: баня одним предметом, банная печь, веник и цветные банные шапки.

- Minecraft **1.21.1**
- Fabric Loader **0.16** и новее
- **Fabric API** (обязательно, положить в mods вместе с модом)
- Java **21**

## Сборка

Для сборки нужен **JDK 25** (этого требует Fabric Loom), сам мод собирается под Java 21.

```
./gradlew build
```

Готовый файл: `build/libs/banya-fabric-v1.0_1.21.1-1.0.jar`.

## GitHub Actions

Каждый push собирает мод; jar лежит в Artifacts запуска. Тег вида `v1.0` создаёт релиз с jar:

```
git tag v1.0
git push origin v1.0
```

## Лицензия

All Rights Reserved.
