# Gym Reception System (BestGymEver v2) 🏋️‍♂️

A robust Java console application designed for gym receptionists to easily verify member statuses, check membership levels, and automatically log training sessions. This project places a strong emphasis on clean code and **Test-Driven Development (TDD)**.

## 📌 Features
* **Flexible Search:** Find members instantly using either their full name or personal identity number (Personnummer), powered by Java Streams.
* **Status Verification:** Automatically calculates whether a member is "Active" (paid within the last year), a "Former Member", or "Unauthorized" based on the current date.
* **Automated Logging:** If an active member is verified, their visit is automatically logged to a specific file (`pt_log.txt`) with their name, personal number, and the exact date.
* **Data Parsing:** Efficiently reads and parses member data from a formatted text file, converting dates directly into `LocalDate` objects.

## 🛠️ Technologies & Concepts Used
* **Language:** Java
* **Concepts:** * File I/O (`BufferedReader`, `FileReader`, `FileWriter`)
  * Java 8 Stream API & Lambda Expressions (for clean and efficient filtering)
  * Date/Time API (`LocalDate`)
  * Separation of Concerns (Service layer vs. I/O layer)
* **Testing:** JUnit 5. The project features extensive unit testing (TDD), utilizing temporary test files (`Files.createTempFile`) and testing both successful paths and edge cases.

## 🚀 How it works
1. Run the `Main` method.
2. The program loads the customer database from `gym_medlemmar.txt`.
3. The user is prompted to enter a name or personal number.
4. The system validates the input and prints the member's status (Active, Former, or Unauthorized) and their membership level.
5. If the member is active, their workout is quietly logged to the PT log file for future tracking.
