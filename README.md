# My DCIT 201 Assignment 1

Name: Osei Derrick Mensah

Student ID: 22484814

My repository: https://github.com/Derrick-Osei/dcit201-assignment1-java-22484814

## Question 1: Encapsulation

To run my program:
```
cd q1-encapsulation
javac *.java
java WalletTest
```
My output:
```
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer: true
Transfer to null: false
Transfer to same wallet: false
More than balance: false
Breaks daily limit: false
PIN change with wrong old PIN: false
PIN change with bad new PIN: false
PIN change: true
Withdrawal with old PIN: false
Withdrawal with new PIN: true
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Name: Ama Mensah
Phone: 0241234567
Balance: 7100.0
Transactions: 5
Ama Mensah (024****567): GHS 7100.00
Kofi Boateng (020****543): GHS 300.00
```

### My answers

I left out setBalance() so the balance only changes through deposit, withdraw and transfer, which check the rules. I left out getPin() so other code cannot read and misuse the PIN. If balance were public, any code could set it to any amount and skip the PIN check, the daily limit and the transaction count.

## Question 2: Inheritance

To run my program:
```
cd q2-inheritance
javac *.java
java VehicleTest
```
My output:
```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2222-25 | Capacity: 50 | Company: Metro Express
Fare for 20 km: GHS 70.00
Reg: GT-9999-26 | Capacity: 30 | Company: Metro Express | Wi-Fi: Yes
Fare for 20 km: GHS 135.00
```

### My answers

My class hierarchy:

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

When I tried to override getRegistrationNumber() in Taxi, I got this error:
```
Taxi.java:27: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```
The method is final in Vehicle, so Taxi can use it but cannot override it.

## Question 3: Polymorphism

To run my program:
```
cd q3-polymorphism
javac *.java
java PayrollTest
```
My output:
```
S001 | Ama Mensah | Salaried | GHS 4000.00
H002 | Kofi Boateng | Hourly | GHS 3500.00
C003 | Esi Owusu | Commission | GHS 2500.00
I004 | Yaw Asante | Intern | GHS 1200.00
Total payroll: GHS 11200.00
Default bonus: GHS 400.00
15 percent bonus: GHS 600.00
Ama Mensah is on a fixed amount
Kofi Boateng worked 170.0 hours
Esi Owusu sold GHS 10000.0
Yaw Asante is on a fixed amount
```

### My answers

Compile-time polymorphism is in the two calculateBonus methods in Payroll. Java picks one from the arguments when compiling.

Run-time polymorphism is in the overridden calculatePay() and getRole() methods. Each employee prints the correct role, even in an Employee[] array, because Java uses the actual object's method while the program runs.

## Question 4: Abstraction

To run my program:
```
cd q4-abstraction
javac *.java
java NotificationTest
```
My output:
```
SMS to 0241234567: Class starts at 8am (GHS 0.05)
SMS to 0209876543: Reminder: your DCIT 201 assign... (GHS 0.10)
Failed: invalid SMS recipient 12345
Email to ama@st.ug.edu.gh: Your results are ready to view... (GHS 0.00)
Failed: invalid Email recipient ama.com
Push to tok_abc12345: New notice posted (GHS 0.00)
Failed: invalid Push recipient abc
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 09:00
```

### My answers

When I tried new Notification(...) in main, I got this error:
```
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        NotificationService service = new NotificationService(); new Notification("a", "b");
                                                                 ^
1 error
```
Notification is abstract and some of its methods have no body, so I can only create objects of its subclasses.

Notification is an abstract class because all notifications share fields and code, such as send(). Schedulable is an interface because it is an extra ability that only SMS and email have.

## My AI statement

I used Claude, an AI tool by Anthropic. It guided me step by step through the Java code, the commands and this README, and explained them. I ran the programs and uploaded them to GitHub.
