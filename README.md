# Java PvP Merge Training

A small Java console-based PvP fighting game intentionally designed to create realistic merge conflicts for Git training.

## Branches
- `main`: Version 1 baseline with two characters and a basic turn-based battle loop.
- `javaGameV2-new-characters-with-powerups`: Adds Archer/Assassin and a random PowerUp system.
- `javaGameV3-new-interface-and-character-revisions`: Adds stamina-based combat and a new ASCII UI.

## Training Tasks
1. Merge `javaGameV2-new-characters-with-powerups` into `main`.
2. Merge `javaGameV3-new-interface-and-character-revisions` into `main`.
3. Resolve all merge conflicts manually.
4. Ensure the final game compiles and runs.

## Build and Run
From the repository root:
```
javac -d out src/*.java
java -cp out Game
```
