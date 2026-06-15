# Student Performance Tracking System

## Project Description

**Student Performance Tracking System** is a console-based Java application developed to manage student academic performance. The project allows users to store information about students, courses, and grades during program execution using Java collections.

The system provides functionality for:

* Adding students
* Adding courses
* Assigning grades to students
* Calculating student GPA
* Displaying top-performing students
* Course performance analytics

This project was developed using **Java Core** and follows **Object-Oriented Programming (OOP)** principles.

---

## Technologies Used

* **Programming Language:** Java
* **Application Type:** Console Application (CLI)
* **Collections:** ArrayList, HashMap
* **IDE:** IntelliJ IDEA

---

## Project Structure

```text
src
│
├── model
│     ├── Student.java
│     ├── Course.java
│     └── Grade.java
│
├── service
│     └── TrackerService.java
│
└── main
      └── Main.java
```

### Package Description

#### model

Contains domain model classes:

* **Student** — stores student information (id, name, group)
* **Course** — stores course information (course code, course name)
* **Grade** — connects student, course, and grade

#### service

Contains business logic:

* Add student
* Add course
* Assign grades
* Calculate GPA
* Student analytics

#### main

Contains the entry point of the application and console menu.

---

## Features

### 1. Add Student

The user can add a new student by entering:

* Student ID
* Student Name
* Student Group

Example:

```text
ID: 1
Name: Aruzhan
Group: SE-2202
```

---

### 2. Add Course

The user can add a new course.

Example:

```text
Course Code: INF-101
Course Name: Programming
```

---

### 3. Assign Grade

The user can assign a grade to a student.

Requirements:

* Student must exist
* Course must exist
* Grade must be between **0 and 100**

Example:

```text
Student ID: 1
Course Code: INF-101
Score: 95
```

---

### 4. Calculate Student GPA

The system calculates the average score of a student.

Example:

```text
Student GPA: 91.5
```

---

### 5. Top-3 Students

The system displays the top three students with the highest GPA.

Example:

```text
1. Aruzhan GPA: 95.0
2. Ali GPA: 91.0
3. Dias GPA: 88.5
```

---

### 6. Course Analytics

The system displays the average score for each course.

Example:

```text
Programming average score: 87.5
Database average score: 91.0
```

---

## Validation

The application includes validation mechanisms:

* Prevents invalid scores
* Handles missing student IDs
* Handles missing course codes
* Prevents application crashes using try-catch
* Handles invalid number input

---

## OOP Principles Used

The project follows Object-Oriented Programming principles:

### Encapsulation

All fields are declared as **private** and accessed using getters and setters.

### Layer Separation

The project is divided into layers:

* **Model Layer**
* **Service Layer**
* **Main Layer**

### Object Interaction

Objects such as Student, Course, and Grade interact through the service layer.

---

## How to Run the Project

1. Open the project in IntelliJ IDEA.
2. Run `Main.java`.
3. Use the console menu to interact with the application.

---

## Author

Student Java Core Project
Student Performance Tracking System
