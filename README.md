# Job Quest — Career Simulation Game

A Java 17 / Swing career-simulation game: choose a profession, work jobs, pass the quiz mini-game, learn skills and grow from a first paycheque to a high-level professional.

![Job Quest main screen — game world and player HUD](assets/readme/main-menu.png)

`Java 17` · `Swing` · OOP course project · Complete

## At a glance

| | |
|---|---|
| **Type** | Single-player desktop career simulation |
| **Careers** | Doctor, Programmer, Logo Designer, Typist |
| **Core loop** | Job quiz → pay/XP/reputation → skills and level-ups → harder jobs |
| **Content** | 7 story challenges, 21 achievements, 6 learnable skills |
| **Persistence** | In-memory by design — a run lasts until the app closes |
| **Build** | Maven; runnable JAR built successfully |
| **Tests** | None in the repository |
| **Role** | Solo — domain model, rules, Swing UI, build |

## Overview

Job Quest is a course project about object-oriented design expressed through a small game. The premise is deliberately simple: pick a career, take jobs, answer a three-question quiz, and spend the earnings on skills, health and energy. The interesting part is the structure behind it — game rules live in services, state changes go through a controller, and views are read-only renderers.

There is no database, account or save file. That constraint keeps the project focused on domain modelling and makes a run reproducible from a fresh launch.

## Game mechanics

### Progression

- Each career starts with its own balance and job list.
- A job runs a 3-question quiz with a 90-second par time; 50/100 is the pass mark.
- Success pays money, grants XP and raises reputation; XP to next level is `level × 200`.
- Levelling refills health and energy.

### Payment

```text
final pay = base × (1 + level + reputation + job bonus) × quiz multiplier
```

| Bonus | Rule | Cap |
|---|---|---|
| Level | +5% per level above 1 | +500% |
| Reputation | +0.5% per point | +50% |
| Job bonus | +2% per point; +1 point per 10 jobs | +30% |
| Quiz | `0.5 + score / 100` (score ≥ 50 passes) | 1.5× |

Quiz score is 80% accuracy + 20% speed. XP is `25 + base pay / 8`, also scaled by the quiz multiplier.

### Resources

- Health (0–100) is restored at the Hospital; energy (0–100,000) at the Market.
- Energy drains 1 per second; health drains 1 per 60 s.
- Below 30 health energy drain doubles; below 25,000 energy health drain triples.
- Hitting zero costs $200 and blocks work for five minutes.
- A sickness check every 15 minutes has a 10% chance to remove 5–10 health.

### Skills and jobs

Skills cost money; later skills also unlock after a playtime requirement (up to 110 minutes), while each career's first skill is available immediately. The School screen shows available, locked and learned skills; the Workshop lists available jobs first and locked jobs with their missing requirements.

## Architecture

```text
main → view → controller → services / providers → model
                              ↘ observer
```

Dependencies point one way only. A layer may use the layer below it, never the reverse.

- **`main`** — starts Swing and opens `MainFrame`.
- **`view`** — screens and dialogs; renders state and forwards clicks. It calculates no game rules.
- **`controller`** — `GameController` actions, `GameQueries` reads, and observer notifications.
- **`services`** — pure rules: `JobRewardService`, `JobGate`, `SkillGate`, `ChallengeService`, `AchievementService`, `RoutineService`, `QuizScorer`.
- **`model`** — player, careers, jobs, skills, goals, minigame state.
- **`provider` / `contract`** — narrow interfaces used by views, so screens depend on read-only views rather than mutable entities.

This separation is the project's main engineering claim: the reward formula, gating rules and achievement conditions are independent of Swing and could be reused by another front end.

## Start screen

![Start screen — career selection](assets/readme/start-menu.png)

The start screen shows the four careers, their starting balances and a short description. The nickname is optional and defaults to `Player`. Choosing a career opens the main game screen shown at the top of this page, where the game world is surrounded by the Hospital, Workshop, Market, School and Progress tabs and the live player HUD.

## Careers and progression

| Careers | Core loop |
|---|---|
| ![](assets/readme/careers.png) | ![](assets/readme/game-loop.png) |

The roster shows the four starting careers; the loop shows how quiz performance turns into pay, XP, reputation and access to harder jobs.

## Build and run

Requirements: JDK 17+ and Maven 3.8+. No database or external service.

```bash
git clone https://github.com/amir-khoshdel-louyeh/job-quest-game.git
cd job-quest-game

./run.sh                 # compiles and launches with 2.0 UI scale
python3 main.py          # same launcher, via Python

# or manually:
mvn clean package
java -jar target/job-quest-game-1.0-SNAPSHOT.jar
```

**Controls:** `F11` toggles fullscreen; `ESC` asks to exit.

The launcher clears inherited `LD_LIBRARY_PATH` and sets `sun.java2d.uiScale=2.0` to handle high-DPI Linux desktops. It was verified on OpenJDK 25 with the Maven compiler target set to 17.

## Repository structure

```text
job-quest-game/
├── src/main/java/
│   ├── main/          # entry point
│   ├── view/          # Swing screens, dialogs, theme
│   ├── controller/    # actions and read queries
│   ├── services/      # game rules (rewards, gates, quiz, achievements)
│   ├── model/         # player, careers, jobs, skills, goals
│   ├── provider/      # read-only view contracts
│   ├── observer/      # event notification
│   └── utils/
├── docs/              # report, architecture notes (Persian), OOP map
├── assets/readme/     # screenshots and diagrams used here
├── run.sh · main.py · pom.xml
```

## Limitations

- **No automated tests.** The rules are structured for testability, but the repository contains no JUnit tests to demonstrate it.
- Progress is in-memory only; closing the app loses the run. There is no persistence layer.
- The quiz content is fixed and small; replay value is limited.
- Balance values are hand-tuned, not validated through playtesting data.
- The UI is desktop-only, fixed-layout and not localised beyond the Persian design notes.
- `run.sh` assumes a Unix shell; Windows users must use the Maven/JAR commands.

## What I would add next

- JUnit tests for reward calculation, gating and achievement triggers.
- Save/load via JSON with a schema version.
- A data-driven job/skill catalog instead of hard-coded career lists.
- Automated balance simulation to sanity-check progression curves.

## Tech stack

`Java 17` · `Swing` · `AWT` · `Maven` · layered OOP with observer and read-only view contracts

## Author

**Amir Khoshdel Louyeh**
[GitHub](https://github.com/amir-khoshdel-louyeh) · [LinkedIn](https://www.linkedin.com/in/amir-khoshdel-louyeh)
