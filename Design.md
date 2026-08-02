Version 1

Console Application

Features:
Main Menu
1. Add Expense
2. View Expenses
3. Delete Expense
4. Search Expense
5. Exit

Each expense contains:
Expense ID
Amount
Category
Description
Date




Version 2

Now we add Accounts
Cash
Savings
ICICI
HDFC
Credit Card

Now every expense belongs to an account.




Version 3

Persistence

Instead of memory
↓
File Storage

Now data survives after closing the app.





Version 4

Statistics

Monthly spend
Category spend
Highest expense
Pie chart (later, when we have a UI)





Version 5

Budget
Monthly limit
Alerts
Savings goals





=============
Version 1
-------------------------------------
Classes:
*Class 1-Expense

This represents one expense.

It will have fields like:

id
amount
category
description
date
-----------

Class 2-ExpenseManager

This manages all expenses.

Responsibilities:

addExpense()
deleteExpense()
searchExpense()
viewExpenses()
-----------

Class 3-Main

Shows menu.

Handles user input.

Calls ExpenseManager.
-----------

              Main

                │

                ▼

        ExpenseManager

                │

         ┌──────┴──────┐

         ▼             ▼

      Expense     Expense File



Data Structure: HashMap 
