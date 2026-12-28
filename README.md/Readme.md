// NAME AND ID 

CALVIN TETTEH QUARSHIE
ID ; 22451692

//LINK TO MY PUBLIC REPOSITORY

https://github.com/Calvinisactive/dcit201-assignment1-java-22451692


//HOW TO RUN EACH QUESTION

Question 1 – Encapsulation

Open the Q1-ENCAPSULATION folder in VS Code. Open the terminal, compile the files using:

javac MomoWallet.java WalletTest.java

Then run the program using:

java WalletTest

Question 2 – Inheritance

Open the Q2-INHERITANCE folder, compile the Java files using javac, then run the main class using java ClassName.

Question 3 – Polymorphism

Open the Q3-POLYMORPHISM folder, compile the Java files using javac, then run the main class using java ClassName.

Question 4 – Abstraction

Open the Q4-ABSTRACTION folder, compile the Java files using javac, then run the main class using java ClassName.


//A COPY OF OUTPUT FOR EACH QUESTION;
QUESTION 1-ENCASPULATION.

INITIAL WALLETS
John Mensah (024****567): GHS 0.00
Mary Smith (055****567): GHS 0.00

VALID DEPOSIT
true

INVALID DEPOSIT
false

SUCCESSFUL WITHDRAWAL
true

WRONG PIN
false

SUCCESSFUL TRANSFER
true

WITHDRAWAL ABOVE BALANCE
false

CHANGE PIN
true

DAILY LIMIT TEST
true
Exceed daily limit:
false

INVALID PHONE NUMBER TEST
Invalid phone number caught: Phone number must contain 10 digits

FINAL WALLET DETAILS
John Mensah (024****567): GHS 1200.00
Mary Smith (055****567): GHS 300.00

TRANSACTION COUNTS
John: 3
Mary: 1

QUESTION 2 - INHERITANCE

Registration: GR-1234-24 | Capacity: 15 | Route: Accra to Kasoa
Fare for 20.0 km: GHS 26.00
--------------------------------
Registration: GR-5678-24 | Capacity: 4 | Air-conditioned: true
Fare for 20.0 km: GHS 40.80
--------------------------------
Registration: GR-9012-24 | Capacity: 45 | Company: STC
Fare for 20.0 km: GHS 60.00
--------------------------------
Registration: GR-3456-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: true
Fare for 20.0 km: GHS 120.00
--------------------------------

QUESTION 3 - POLYMORPHISM

STAFF PAYROLL
==============================
Staff ID: ST001 | Name: Kwame Mensah | Role: Salaried | Pay: GHS 5000.00
Kwame Mensah receives a monthly salary.
--------------------------------
Staff ID: ST002 | Name: Ama Boateng | Role: Hourly | Pay: GHS 4750.00
Ama Boateng worked 180.0 hours.
--------------------------------
Staff ID: ST003 | Name: John Smith | Role: Commission | Pay: GHS 4000.00
John Smith made sales worth GHS 20000.00.
--------------------------------
Staff ID: ST004 | Name: Akosua Owusu | Role: Intern | Pay: GHS 1200.00
Akosua Owusu receives a fixed stipend.
--------------------------------
Total Payroll: GHS 14950.00

BONUS CALCULATIONS
==============================
10% Bonus: GHS 500.00
15% Bonus: GHS 750.00

QUESTION 4 - ABSTRACTION

STUDENT NOTIFICATION SERVICE
================================
SUCCESS: SMS to 0241234567 | Message: Your registration was successf...
SUCCESS: SMS to 0241234567 | Message: This is a very long SMS messag...
FAILED: Invalid recipient for SMS
SUCCESS: Email to student@gmail.com | Message: Your examination timetable is ...
FAILED: Invalid recipient for Email
SUCCESS: Push Notification to tok_123456789 | Message: You have received a new notifi...
--------------------------------
Total Cost: GHS 0.10

SCHEDULED NOTIFICATIONS
================================
SMS scheduled for 2026-12-30 10:00 AM
SMS scheduled for 2026-12-30 10:00 AM
Email scheduled for 2026-12-30 10:00 AM

//ANSWERS TO THE README QUESTIONS
QUESTION 1-ENCASPULATION.

Why is there no setBalance() method?
There is no setBalance() because the balance should only change through deposit, withdrawal and transfer methods. This helps prevent unauthorized changes.

Why is there no getPin() method?
There is no getPin() because the PIN is private and should not be exposed to other classes.

What could go wrong if balance were public?
Anyone could change the balance directly without permission. This could lead to wrong balances and unauthorized transactions.

QUESTION 2-INHERITANCE
Vehicle
            |
  ---------------------
  |         |         |
TroTro     Taxi   IntercityBus
                     |
                   VipBus

error: getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle
overridden method is final



The getRegistrationNumber() method in the Vehicle class is declared as final. This means child classes such as Taxi cannot override it. Java prevents this to ensure that the original method remains unchanged in all subclasses.

QUESTION 3-POLYMORPHISM

Compile-time Polymorphism

Compile-time polymorphism is shown in the Payroll class through the two overloaded calculateBonus() methods. One calculates a 10% bonus, while the other calculates a bonus using a percentage provided.

Run-time Polymorphism

Run-time polymorphism is shown when the subclasses override the calculatePay() and getRole() methods from the Employee class. Each employee type has its own implementation.

Why Each Employee Prints the Correct Role.

Although the array is declared as Employee[], it stores different employee objects. Java checks the actual type of each object and calls its overridden getRole() method. This makes each employee display the correct role.

QUESTION 4 -ABSTRACTION

1. Trying new Notification(...)
Compiler error:   Notification is abstract; cannot be instantiated

Explanation:
The error occurs because an abstract class cannot be used to create objects directly. It must be inherited by another class.

2. Why Notification is an Abstract Class and Schedulable is an Interface

Notification is an abstract class because it contains common fields, a constructor and methods shared by all notification types.

Schedulable is an interface because it defines the schedule() method for classes that can schedule notifications. SMS and email can be scheduled, but push notifications cannot.

//STATEMENTS ON WHETHER AI USED OR NOT AND HOW.

I used AI a little bit to assist me with this assignment. It helped me identify and correct some mistakes, understand certain concepts, and improve parts of my work. However, I completed and reviewed the assignment myself.