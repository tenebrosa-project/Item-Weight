# Changelog

All notable changes to this project will be documented in this file.

## [1.0.0] - 2026-12-20

### Added
- Item weight system: weight is defined per single item and scales with stack size.
- Multiple ways to define weight: `itemweight:weight` stack component, item data map (`data/itemweight/data_maps/item/item_weight.json`), and a configurable default weight.
- Carry capacity attribute `itemweight:max_carry_weight` (default 100 for players), configurable via attributes/modifiers.
- Public API (`WeightApi`, `LoadInfo`) for querying carried weight, capacity, and overload state.
- Events for integration: `LoadUpdateEvent` (periodic player load updates), `ItemWeightEvent` (adjust item weight), and `CarriedWeightEvent` (add external weight sources).
- Client tooltip showing item weight (configurable).
- `/itemweight` command for checking current load.
- English and Russian localization.
