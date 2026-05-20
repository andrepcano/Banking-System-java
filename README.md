# 🏦 Banking System

A digital banking system built in Java to practice core OOP concepts and advanced language features.

## 📋 About

This project simulates the nucleus of a digital bank, supporting different account types, transactions, and analytical reports. Each layer has a single responsibility — Account manages balance, Bank orchestrates operations, BankService analyzes data, and Main only connects everything together.

## 🏗️ Project Structure

```
src/
└── com/bank/
    ├── model/
    │   ├── Account.java
    │   ├── CheckingAccount.java
    │   └── SavingsAccount.java
    ├── record/
    │   └── Transaction.java
    ├── exception/
    │   ├── InsufficientFundsException.java
    │   └── AccountNotFoundException.java
    ├── service/
    │   ├── Bank.java
    │   └── BankService.java
    └── Main.java
```
## ⚙️ Features

- Create checking accounts with overdraft limit
- Create savings accounts with monthly interest rate
- Deposit, withdraw and transfer between accounts
- Full transaction history per account
- Apply monthly fees and interest rates
- Analytical reports: top accounts, richest client, total deposited

## 🧠 Concepts Practiced

- Abstract classes and inheritance
- Polymorphism
- Generics with bounded type parameters — Bank<T extends Account>
- Wildcards — Bank<? extends Account>
- Custom exceptions
- Streams and lambdas — no if or for in BankService
- Immutability — transaction history protected against external mutation
- Atomicity — if withdraw fails, deposit never executes

## 🛠️ Technologies

- Java 25
- IntelliJ IDEA

## 🚀 How to Run

# Clone the repository
git clone https://github.com/seu-usuario/banking-system.git

- Open in IntelliJ IDEA
- Set the JDK to Java 25
- Run the Main.java class inside src/com/bank/

## 👨🏻‍💻 Author

Built by **André Peixoto Cano** — Software Engineering student at FIAP.
