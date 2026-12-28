# dcit201-assignment1-java-22484608
Name: Addo Vanessa Naa Adoley

ID: 22484608

Repository link:  https://github.com/VanessaAddo/dcit201-assignment1-java-22484608.git

## How to run each question
You can run the *Test classes directly from IntelliJ IDEA;
**Open each `*Test.java` file (`WalletTest`, `VehicleTest`, `PayrollTest`, `NotificationTest`) and click the green Run 
icon beside `main`.

## Outputs
### QUESTION 1 OUTPUT
```text
Valid deposit (5000): true
Invalid deposit (-30): false
Withdraw wrong PIN: false
Withdraw 300 (valid): true
Transfer 2000 to Nana: true
Withdraw 99999 (too big): false
Withdraw 3000 (breaks daily limit): false
Change PIN (valid): true
Withdraw with new PIN (100): true
Caught invalid phone: Phone number must be 10 digits starting with 0.
Adlin Ackah (055****452): GHS 2600.00 | Transactions: 4
Nana Boateng (021****877): GHS 2000.00 | Transactions: 1
```
### QUESTION 2 OUTPUT
```text
Reg: GW-4717-24 | Capacity: 25 | Route: Madina - Adenta
Fare for 20 km: GHS 24.00
Reg: GT-6291-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: GR-2178-22 | Capacity: 35 | Company: STC
Fare for 20 km: GHS 80.00
Reg: GE-9271-24 | Capacity: 60 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 172.50
```

### QUESTION 3 OUTPUT
```text
STF-001 | Faith Agyei | Salaried | Pay: GHS 5500.00
Faith Agyei is on a fixed amount.
STF-002 | Gladys Adu | Hourly | Pay: GHS 5475.00
Gladys Adu is an hourly worker who worked 175.0 hours.
STF-003 | Max Edwards | Commission | Pay: GHS 2700.00
Max Edwards is on commission with GHS 14000.0 in sales.
STF-004 | Fredrick Addison | Intern | Pay: GHS 1200.00
Fredrick Addison is on a fixed amount.
Total Payroll: GHS 14875.00
Bonus (default 10%) for Faith Agyei: GHS 550.00
Bonus (15%) for Faith Agyei: GHS 825.00
```
### QUESTION 4 OUTPUT
```text
Sending All
[SMS] To: 0241234567 | Msg: "Read the slides." | Cost: GHS 0.05
[SMS] To: 0209876543 | Msg: "Reminder: Remember to submit a..." | Cost: GHS 0.10
[Email] To: mensahalex@ug.edu.gh | Msg: "Timetable update for semester ..." | Cost: GHS 0.00
[Push] To: tok_9876543210 | Msg: "New notification available on ..." | Cost: GHS 0.00
FAILED [Email] Invalid recipient: not-an-email
Total Cost (valid only): GHS 0.15

Scheduling All (valid + Schedulable only)
Scheduled SMS to 0241234567 for 2026-12-28 08:00
Scheduled SMS to 0209876543 for 2026-12-28 08:00
Scheduled Email to mensahalex@ug.edu.gh for 2026-12-28 08:00
```

## Answers to "In your Readme" questions
QUESTION 1

Why no setBalance()? 
Balance changes must go through controlled methods (such as deposits, withdrawals, or transfers with PIN and amount 
checks) so invalid states like negative balances or unauthorized modifications cannot happen.

Why no getPin()?
Exposing a getter for the PIN would leak sensitive credentials to any code calling the wallet object, defeating the 
purpose of PIN verification.
What could go wrong if balance were public?
Any external class could directly overwrite balance (for example, setting it to a negative number or fabricating funds) 
without PIN checks or validation.

QUESTION 2

Class hierarchy:
```text
Vehicle
 ├── Trotro
 ├── Taxi
 └── IntercityBus
     └── VipBus
```
Trying to override getRegistrationNumber() in Taxi:

Compiler error:
error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle overridden method is final

Explanation: Because getRegistrationNumber() is declared final in Vehicle, subclasses are not allowed to override it. 
This protects the vehicle's registration number behavior from being changed by subclasses.

QUESTION 3

Compile-time polymorphism (method overloading): The two calculateBonus methods in Payroll: calculateBonus(Employee e) 
and calculateBonus(Employee e, double percent). Java chooses which one to run at compile time based on the arguments passed.

Run-time polymorphism (method overriding): Calling calculatePay(), getRole(), and toString() on each Employee in the
Employee[] array. Java decides which subclass version to execute at runtime based on the actual object in memory.

Why each employee prints the correct role despite Employee[]: The array type Employee[] only tells the compiler that
each element is an Employee (so methods like getRole() exist). At runtime, dynamic method dispatch calls the overridden 
getRole() belonging to the actual object (Employee, HourlyEmployee, CommissionEmployee, or Intern).

QUESTION 4

Trying new Notification(...) in main:
Compiler error:
error: Notification is abstract; cannot be instantiated

Explanation: Notification is an abstract class with unimplemented abstract methods (getChannel(), isValidRecipient(), 
and getCost()), so Java does not allow creating objects directly from it.

Why Notification is an abstract class while Schedulable is an interface: 
Notification represents a shared base type 
with common state (recipient, message), getters, and a final send() method used by all notification types. Schedulable 
represents an optional capability (schedule(String dateTime)) that only some notifications (SmsNotification and 
EmailNotification) support, while PushNotification does not.