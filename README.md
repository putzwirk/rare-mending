# Rare Mending

Moves Mending enchanted books out of villager trades and into chest loot.

- Minecraft 1.21.1: Fabric + NeoForge (this branch)
- Minecraft 1.20.1: Fabric + Forge (`master(1.20.1)`)
- Minecraft 1.19.2: Fabric + Forge (`1.19.2`)

## Config

`config/raremending.json`

- `mendingChance`: chance per chest loot pool roll (default `0.04`)
- `additionalTables`: extra loot table ids to include besides `chests/*`

## Tests

Fabric: `./gradlew :fabric:runServer -PgameTest --args="--nogui"`

NeoForge: `./gradlew :neoforge:runServer -PgameTest`
