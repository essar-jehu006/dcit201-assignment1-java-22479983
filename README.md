DCIT 201 — Assignment 1 (Java OOP)

Name: Essar Jehu
Student ID: 22479983
GitHub Repository: https://github.com/essar-jehu006/dcit201-assignment1-java-22479983


How to Run
Q1:'cd q1-encapsulation && javac *.java && java WalletTest'
Q2:'cd q2-inheritance && javac *.java && java VehicleTest'
Q3:'cd q3-polymorphism && javac *.java && java PayrollTest'
Q4:'cd q4-abstraction && javac *.java && java NotificationTest'



Q1: Encapsulation (Mobile Money Wallet)

Output
Valid deposit: true
Invalid deposit: false
Wrong PIN withdraw: false
Valid withdraw: true
Transfer Naa to Yaw: true
Withdraw > balance: false
Break daily limit: false
Change PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0.
Naa Adai (055****033): GHS 7200.00
Yaw Boateng (020****026): GHS 500.00


Answers
Why there is no 'setBalance()' and no 'getPin()':
Money should only move through deposit(), withdraw(), and `transfer() so the rules are always checked (PIN, enough balance, no negative amounts, daily limit, and transaction count). A 'setBalance()' method would let anyone skip all those checks. And there is no 'getPin()' because the PIN is private and nobody outside the wallet should be able to read it.

What could go wrong if 'balance' were 'public':
Anyone could change the balance directly to a fake or negative number (like wallet.balance = 50000;) without entering a PIN, and it would break the daily limit and transaction count tracking.



Q2: Inheritance (Transport Fares)

Output
Reg: GR-4004-22 | Capacity: 18 | Route: Tema - Accra | 20km Fare: GHS 19.0
Reg: GW-6910-24 | Capacity: 4 | A/C: Yes | 20km Fare: GHS 42.0
Reg: AS-8821-26 | Capacity: 49 | Company: STC | 20km Fare: GHS 80.0
Reg: GT-9001-25 | Capacity: 40 | Company: VIP Jeoun | Wi-Fi: Yes | 20km Fare: GHS 75.0


Answers
Class hierarchy:

Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus


Compiler error when trying to override 'getRegistrationNumber()' in 'Taxi':

Taxi.java:27: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error


Explanation:
getRegistrationNumber() is marked 'final' in 'Vehicle'. That stops subclasses like 'Taxi' from changing how it works, so Java refuses to compile it.



Q3: Polymorphism (Staff Payroll)

Output
[STF01] Miracle Kusi (Salaried) - GHS 6500.00
  Miracle Kusi is on a fixed amount.
[STF02] Ellis Quartey (Hourly) - GHS 7300.00
  Ellis Quartey worked 175.0 hours.
[STF03] Divine Baiden (Commission) - GHS 3500.00
  Divine Baiden made GHS 20000.00 in sales.
[INT04] Charity Dzatse (Intern) - GHS 1200.00
  Charity Dzatse is on a fixed amount.
Total Payroll: GHS 18500.00
Bonus (default 10%): GHS 650.00
Bonus (custom 15%): GHS 975.00


Answers
Compile-time vs run-time polymorphism:
- Compile-time (overloading): The two 'calculateBonus' methods in 'Payroll', one takes '(Employee)', and the other takes '(Employee, double)'. Java picks the right one before the program runs based on how many inputs I pass.
- Run-time (overriding): Calling employee.calculatePay() in Payroll.totalPayroll(), and calling getRole() and calculatePay() inside Employee.toString(). Java waits until the program is running to pick each subclass's own version.

Why each employee prints the right role even though the array is 'Employee[]':
Employee[] just means every item in the array is some type of Employee. Inside each slot is the actual object (Employee, HourlyEmployee, CommissionEmployee, or Intern), so when toString() calls getRole(), Java runs that specific object's own getRole() method.



Q4: Abstraction (Student Notification Service)

Output
[SMS] To 0241112233: Reminder: DCIT 201 Assignment ... (Cost: GHS 0.10)
[EMAIL] To student@ug.edu.gh: Lab starts at 9am sharp. (Cost: GHS 0.00)
[PUSH] To tok_device_98765: New lecture slides uploaded. (Cost: GHS 0.00)
[EMAIL] Failed: invalid recipient (bad-email)
Total Cost: GHS 0.10
SMS scheduled for 2027-01-15 08:00 to 0241112233
Email scheduled for 2027-01-15 08:00 to student@ug.edu.gh


Answers
Compiler error when trying new Notification(...) in main:

NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241112233", "Test");
                         ^
1 error


Explanation:
Notification is abstract, so it is incomplete on its own (its getChannel(), isValidRecipient(), and getCost() methods have no bodies yet). You can only create objects from its concrete subclasses: SmsNotification, EmailNotification, or PushNotification.

Why Notification is an abstract class while Schedulable is an interface:
Every notification shares the same fields (recipient, message), getters, and send() method, so Notification works best as an abstract class they all inherit from. On the other hand, scheduling is only an extra feature for SMS and Email—not Push—so making Schedulable an interface lets only the classes that need it opt in.

AI Usage
I used an AI tool to help me understand OOP concepts, explain compiler error messages, review my code for bugs , and also to structure up this README.md. I checked, ran, and verified the code and outputs myself.
