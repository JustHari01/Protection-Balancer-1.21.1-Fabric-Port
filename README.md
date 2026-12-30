# Protection Balancer (UNOFFICIAL)

Make armor less dominant in combat or set your own damage curve. The defaults reduce an incoming hit by 5% at 20 armor. Protection IV then takes another 2% off the remaining damage. These defaults make combat considerably more dangerous than vanilla.

## Setup

Install Fabric Loader 0.16.14 or later, Fabric API and Necronomicon API 1.6.0 for Minecraft 1.21.1. Use Java 21.

Open `config/protection_balancer.json5` after the first start. Run `/reload` after saving changes.

- **Armor** accepts ARMOR, ARMOR_TOUGHNESS and DAMAGE. Try `min(ARMOR / 40, 1) * 0.5` for 25% reduction at 20 armor.
- **Protection** accepts PROTECTION and DAMAGE. The default caps the reduction at 10% for 20 protection points.
- Disable either formula to restore vanilla behavior for that stage. A result of 0.25 means 25% reduction. Keep results between 0 and 1.

## Credits

Independent Fabric port of [Protection Balancer by ElocinDev](https://www.curseforge.com/minecraft/mc-mods/protection-balancer) based on the [MIT source by nvb-uy](https://github.com/nvb-uy/Protection-Balancer/tree/8f856fc3c7e5034fc400e533a0cfa2b911532a9b). [Port source and issues](https://github.com/JustHari01/Protection-Balancer-1.21.1-Fabric-Port).

AI tools assisted with porting, testing, icon design and documentation.

## Build

Run `gradle build` with Gradle 8.14.3 and Java 21. The JAR appears in build/libs.
