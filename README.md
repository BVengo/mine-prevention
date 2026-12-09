# Mine Prevention

![GitHub license](https://img.shields.io/github/license/BVengo/mine-prevention.svg)
![GitHub release](https://img.shields.io/github/release/BVengo/mine-prevention.svg)
![GitHub issues](https://img.shields.io/github/issues/BVengo/mine-prevention.svg)

This is a simple client-side mod that gives you the ability to avoid mining certain blocks. 

For example, block all ores while you're mining without Silktouch or Fortune so you can save them for later! Or perhaps only allow yourself to mine large amethyst buds so that you don't accidentally break the budding block!

## Usage
Simply press 'M' to open the GUI and select the blocks you want to block or allow. The keybind can be changed in the controls menu, and you can also choose to remove it in favour of ModMenu.

The config file for this mod is located in the `config` folder of your Minecraft directory, and is called `mineprevention.json`. It only contains a deny list, to minimise the amount of data stored.

## Images
![Example](./assets/block_ores.png)


![Example](./assets/allow_amethyst.png)

## Building

Requires Java 25. ModKit 0.1.0 is not published yet. Use the ModKit and ModCore
source revisions pinned in `.github/workflows/build.yml`, build ModCore first,
then run the command in the shared rendering and UI section below.
The binary and sources JARs are collected in `build/libs`.

## Contributing
Contributions and suggestions are always welcome! Please limit all issues to only one feature at a time - feel free to open multiple at once if you have many ideas. Similarly, please limit pull requests to a single feature at a time and try to follow the existing code style.


To further discuss or get notifications of new updates, check out my [Discord](https://discord.gg/gyTa5v7kKk). If you like what I do, consider supporting me on Ko-Fi! [![ko-fi](https://ko-fi.com/img/githubbutton_sm.svg)](https://ko-fi.com/C0C7DZ3FB)

## Shared rendering and UI

This mod requires BVengo ModCore 0.1.x, installed separately. Use the combined
ModCore JAR for your Minecraft version. The 26.1 JAR also covers 26.1.1 and
26.1.2. Separate JARs cover 26.2, 26.3 and 26.4.
Build ModCore first, then build this mod with:

```sh
./gradlew -Pmodkit.includeBuild=../bvengo-modkit -Pmodcore.artifacts=../bvengo-modcore/build/libs buildAll
```

Use the pinned ModKit and ModCore source revisions from `.github/workflows/build.yml`
for a matching source build. For published Maven artifacts, supply
`-Pmodcore.repository=<Maven-repository-URI>` instead of `modcore.artifacts`.
ModCore is required by the loader and is not bundled. Releases on Modrinth must
also declare the actual ModCore project or version as a required dependency.
