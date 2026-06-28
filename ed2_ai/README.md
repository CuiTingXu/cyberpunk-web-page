# Astra Planner

A Java Swing desktop application for task planning, focus tracking, reflection logging, and productivity review.

Built as a final project with AI-assisted (vibe coding) development.

---

## Features

| # | Window | Description |
|---|---|---|
| 1 | Dashboard | Main summary page with weekly overview, completion progress, focus metrics, and navigation hub |
| 2 | Task Board | Task list plus detail form for adding tasks, viewing selected task information, and marking tasks as completed |
| 3 | Focus Timer | Minute-accurate countdown timer with progress display, pause/reset controls, and end reminder |
| 4 | Reflection Journal | Journal entry table with multi-line text display for highlights, challenges, and next actions |
| 5 | Analytics | Summary statistics for completion rate, average focus duration, energy score, and recorded sessions |

**UI highlights:** cyber-tech theme, neon border styling, improved contrast, fullscreen launch, and buffered page transitions.

## Requirements

- Java Development Kit (JDK) 17 or later
- Windows

Verify your installation:

```powershell
java -version
javac -version
```

---

## Build & Run

### Windows

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java .\src | ForEach-Object { $_.FullName })
java -cp out com.vibecoding.astraplanner.AstraPlannerApp
```

Or step by step:

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java .\src | ForEach-Object { $_.FullName })
java -cp out com.vibecoding.astraplanner.AstraPlannerApp
```

---

## Project Structure

```text
ed2_ai/
├─ src/
│  └─ com/vibecoding/astraplanner/
│     ├─ AstraPlannerApp.java          Entry point
│     ├─ controller/
│     │  └─ ApplicationController.java Shared navigation and persistence control
│     ├─ model/                        Task, session, journal, and analytics data models
│     ├─ persistence/
│     │  └─ DataStore.java             Local file save/load logic
│     ├─ ui/                           Dashboard, Task Board, Focus Timer, Journal, Analytics
│     └─ util/                         Shared dialogs and UI helpers
├─ data/
│  └─ planner-data.txt                 Local persistence file
├─ docs/
│  └─ screenshots/                     Submission screenshots
├─ out/                                Compiled classes
├─ README.md
├─ vibe_coding_journal.md
└─ AI提示词-vibe_coding_journal.md
```

---

## Data Storage

Saved to `data/planner-data.txt`:

| File | Contents |
|---|---|
| `planner-data.txt` | Profile metadata, task records, focus sessions, and journal entries |

**Format chosen:** plain text with section tags, readable for inspection and easy to debug.

The application handles first-run startup by creating demo data in memory when no saved file exists, and malformed lines are reported with error feedback instead of failing silently.

---

## Screenshots

### Window 1 - Dashboard

![Dashboard](docs/screenshots/FIG1_Dashboard.png)

### Window 2 - Task Board

![Task Board](docs/screenshots/fig2_Task%20Board.png)

### Window 3 - Focus Timer

![Focus Timer](docs/screenshots/fig3_Focus%20Timer.png)

### Window 4 - Reflection Journal

![Reflection Journal](docs/screenshots/fig4_Journal.png)

### Window 5 - Analytics

![Analytics](docs/screenshots/fig5_Analytics.png)

---

## Vibe Coding Process

See `vibe_coding_journal.md` for the full prompt history, AI interaction log, implementation review, and reflection.

Related evidence files in the project root:

- `AI提示词-vibe_coding_journal.md`

