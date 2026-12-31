# Changelog

All notable changes to this project will be documented here.

## [1.0.4.3+fabric-mc26.1.2] - 2026-05-26
### Fixed
- Fallback recipe for planters, raised beds, and crates

## [1.0.4.5+fabric-mc26.1.2] - 2026-05-26
### Changed
- Reverted to more vanilla-esque GUI textures

## [1.1.0+fabric-mc26.1.2] - 2026-06-18
### Changed
- Compatibility layer is now fully data-driven. Seeds, saplings, soils, fertilizers and their values are defined via recipes and datamaps — fully packdev-accessible via datapacks or KubeJS.
### Added
- Tooltip injection on all valid soil blocks and fertilizers showing their planter growth modifiers

## [2.0.0+fabric-mc26.2] - 2026-06-19
- Port to 26.2

## [2.0.0.1+fabric-mc26.2] - 2026-06-20
### Updated
- Updated JEI and Jade

## [2.0.0.2+fabric-mc26.2] - 2026-06-24
### Fixed
- Fixed Farmer's Delight's Rich Soil to Rich Soil Farmland hoe tilling not working in planters and beds

## [2.0.0.3+fabric-mc26.2] - 2026-07-07
### Added
- Added Biomes O' Plenty, Oh The Biomes We've Gone, and Regions Unexplored compatibility

## [2.0.0.4+fabric-mc26.2] - 2026-08-29
### Added
- New vanilla crops compatability: all coral, short grass, and ferns

### Changed

- Updated basic planters' recipes to be less annoying 

## [3.0.0.0+fabric-mc26.3] - 2026-09-22
### Changed
- Port to Minecraft 26.3

## [3.0.0.2+fabric-mc26.3] - 2026-11-22
### Added
- Cloche domes with its config and speed/yield bonus (#2)

### Fixed
- Servers: Soil/Fertilizer tooltips now show on the client
- Servers: seeds/soils/fertilizers no longer flicker/fail when placing or shift-clicking
- Full planters no longer delete harvested items when there is no more space
- Datapacks adding to fertilizer/soil maps now merge with the defaults and other datapacks instead of replacing them
- Planter contents and the cloche now drops contents when broken by any non-player means
- Planters can now push items into modded containers (#3)
- Network traffic performance improvements
- Slightly improved harvest logic
- Crates now respects item pickup delay on player-dropped items

## [3.0.0.3+fabric-mc26.3] - 2026-12-08
### Fixed
- Fixed Croptopia tea and coffee drops

## [4.0.0.0+fabric-mc26.4] - 2026-12-08
- Port to 26.4

## [4.1.0.1+fabric-mc26.4.1] - 2026-12-31
### Fixed
- Fixed a few broken item IDs