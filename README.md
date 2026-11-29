
# Expense Splitter
A console app that tracks spending and expenses that are done by a group and explains who owes what to whom.


## The Problem
Currently, when roommates or friends want to share costs for multiple transactions, such as groceries, Ubers, or dinner it's hard to always keep track of how much each person owes, and payments take longer to get settled than it should. Furthermore, sometimes we lose track of why we owe someone money and if it was paid off or not. My solution to this problem is a console app that tracks your expenses and gives a cost of how much each person owes the other in any size of a group. 


## How It Works
At first a user can create an account or log in using a username and password. After this is done the user can see what groups (like roomates, friends, or going on a vacation) they belong to and are a part of. A user can only be in a group if their account has been added to the group. Inside these groups they can create a specific bill to keep track of how much users owe for that bill. These bills can be split evenly or entered manually too. These bills once created can't be edited but they can be removed. The app then takes these specific bills and calculates who owe how much to whom in the group. All of this information is also saved so it's still there next time the App is opened. 

![System diagram](system-diagram.png)

## Tech Stack
- Language: Java
- Libraries: GSON (for saving and loading)
- Data Storage: Json files 
- Tools: Git and Github
- Interface: the command line


## Setup
1. Open your terminal and run the following commands
2. git clone https://github.com/Agastya034/Expense-Splitter.git
3. cd Expense-Splitter
4. Open your IDE and run the App.java main
5. Create and account and customize your groups and bills


## Example
```text
-------------------------------------------

Logged in as alex
1. Create a group
2. Add a person to a group
3. Add a bill
4. Remove a bill
5. View a group
6. Settle up
7. Log out

Type here: 3

Pick a group:
1. roomates
Type here: 1

Enter title for the bill: dinner
Enter quick note of the bill: friday
Enter who paid: alex
Amount: $60.00
Names for everyone splitting it (separate by commas): alex,sam,bob
Split equally? (yes/no): yes
Added bill:
#1 dinner - $60.00 (alex paid on 2026-11-28)
firday
alex owes $20.00
sam owes $20.00
bob owes $20.00

-------------------------------------------
Pick a group:
1. roomates
Type here: 1


Balances:
alex is owed $40.00
sam owes $20.00
bob owes $20.00

To settle up:
sam pays alex $20.00
bob pays alex $20.00

-------------------------------------------

Logged in as alex
1. Create a group
2. Add a person to a group
3. Add a bill
4. Remove a bill
5. View a group
6. Settle up
7. Log out

Type here: 7

Logged out.

1. Create Account
2. Log in
3. Quit
4. Reset all data

Type here: 3
Goodbye have a good day!
```


## Roadmap
- [x] Plan the structure of project and classes
- [x] Set up system diagram
- [x] Set up the GitHub repo and VS Code project
- [x] Add Gson to the project
- [x] Create the accounts and log in with a username and password
- [x] Create the splits and bills 
- [x] Create groups and being able to add members
- [x] Calculate who owes whom
- [x] Split bills evenly
- [x] Save and load all data with Gson
- [x] Split bills unevenly (schedule)
- [x] Write the README
- [x] Record the demo video
- [ ] Have a smoother process for User
- [ ] Build a working GUI



## Demo
https://app.screencastify.com/watch/MzF5IUPI5cI8QbqiCbbC
