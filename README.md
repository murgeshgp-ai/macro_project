# 🏥 Hospital Management System

A console-based **Hospital Management System** built in Java as a first college mini project. It demonstrates core Object-Oriented Programming (OOP) concepts through a practical, menu-driven application that manages patient records in a hospital.

---

## 📋 Project Description

This system allows hospital staff to register patients, track admissions, update records, discharge patients, and generate billing — all through an interactive command-line interface. All data is stored in memory during runtime using arrays.

---

## ✨ Features

| # | Feature |
|---|---------|
| 1 | Register a new patient with ID, name, age, disease, and assigned doctor |
| 2 | View all patient records |
| 3 | Search patient by ID |
| 4 | Search patient by name (case-insensitive) |
| 5 | Update details of an admitted patient |
| 6 | Discharge a patient after entering days stayed |
| 7 | Generate a bill (Rs. 1000/day) for a discharged patient |
| 8 | View only currently admitted patients |
| 9 | View hospital summary (total, admitted, discharged counts) |
| 10 | View total number of registered patients |

---

## 🧠 OOP Concepts Implemented

| Concept | How It Is Used |
|---------|---------------|
| **Class & Object** | `Patient` class models real-world patient entities |
| **Abstract Class** | `Person` is an abstract class holding common fields (`id`, `name`, `age`) and declaring `display()` as abstract |
| **Inheritance** | `Patient` extends `Person`, inheriting its fields and constructor via `super()` |
| **Interface** | `Billable` interface defines the `calculateBill()` contract |
| **Method Overriding** | `Patient` overrides the abstract `display()` method from `Person` |
| **Method Overloading** | `searchPatient()` is overloaded — one version accepts an `int` ID and another accepts a `String` name |
| **Encapsulation** | Patient fields are accessed and modified only through controlled methods in `Main` |
| **Polymorphism (Dynamic Dispatch)** | A `Person` reference variable holds a `Patient` object; `p.display()` calls the overridden version at runtime |
| **Static Members** | `Patient.totalPatients` is a static counter that tracks the total number of patients across all instances |
| **Constructor Chaining** | `Patient` constructor calls `super(id, name, age)` to initialize the parent `Person` fields |

---

## 🛠️ Technologies Used

- **Language:** Java (JDK 8 or above)
- **IDE:** Any Java-compatible IDE (VS Code, IntelliJ IDEA, Eclipse, BlueJ, Notepad++)
- **Build:** Manual compilation using `javac`
- **Paradigm:** Object-Oriented Programming (OOP)

---

## 🚀 How to Compile and Run

### Prerequisites
- Java Development Kit (JDK) installed on your system
- Verify installation: `java -version` and `javac -version`

### Steps

**1. Clone the repository**
```bash
git clone https://github.com/murgeshgp-ai/macro_project.git
cd macro_project
```

**2. Compile the program**
```bash
javac Main.java
```

**3. Run the program**
```bash
java Main
```

**4. Follow the on-screen menu**
```
====================================
   HOSPITAL PATIENT MANAGEMENT
====================================
1. Register New Patient
2. View All Patients
3. Search Patient by ID
...
0. Exit
====================================
Enter Your Choice:
```

---

## 📁 Project Structure

```
macro_project/
│
├── Main.java       # Complete source code (all classes in one file)
├── README.md       # Project documentation
└── .gitignore      # Git ignore rules
```

> All classes (`Main`, `Person`, `Patient`, `Billable`) are defined within `Main.java` for simplicity, which is a common approach in beginner-level Java projects.

---

## 🎓 Project Purpose

This is my **first college Java mini project**, developed to learn and demonstrate core Java programming and OOP concepts. It reflects hands-on understanding of:

- Designing class hierarchies
- Working with abstract classes and interfaces
- Implementing polymorphism through method overriding and overloading
- Using static members and constructors effectively
- Building a complete, functional console application

---

## 👨‍💻 Author

**Mrugesh G P**
- GitHub: [@murgeshgp-ai](https://github.com/murgeshgp-ai)

---

*Built with ❤️ as a college Java mini project.*
