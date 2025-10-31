# 🧠 Quiz System 

## 🧩 Description
A simple **Java console based quiz application** that loads multiple-choice questions from a **JSON file** using the **Gson** library.  
This project demonstrates how to parse JSON data, apply **Object-Oriented Programming (OOP)** principles, and validate quiz logic through **JUnit testing** in a clean and modular **Maven** setup.

The system allows users to:
- Load quiz questions from a JSON file
- Display each question with multiple options
- Accept and validate user answers
- Present questions in random order
- Calculate and display the final score

All interactions are handled through a **console interface**, and questions are stored in the `questions.json` file inside the project resources.

---

## 💡 Concepts Used
- **Gson Library** for parsing JSON files
- **Object-Oriented Programming (OOP)** for modular class design
- **JUnit 5** for testing quiz logic and correctness
- **Maven** for project and dependency management
- Modular design using multiple classes:
    - `Question.java` – defines the Question model
    - `JsonLoader.java` – handles loading of questions from JSON
    - `QuizService.java` – manages quiz logic, scoring, and user input
    - `QuizApp.java` – main application entry point
- Error handling for missing or invalid JSON data

---

## ⚙️ Features
- **Dynamic Question Loading** – load all questions directly from `questions.json`
- **Randomized Question Order** – ensures a unique quiz each time
- **Interactive Console Quiz** – easy-to-use console interface
- **Score Calculation** – displays total correct answers and final result
- **JUnit Testing** – verifies quiz logic and correctness
- Simple, modular, and maintainable design for learning and extension

---

## 🧑‍💻 Developed By
**Name:** Sajid Hussain  
**Project:** 🧠 Quiz System   
**Language:** ☕ Java  
**Date:** 31 October 2025  
