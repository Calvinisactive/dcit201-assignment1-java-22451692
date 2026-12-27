CALVIN TETTEH QUARSHIE
ID ; 22451692

//LINK TO MY PUBLIC REPOSITORY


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


//ANSWERS TO THE README QUESTIONS
QUESTION 1-ENCASPULATION.

Why is there no setBalance() method?
There is no setBalance() because the balance should only change through deposit, withdrawal and transfer methods. This helps prevent unauthorized changes.

Why is there no getPin() method?
There is no getPin() because the PIN is private and should not be exposed to other classes.

What could go wrong if balance were public?
Anyone could change the balance directly without permission. This could lead to wrong balances and unauthorized transactions.


//STATEMENTS ON WHETHER AI USED OR NOT AND HOW.