# Raindrops 🌧️

A console-based board game developed as part of the CSC7083 Software Engineering module at Queen's University Belfast.

## The Game
Raindrop is a turn-based board game where players take on the role of nature conservation crews competing to restore wild habitats. Players spend Raindrops (their core resource) to take charge of natural sites and develop them. Land on a rival's developed site and you'll owe them a contribution. The last crew with Raindrops remaining wins.

## Game Board
The board consists of 12 squares:
- **The Storm Clouds** — start square, collect 20 Raindrops every time you pass
- **The Dry Desert** — nothing happens here
- **10 habitat areas** across 4 fields:
  - Mountain Springs (The Glacier Melt, The Rocky Spring, The Snow Basin)
  - River Networks (The Winding Delta, The Deep Gorge, The Flood Plains)
  - Rainforest Canopy (The Amazon Basin, The Canopy Pools) — cheapest field
  - Deep Oceans (The Midnight Trench, The Coral Atoll) — most expensive field

## Development Ladder
Areas can be developed once a player owns the entire field:

Puddle → Stream → River → Watershed


## Team
| Name | Student ID |
|---|---|
| Steven Jackson | 40153515 |
| Danish Shafi | — |

## Module
CSC7083 Software Engineering — MSc Part-Time, Year 2
Queen's University Belfast

## Tech Stack
- Java 21
- Eclipse IDE
- GitLab — version control
- Jira — agile project management

## Project Structure
```
src/
└── raindrops/                  ← main game classes
    ├── DevelopmentLevel.java   ← enum for area development stages
    ├── Dice.java               ← handles dice rolling logic
    ├── Field.java              ← groups areas into fields
    ├── Game.java               ← main game loop and flow
    ├── GameBoard.java          ← board setup and square management
    ├── Main.java               ← entry point, runs the game
    └── Player.java             ← player state and actions
    └── squares/                ← square subclasses
        ├── AreaSquare.java     ← purchasable and developable squares
        ├── NullSquare.java     ← nothing happens square
        ├── Square.java         ← abstract base class for all squares
        └── StartSquare.java    ← collect Raindrops on pass/land
tests/
└── raindrops/                  ← JUnit 5 test classes
diagrams/                       ← UML diagrams
docs/                           ← project report and documentation
```

## How to Run
1. Clone the repository
2. Open in Eclipse as a Java project with `src` as the source folder
3. Run `Main.java`

## Current Status
- [x] DevelopmentLevel enum
- [x] Square abstract class
- [x] StartSquare
- [x] NullSquare
- [ ] Dice
- [ ] Player
- [ ] Field
- [ ] AreaSquare
- [ ] GameBoard
- [ ] Game