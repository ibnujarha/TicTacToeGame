# Simple Tic-Tac-Toe Game with Java Swing, Login, and Statistics

## Student Information

* **Name:** IBNU HAJAR NURRIZKI
* **Student ID:** *(Isi NRP kamu)*
* **Class:** ES234211 - Programming Fundamental (Class E)
* **Lecturer:** Ahmad Muklason

---

## Project Description

This project is a simple Tic-Tac-Toe game developed using Java Swing GUI and MySQL database. Before playing, users must log in using a valid username and password stored in the database.

After successfully logging in, players can:

* Play Tic-Tac-Toe against the computer.
* View their personal statistics.
* View the Top 5 players based on score.

The project applies Object-Oriented Programming (OOP) concepts and Java Swing for the graphical user interface.

---

## Features

* Login using database credentials (username & password)
* Play Tic-Tac-Toe against the computer using Java Swing GUI
* Computer automatically selects an available cell
* Detect Win, Lose, and Draw conditions
* Record wins, losses, draws, and score after each game
* View personal statistics (wins, losses, draws, total score)
* Display Top 5 scorers using JTable with data from the database

---

## Score Calculation

| Result | Score Change |
| ------ | -----------: |
| Win    |   +10 points |
| Draw   |    +3 points |
| Lose   |    +0 points |

---

## Database

* **Database System:** MySQL
* **Database Name:** `game_project`
* **Number of Tables:** 1 (one table only)

### Table Schema: `players`

| Column   | Type         | Description              |
| -------- | ------------ | ------------------------ |
| id       | INT (PK, AI) | Auto Increment Player ID |
| username | VARCHAR(50)  | Username                 |
| password | VARCHAR(100) | Password                 |
| wins     | INT          | Total Wins               |
| losses   | INT          | Total Losses             |
| draws    | INT          | Total Draws              |
| score    | INT          | Total Score              |

---

## How to Run

### Step 1: Setup Database

1. Open phpMyAdmin.
2. Create a database named:

```sql
game_project
```

3. Import the file:

```text
database/schema.sql
```

4. Make sure the table `players` has been created successfully.

---

### Step 2: Add JDBC Driver

Download MySQL Connector/J and add the `.jar` file into the project Libraries in Apache NetBeans.

---

### Step 3: Configure DatabaseManager

Open:

```text
src/tictactoe/DatabaseManager.java
```

Make sure the configuration matches your MySQL setup.

```java
private static final String URL = "jdbc:mysql://localhost:3306/game_project";
private static final String USER = "root";
private static final String PASSWORD = "";
```

---

### Step 4: Open Project

1. Open Apache NetBeans IDE.
2. Open the TicTacToeGame project.
3. Ensure MySQL Connector/J has been added to Libraries.

---

### Step 5: Run Program

Run:

```text
Main.java
```

or simply press:

```text
F6
```

in Apache NetBeans IDE.

---

## Default Test Accounts

| Username | Password |
| -------- | -------- |
| student1 | 12345    |
| student2 | 12345    |
| student3 | 12345    |
| student4 | 12345    |
| student5 | 12345    |

---

## Class Explanation

| Class             | Responsibility                                                                                        |
| ----------------- | ----------------------------------------------------------------------------------------------------- |
| `Main`            | Entry point of the application. Opens the LoginFrame.                                                 |
| `DatabaseManager` | Handles JDBC connection to the MySQL database.                                                        |
| `Player`          | Model class that stores player information (id, username, wins, losses, draws, score).                |
| `PlayerService`   | Handles all database operations such as login, updateStatistics(), and getTopFiveScorers().           |
| `GameLogic`       | Handles board state, move validation, winner detection, draw detection, and computer move generation. |
| `LoginFrame`      | Login interface for username and password authentication.                                             |
| `MainMenuFrame`   | Main menu after successful login.                                                                     |
| `GameFrame`       | Tic-Tac-Toe game interface with 3 × 3 board.                                                          |
| `StatisticsFrame` | Displays personal player statistics.                                                                  |
| `TopScorersFrame` | Displays the Top 5 players using JTable.                                                              |

---

## Program Flow

1. `Main.java` starts the application.
2. `LoginFrame` is displayed.
3. User enters username and password.
4. `PlayerService.login()` validates the account.
5. If login fails, an error message is displayed.
6. If login succeeds, `MainMenuFrame` is displayed.
7. User selects one of the available menus:

   * Start Game
   * Statistics
   * Top 5 Scorers
   * Exit
8. `GameFrame` starts the Tic-Tac-Toe game.
9. `GameLogic` checks Win, Lose, or Draw.
10. `PlayerService.updateStatistics()` updates the player's statistics in the database.
11. User returns to the Main Menu.

---

## Project Structure

```text
TicTacToeGame/
│
├── src/
│   └── tictactoe/
│       ├── Main.java
│       ├── DatabaseManager.java
│       ├── Player.java
│       ├── PlayerService.java
│       ├── GameLogic.java
│       ├── LoginFrame.java
│       ├── MainMenuFrame.java
│       ├── GameFrame.java
│       ├── StatisticsFrame.java
│       └── TopScorersFrame.java
│
├── database/
│   └── schema.sql
│
├── screenshots/
│   ├── login-window.png
│   ├── main-menu.png
│   ├── game-window.png
│   ├── statistics-window.png
│   └── top-scorers-window.png
│
└── README.md
```

---

## Screenshots

### Login Window

![Login](screenshots/login-window.png)
![Login](screenshots/login-window-valid.png)
![Login](screenshots/login-window-invalid.png)

---

### Main Menu

![Main Menu](screenshots/main-menu.png)

---

### Game Window

![Game](screenshots/game-window.png)
![Game](screenshots/game-window-win.png)
![Game](screenshots/game-window-lose.png)
![Game](screenshots/game-window-draw.png)

---

### Statistics Window

![Statistics](screenshots/statistics-window-before.png)
![Statistics](screenshots/statistics-window-after.png)

---

### Top 5 Scorers

![Top Scorers](screenshots/top-scorer-window-before.png)
![Top Scorers](screenshots/top-scorer-window-after.png)

---

## Links

* **GitHub Repository:** *(Paste your GitHub repository link here)*
* **YouTube Demonstration:** *(Paste your YouTube demonstration link here)*

---

## Notes

This project was developed as the Final Programming Project for the Programming Fundamental course using Java Swing GUI, Object-Oriented Programming (OOP), JDBC, and MySQL Database.
