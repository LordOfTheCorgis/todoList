# Java CLI Task Manager

Simple command line task manager built in Java.
Tracks tasks, saves data to a file, and supports basic task operations.

---

## Features

* Add tasks
* Remove tasks
* Mark tasks as complete
* View all tasks
* Persistent storage using a local file
* Multi file project structure

---

## Project Structure

* `Main.java`
  Entry point. Starts the application.

* `Task.java`
  Represents a task object.

* `TaskManager.java`
  Handles core logic and task operations.

* `FileHandler.java`
  Saves and loads tasks from disk.

* `CLI.java`
  Handles user input and output.

---

## How It Works

Tasks are stored in memory using an ArrayList.
Each task has:

* id
* title
* completion status

Data is saved to a file named tasks.txt when the program exits.
Data is loaded when the program starts.

File format:

id,title,completed

Example:

1,Finish homework,false
2,Study Java,true

---

## How to Run

Compile all files:

```bash
javac *.java
```
Run the program:
```bash
java Main
```


---

## Example Usage

1. Add Task
   Enter a task name and it will be stored.

2. Remove Task
   Enter the task id to delete it.

3. Mark Complete
   Enter the task id to mark it as done.

4. View Tasks
   Displays all tasks with status.

---

## Improvements Implemented

* Multi file structure for separation of concerns
* Persistent file storage
* Dynamic task list using ArrayList

---

## Planned Improvements

* Edit task titles
* Input validation for safer user input
* Search tasks by keyword
* Sort tasks by status or due date
* Switch to JSON storage format
* Add GUI using Swing
* Add unit tests using JUnit

---

## Learning Goals

This project focuses on:

* Object oriented programming
* File handling in Java
* Program structure and separation of concerns
* Building a complete CLI application

---

## Author

LordOfTheCorgis
