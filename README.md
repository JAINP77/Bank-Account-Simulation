# Account Management System (Java OOP)

This is a simple Java program that demonstrates **Object-Oriented Programming** concepts by implementing an `Account` class with deposit, withdraw, balance tracking, and transaction history features.

## Features
- Create an account with an initial balance
- Deposit money
- Withdraw money (with balance check)
- Maintain and display transaction history
- Show current account balance

## How It Works
1. The `Account` class contains:
   - `deposit()` method to add money
   - `withdraw()` method to remove money
   - `getBalance()` method to check balance
   - `printTransactionHistory()` to display past transactions

2. The `BankApp` class contains the `main` method to run the program.

## Example Usage
```java
Account acc = new Account("12345", "Abhishek Jain", 1000);
acc.deposit(500);
acc.withdraw(300);
System.out.println(acc.getBalance());
acc.printTransactionHistory();
