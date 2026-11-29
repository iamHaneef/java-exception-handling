# 🛡️ Java Custom Exception Handling

A collection of hands-on Java programs demonstrating **Custom Exception Handling**—creating user-defined exception classes, validating inputs, throwing domain-specific errors with `throw` and `throws`, and gracefully catching exceptions using `try-catch` blocks.

---

## 📂 Included Modules

| Module | Scenario | Description |
| :--- | :--- | :--- |
| 🔢 **`NeonNumber_Exception`** | Mathematical Validation | Validates whether a given number is a **Neon Number** (where the sum of digits of its square equals the number itself) and throws a custom exception for invalid inputs or non-matching conditions. |
| 🔁 **`Palindrome_Exception`** | String / Number Symmetry | Checks if an input is a **Palindrome** and raises a user-defined exception when palindrome validation rules are violated. |
| 🦠 **`VirusDetection_Exception`** | Security & Pattern Screening | Simulates scanning input patterns/signatures for virus indicators and triggers a custom exception upon threat detection. |

---

## ✨ Key Concepts Demonstrated

- 🚨 **User-Defined Exceptions:** Extending `Exception` / `RuntimeException` to build meaningful, domain-specific error types
- 🎯 **Explicit Exception Throwing:** Using `throw` to signal rule violations and `throws` to declare checked exceptions in method signatures
- 🧯 **Graceful Error Recovery:** Handling runtime and checked failures cleanly via `try-catch` blocks without abrupt program termination
- 🏗️ **Modular Package Organization:** Separate packages under `src/` with dedicated `Solution` driver classes for each scenario

---

## 🌳 Project Structure

```text
java-exception-handling/
├── src/
│   ├── NeonNumber_Exception/
│   │   └── Solution.java
│   ├── Palindrome_Exception/
│   │   └── Solution.java
│   └── VirusDetection_Exception/
│       └── Solution.java
├── .gitignore
└── README.md
```

---

## 🛠️ Tech Stack & Prerequisites

- **Language:** Java (JDK 17 or higher)
- **IDE:** IntelliJ IDEA (or any Java-compatible IDE / CLI)

---

## 🚀 Getting Started

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/iamHaneef/java-exception-handling.git](https://github.com/iamHaneef/java-exception-handling.git)
   cd java-exception-handling
   ```

2. **Compile and run any module:**
    - **Using IntelliJ IDEA:** Open the project folder and run `Solution.main()` inside `NeonNumber_Exception`, `Palindrome_Exception`, or `VirusDetection_Exception`.
    - **Using Terminal / CLI:**
      ```bash
      javac -d out src/<ModuleFolder>/Solution.java
      java -cp out <ModuleFolder>.Solution
      ```

---

## 🤝 Contributing

Contributions, additional exception-handling scenarios, and improvements are welcome! Feel free to fork the repository and submit a pull request.

---

## 📄 License

This repository is open-source and available for learning and reference.