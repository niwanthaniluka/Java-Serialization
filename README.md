# Java Serialization Example ☕

A simple project that demonstrates **Java Object Serialization and Deserialization**.

---

## 📖 Overview

Java Serialization is the process of converting a Java object into a **byte stream** so it can be saved to a file or transmitted over a network.
Deserialization is the reverse process, where the byte stream is converted back into the original object.

This project shows a simple implementation using a **Student object**.

---

## ⚙ Technologies Used

* Java
* ObjectOutputStream
* ObjectInputStream
* IntelliJ IDEA
* Git & GitHub

---

## 📂 Project Structure

```
Java-Serialization
│
├── src
│   ├── Student.java
│   ├── Main.java
│   └── ReadObject.java
│
└── README.md
```

---

## 🚀 How the Program Works

### 1️⃣ Student.java

Defines the `Student` class and implements the `Serializable` interface.

### 2️⃣ Main.java

Creates a Student object and **serializes** it into a file called:

```
student.ser
```

### 3️⃣ ReadObject.java

Reads the file and **deserializes** it back into a Student object.

---

## 💻 Example Output

```
Name: Kamal
Age: 22
```

---

## 🎯 Learning Purpose

This project was created to understand:

* Java object serialization
* Saving objects into files
* Reading objects from files
* Basic file handling in Java

---

## 👨‍💻 Author

**Niwantha Niluka**
Undergraduate Student – Information and Communication Technology

GitHub: https://github.com/niwanthaniluka

---

⭐ If you find this project useful, consider giving it a star!
