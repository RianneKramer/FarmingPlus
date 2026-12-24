# Farming Plus roadmap

Farming Plus is everything up to the harvest. Everything after it belongs in a later sibling mod, Cooking Plus.

Core split: **farmland is for bulk** (grains, sickle, fertilizer), **planters are for care** (vegetables, hand harvest, watering can).

## Versioning
`Major.Minor.Patch`, with an `-alpha` suffix while in alpha. Work happens on the `dev` branch; a release is `dev` merged into `master` and tagged (e.g. `v0.1.1-alpha`).
- **0.1.1-alpha**: wild strawberries, watering can, composting and tags (released or ready to release).
- **0.2.0-alpha**: **Fertilizer** and **Fruit trees**. Everything else waits until these two are in.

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
- [x] **Planter model and textures**: like the vanilla composter, the soil sits 1 pixel lower than the rim so crops appear to sit in it. Hand-written model JSON (`planter` and `planter_fertilized`, in `src/main/resources`), blockstate and item model by datagen, separate soil, fertilized soil and rim textures.
- [x] **Watering can** (item, fill from water and cauldron, bar and tooltip, watering a planter crop, +1 tomato on harvest and prune, resets on prune, recipe with a new Sprinkler Head crafting item, water particles; tested in-game. Watered textures are for later): used on a planted crop in a planter for better yield. Planters only for now. Decisions:
  - Recipe: bucket + iron nugget + **Sprinkler Head** (a plain crafting item, no behaviour, made from 3 iron ingots in a diagonal).
  - The can has a capacity (e.g. 8 uses, stored on the item) and is refilled by right-clicking water or a water cauldron. A cauldron gives up water in proportion to how much the can has room for.
  - Cauldron refill: one right-click fills the can completely and takes 1 cauldron level (a full cauldron = 24 waterings). Nothing happens if the can is already full.
  - Watering gives +1 tomato at harvest and on pruning (a yield bonus, not faster growth; speed is fertilizer's job).
  - State is a `WATERED` boolean block property on the crop. If it ever needs more than on/off, move it to a block entity. Datagen's `registerCrop` only knows `AGE`, so it needs adjusting.
  - Watered resets on harvest and on pruning.
  - Water particles on use for now. Watered textures later.
- [x] **Fertilizer** (v0.2.0; done and tested in-game: item, sprite, recipe, `FERTILIZED` planter property, applying it to an empty planter, 2x growth for our crops in a planter, used up when the crop ripens; fertilized planter model and soil texture, also used up when bone meal ripens the crop; farmland via a mixin that adds a `fertilized` property to vanilla farmland, 2x growth for all crops on farmland through a `CropBlock` mixin. Crops on hydrated farmland (moisture 7) count as watered. Not done: composter drop, a visual for fertilized farmland): applied to farmland or a planter *before* planting, speeds up growth. Used up when the crop ripens, then reapply. Decisions:
  - One fertilizer item for now.
  - Works on both farmland and planters. Growth boost is a fixed multiplier.
  - Applied by right-clicking the soil with the item. The planter is our own block, so it gets a `FERTILIZED` property first. Farmland is vanilla and needs a mixin, so that comes after the planter works.
  - Farmland (built): a mixin adds a `fertilized` block state property to vanilla farmland (saved with the block, so no extra data and it disappears when the farmland turns to dirt). Fabric's `UseBlockCallback` applies the item, a mixin on `CropBlock.randomTick` gives the extra growth attempt, and the flag clears when the crop ripens (random tick or bone meal). Helpers only act on farmland, so planters keep their own multiplier in `PlanterCropBlock`.
  - Recipe for 0.2.0: a plain crafting recipe (bone meal + rotten flesh + dirt). Later: a full composter also drops fertilizer (needs a mixin on the composter), and cows drop it in Husbandry Plus.
  - Build order: item, recipe and sprite; planter property and applying it; growth boost for our crops; farmland (mixin); composter drop (optional, later).
- [x] **Pruning shears**: right-click a ripe tomato plant in a **planter** (not farmland, for now) to get a fixed 5 tomatoes. The plant goes back 2 growth stages instead of breaking (like a sweet berry bush), so it keeps producing. After roughly 5-10 prunings the plant breaks and must be replanted; each pruning has a random chance to destroy the plant. The shears lose 1 durability per pruning, unripe plants can't be pruned, and the age the plant drops back to is set per crop so it lines up with the sprites. Counts as a harvesting tool for Fortune.
- [ ] **Skills** (big, needs saved player data, plan it after hydration-style data is understood): e.g. a Pruning skill that lowers the chance a plant breaks when pruned.
- [x] **Strawberry bush** (Strawberry Bush block, planter only, built on the shared `PlanterCropBlock` base class; Wild Strawberry Bush block with growth, bone meal, right-click harvest and an empty loot table; sprites; world generation in plains, forest and birch forest; tested in-game): two blocks. Decisions:
  - **Wild Strawberry Bush** generates naturally in patches on grass in plains, forest and birch forest (rarity 12, may be made more common; half spawn ripe). It behaves like one (growth stages, right-click harvest without breaking), with no thorns. It is the only source of strawberries and **strawberry seeds**. Once broken it can't be replanted.
  - Wild bush implementation: `PlantBlock` + `Fertilizable` with `Properties.AGE_3` (not a `CropBlock`, so no light or farmland rules), `copy(SWEET_BERRY_BUSH)` settings, dirt-tag blocks only. Ripe at age 3: right-click gives 1-2 strawberries and a 50% chance of a seed, then goes back to age 2. Breaking it drops nothing (empty loot table), and it has no block item.
  - **Strawberry Bush** is planted from strawberry seeds like a crop, **planter only for now**, but harvested like a sweet berry bush (right-click when ripe, goes back a stage, doesn't break). No thorns.
  - Pruning shears work on it: higher yield, with a chance to break the bush.
  - 4 growth stages for each bush. Sprites are drawn by a subagent (see the sprite rules in memory); all code is written by Rianne.
  - Build order: Strawberry Bush block first (testable with `/give`), then the wild bush and its harvesting, then world generation, then pruning.
- [x] **Fruit trees** (v0.2.0): e.g. apple + sapling = apple tree sapling, with a higher apple yield than oak. Same idea for other fruits.
  - Decisions: **apple only** for 0.2.0 (other fruits later). Fruit ripens on the leaves in stages and is **picked by right-click**; the fruit then regrows. The better sapling is **crafted** (apple + sapling); yield is a property of the tree type. **Planted only**, no wild trees for now.
  - Done and tested: `AppleLeavesBlock` (3 fruit stages, growth, right-click harvest, tinted falling-leaf particle), fruit overlay sprites, models, blockstate, biome tint (block) and constant tint (item), leaves loot and tags, apple sapling (sprite, model, loot, tag, recipe: apple + oak sapling), tree shape (vanilla oak size, ~50% apple leaves / 50% oak leaves).
  - Build order: fruit leaves block with an age property (testable with `/give` and bone meal), then harvesting, then the sapling and the tree shape (configured feature), then the recipe, then sprites and lang.

- [ ] **Seed extraction station**: some seeds drop from grass, others must be extracted from a naturally found crop in this workstation. Only interesting once there are more crops, so after a bigger variety exists.
- [ ] **Seed and crop bundle**: a bundle that only holds seeds and crops. To be defined more clearly later.

- [ ] **Codex** (after v0.2.0, design questions still open): an in-game book of crop knowledge. Using or growing a crop unlocks entries, such as the best environment for it to grow in and a list of the recipes it can be used in. Open questions to settle before building: how entries unlock, what the book looks like (item with a screen, or something else), whether it needs saved player data (shares that with Skills), where recipe lists come from, and how it extends to later crops and mods.

## Sibling mods (after the above)
Farming Plus comes first and is brought to a more complete state before any of these start.

### Cooking Plus
- [ ] Knife and food preparation (cut tomatoes for a BLT), workstations
- [ ] Drinks
- [ ] Spoilage after X Minecraft days, slower in a chest (later a cooler); spoiled food gives Poison and Hunger
- [ ] Hydration bar behind a gamerule; with the gamerule off, drinks add nutrition instead (build last)

### Husbandry Plus
- [ ] Everything to do with mobs and animals. Not designed yet.

### Seasons
- [ ] Adds seasons to the game. Certain crops wilt and die during a specific season. Not designed yet; it will need per-crop season data, which the Codex's "best environment" entry could share.
