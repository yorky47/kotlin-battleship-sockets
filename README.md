# Battleship with Sockets (Kotlin Project)

This project is an implementation of the classic **Battleship** game, written entirely in **Kotlin**.

The game is designed to be played in the terminal (TUI - Text-based User Interface) and utilizes **network sockets** to allow two players to compete against each other in a client-server model.

## Key Features

-   **Classic Gameplay:** Implements the standard rules of Battleship, including a ship placement phase and a battle phase.
-   **Network Multiplayer:** Uses a client-server architecture (evident in `Sockets.kt`) to manage the game state and communication between two players over a network.
-   **Terminal Interface (TUI):** The entire game is rendered and controlled via the command line, using utility functions (from `Term.kt`) to manage the cursor, clear the screen, and display the boards.

## Project Structure

The main source files (`src/main/kotlin/`) are:

-   `Battleship.kt`: Contains the primary game logic, managing the game flow, turns, and win/loss conditions.
-   `Board.kt`: Defines the `Board` class, which is responsible for managing the game grid, validating ship placements, and tracking hits and misses.
-   `Sockets.kt`: This is the main entry point (`main` function). It handles setting up the network connection, prompting the user to act as a **Server** (wait for a connection) or a **Client** (connect to a server).
-   `Term.kt`: A utility file that provides functions for manipulating the terminal (e.g., clearing the screen, positioning the cursor, changing colors) to create the text-based interface.

## Requirements

-   JDK (Java Development Kit)
-   Kotlin Compiler (or an IDE like IntelliJ IDEA with the Kotlin plugin)

## How to Run

To play the game, you must run two instances of the program: one as the Server and one as the Client.

1.  **Compile the Project:**
    -   If using IntelliJ IDEA, build the project.
    -   If using the command line, compile the source files with `kotlinc`.

2.  **Run the Server:**
    -   Start one instance of the program. When prompted, choose the option to be the **Server**.
    -   The application will wait for a client to connect.

3.  **Run the Client:**
    -   Start a second instance of the program (on the same machine or another machine on the network).
    -   Choose the option to be the **Client** and provide the IP address of the server.

4.  **Play:**
    -   Once the connection is established, both players can begin placing their ships, after which the battle will start.