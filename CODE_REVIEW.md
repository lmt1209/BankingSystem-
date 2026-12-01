 BankingSystem - Code Review Findings

Project: BankingSystem  
Reviewer: Louise Miguel T. Tabasan


 Introduction

The original BankingSystem Java program was reviewed to identify problems that could affect its functionality, security, and maintainability. The following are the issues found before making any changes to the original code.

 Identified Issues

1. Poor Variable Naming

The variable `a` used in the deposit and withdraw methods is not descriptive. It would be better to use a name like `amount` so the code is easier to understand.

2. Use of Static Variables

The variables `accountName` and `balance` are declared as static. This makes them belong to the class instead of individual account objects.

3. Lack of Encapsulation

The account information is not declared private. This allows other parts of the program to access and modify the variables directly.

4. Missing Deposit Validation

The deposit method accepts negative amounts. This could cause the account balance to decrease instead of increase.

5. Missing Withdrawal Validation

The withdraw method does not check if the entered amount is positive. A negative withdrawal could actually increase the account balance.

6. No Exception Handling

The program does not handle unexpected input, such as entering letters instead of numbers. This could cause the program to terminate unexpectedly.

7. No Validation for Special Numeric Values

The program does not check for values such as NaN or infinity. These could cause incorrect account balances.

8. Hardcoded Account Information

The account name and starting balance are directly written into the source code. This makes the program less flexible and is not a good practice for handling account information.

9. Poor Code Organization

All the banking operations and menu functions are placed inside one class. Separating the account logic from the user interface would make the program easier to maintain.

10. Use of Double for Money

The program uses `double` to store the account balance. Floating-point calculations can produce small precision errors when handling money. Using `BigDecimal` would be more appropriate.

11. No Automated Testing

There are no automated tests to check whether deposits, withdrawals, and other operations work correctly.

12. Long If-Else Statements

The menu uses several if-else statements to check the user's choice. A switch statement would make the menu easier to read and organize.

13. No Protection Against Negative Balances

Although the withdrawal method checks whether the amount is greater than the balance, it does not properly validate negative withdrawal amounts. This can lead to an incorrect account balance.

14. Mixing Business Logic and Output

The deposit and withdrawal methods directly print messages to the console. Separating the transaction logic from the display messages would make the methods more reusable.

Conclusion

The original BankingSystem program can perform basic banking operations, but it has several problems involving input validation, encapsulation, security, and code organization.

These issues should be corrected to improve the program's reliability and maintainability. After making the necessary changes, the updated program should also be tested to ensure that all banking operations work correctly.