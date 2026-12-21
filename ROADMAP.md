# Farming Plus roadmap

Farming Plus is everything up to the harvest. Everything after it belongs in a later sibling mod, Cooking Plus.

Core split: **farmland is for bulk** (grains, sickle, fertilizer), **planters are for care** (vegetables, hand harvest, watering can).

## Done
- [x] Tomato crop, seeds (from short and tall grass), tomato soup

## Farming Plus, in build order
- [x] **Sickle**: harvests a 3x3, ripe crops only, farmland only (not planters). Does not replant (maybe an enchantment later).
- [x] **Fortune on harvesting tools**: sickle, later pruning shears, field knife. A custom harvest enchantment can come later.
- [~] **Planter** (block, tomato planting and planter yield done; vanilla grains on a planter still to do): better yield for vegetables (tomatoes, radishes, carrots, onions, garlic). Any crop can grow on either soil, only the yield differs:

  | | Farmland | Planter |
  |---|---|---|
  | Grains | 2 (base) | 1 |
  | Vegetables, e.g. carrots | 2 | e.g. 5 |

- [x] **Planter recipe** (the planter is currently only obtainable from the creative tab)
- [~] **Watering can** (done: item, fill from water and cauldron, bar and tooltip, watering a planter crop, +1 tomato on harvest and prune, resets on prune, recipe with a new Sprinkler Head crafting item. To do: water particles): used on a planted crop in a planter for better yield. Planters only for now. Decisions:
  - Recipe: bucket + iron nugget + **Sprinkler Head** (a plain crafting item, no behaviour, made from 3 iron ingots in a diagonal).
  - The can has a capacity (e.g. 8 uses, stored on the item) and is refilled by right-clicking water or a water cauldron. A cauldron gives up water in proportion to how much the can has room for.
  - Cauldron refill: one right-click fills the can completely and takes 1 cauldron level (a full cauldron = 24 waterings). Nothing happens if the can is already full.
  - Watering gives +1 tomato at harvest and on pruning (a yield bonus, not faster growth; speed is fertilizer's job).
  - State is a `WATERED` boolean block property on the crop. If it ever needs more than on/off, move it to a block entity. Datagen's `registerCrop` only knows `AGE`, so it needs adjusting.
  - Watered resets on harvest and on pruning.
  - Water particles on use for now. Watered textures later.
- [ ] **Fertilizer**: applied to farmland *before* planting, speeds up growth. Used up when the crop ripens, then reapply.
- [x] **Pruning shears**: right-click a ripe tomato plant in a **planter** (not farmland, for now) to get a fixed 5 tomatoes. The plant goes back 2 growth stages instead of breaking (like a sweet berry bush), so it keeps producing. After roughly 5-10 prunings the plant breaks and must be replanted; each pruning has a random chance to destroy the plant. The shears lose 1 durability per pruning, unripe plants can't be pruned, and the age the plant drops back to is set per crop so it lines up with the sprites. Counts as a harvesting tool for Fortune.
- [ ] **Skills** (big, needs saved player data, plan it after hydration-style data is understood): e.g. a Pruning skill that lowers the chance a plant breaks when pruned.
- [~] **Strawberry bush** (done: Strawberry Bush block, planter only, built on the shared `PlanterCropBlock` base class; Wild Strawberry Bush block with growth, bone meal, right-click harvest and an empty loot table; sprites. world generation in plains, forest and birch forest. To do: in-game testing of the wild bush and its spawning, pruning check): two blocks. Decisions:
  - **Wild Strawberry Bush** generates naturally in patches on grass in plains, forest and birch forest (rarity 12, may be made more common; half spawn ripe). It behaves like one (growth stages, right-click harvest without breaking), with no thorns. It is the only source of strawberries and **strawberry seeds**. Once broken it can't be replanted.
  - Wild bush implementation: `PlantBlock` + `Fertilizable` with `Properties.AGE_3` (not a `CropBlock`, so no light or farmland rules), `copy(SWEET_BERRY_BUSH)` settings, dirt-tag blocks only. Ripe at age 3: right-click gives 1-2 strawberries and a 50% chance of a seed, then goes back to age 2. Breaking it drops nothing (empty loot table), and it has no block item.
  - **Strawberry Bush** is planted from strawberry seeds like a crop, **planter only for now**, but harvested like a sweet berry bush (right-click when ripe, goes back a stage, doesn't break). No thorns.
  - Pruning shears work on it: higher yield, with a chance to break the bush.
  - 4 growth stages for each bush. Sprites are drawn by a subagent (see the sprite rules in memory); all code is written by Rianne.
  - Build order: Strawberry Bush block first (testable with `/give`), then the wild bush and its harvesting, then world generation, then pruning.
- [ ] **Fruit trees**: e.g. apple + sapling = apple tree sapling, with a higher apple yield than oak. Same idea for other fruits.

- [ ] **Seed extraction station**: some seeds drop from grass, others must be extracted from a naturally found crop in this workstation. Only interesting once there are more crops, so after a bigger variety exists.
- [ ] **Seed and crop bundle**: a bundle that only holds seeds and crops. To be defined more clearly later.

## Cooking Plus (sibling mod, after the above)
- [ ] Knife and food preparation (cut tomatoes for a BLT), workstations
- [ ] Drinks
- [ ] Spoilage after X Minecraft days, slower in a chest (later a cooler); spoiled food gives Poison and Hunger
- [ ] Hydration bar behind a gamerule; with the gamerule off, drinks add nutrition instead (build last)
