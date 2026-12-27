
# Mess Bill Splitter

## Description
A simple Java console-based application that helps members manage shared expenses and calculate how much each member owes or should receive.

## Features
- Add expenses paid by members.
- View all recorded expenses.
- Calculate the total expense and equal share per member.
- Display each member's balance.
- Show settlements between members.

## Technologies Used
- Java
- ArrayList
- HashMap
- Scanner

## How to Run
1. Clone or download this repository.
2. Open the project in VS Code or any Java IDE.
3. Compile the program:
   javac Task4.java

4. Run the program:
   java Task4


## Sample Output

```text
----- MESS BILL SPLITTER ----
Enter number of members: 2
Enter member name: Mansi
Enter member name: Kiran

1. Add Expense
2. View Expenses
3. Calculate Balances
4. Show Settlements
5. Exit
Enter choice: 1
Who paid? Mansi
Enter description: Groceries
Enter amount: 500
Expense added!

1. Add Expense
2. View Expenses
3. Calculate Balances
4. Show Settlements
5. Exit
Enter choice: 4

----- BALANCE SUMMARY -----
Total: Rs. 500.00
Each Share: Rs. 250.00
Mansi : Rs. 250.00
Kiran : Rs. -250.00

----- SETTLEMENT -----
Kiran pays Mansi : Rs. 250.00

1. Add Expense
2. View Expenses
3. Calculate Balances
4. Show Settlements
5. Exit
Enter choice: 5
Thank you!
```



