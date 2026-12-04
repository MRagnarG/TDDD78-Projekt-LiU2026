# LiU — TDDD78 Project: Football Tactical Board (VT 2026)

This repository contains my project for **Linköping University (LiU)** course **TDDD78 — Object Oriented Programming and Java** (Objektorienterad programmering och Java).

Project summary:
- A **football tactical board** desktop application (window title *DrawingBoard*).
- Built in **Java** with **Swing**; formations are read from JSON files using **Gson**.

> Note: The project is built on a course-provided template (project setup, libraries and examples by the course staff). My contribution is mainly the code under `src/se/liu/matma741/`.

---

## Contents

### `src/se/liu/matma741/model/`
- `TacticalBoard.java`, `Team.java`, `Player.java`, `Ball.java`: The board domain model.
- `Formation.java`, `Position.java`: Formations and player positions.
- `Positionable.java`, `Listener.java`: Interfaces for movable objects and change notification.

### `src/se/liu/matma741/view/`
- `WindowFrame.java`: Main window and program entry point.
- `panels/`: Field view (selecting, dragging and renaming players) and formation controls.

### Other folders
- `src/se/liu/matma741/data/formations/`: Formation definitions (JSON).
- `resources/images/UML_diagram/`: UML diagrams.
- `libs/`: Libraries from the course template.

---

## How to run

1. Open the project folder in IntelliJ IDEA.
2. Set a Java JDK for the project.
3. Run `se.liu.matma741.view.WindowFrame`.
