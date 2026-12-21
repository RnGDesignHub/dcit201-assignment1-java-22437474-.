# DCIT 201 Assignment 1: Object-Oriented Programming in Java

**Full name:** Emmanuel Ameyaw  
**Student ID:** 22437474  
**Public repository:** https://github.com/RnGDesignHub/dcit201-assignment1-java-22437474-..git

Each question is in a separate folder and has no package declaration. From a question folder, compile and run its test as shown below.

## Question 1: Encapsulation

```sh
cd q1-encapsulation
javac *.java
java WalletTest
```

Sample output:

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer: true
Transfer to same wallet: false
Transfer to null wallet: false
Over-balance withdrawal: false
Daily-limit withdrawal: false
PIN change: true
Wrong old PIN change: false
Invalid phone caught: Phone number must be 10 digits starting with 0.
Ama Mensah (024****567): GHS 4500.00
Kojo Asare (020****321): GHS 1000.00
```

There is no `setBalance()` because it could let outside code bypass deposit and withdrawal checks, including the daily withdrawal limit and transaction counting. There is no `getPin()` because exposing a PIN would compromise wallet security. If `balance` were public, any code could change it to an invalid value, such as a negative amount, or alter it without recording a transaction.

## Question 2: Inheritance

```sh
cd q2-inheritance
javac *.java
java VehicleTest
```

Sample output:

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Legon-Madina | 20 km fare: GHS 21.00
Reg: GR-2222-24 | Capacity: 4 | A/C: Yes | 20 km fare: GHS 60.00
Reg: AS-3456-24 | Capacity: 45 | Company: STC | 20 km fare: GHS 60.00
Reg: BA-4567-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes | 20 km fare: GHS 135.00
VIP bus company: VIP Jeoun
```

Class hierarchy:

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Trying to override `getRegistrationNumber()` in `Taxi` gives a compiler error similar to:

```text
getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```

`Vehicle` declares the method `final`, so subclasses cannot override it. This keeps registration-number access consistent for every vehicle.

## Question 3: Polymorphism

```sh
cd q3-polymorphism
javac *.java
java PayrollTest
```

Sample output:

```text
S001 | Ama Mensah | Salaried | Pay: GHS 5000.00
Ama Mensah is on a fixed amount.
H002 | Kojo Asare | Hourly | Pay: GHS 4375.00
Kojo Asare worked 170.0 hours.
C003 | Esi Owusu | Commission | Pay: GHS 2500.00
Esi Owusu sold GHS 10000.0.
I004 | Yaw Boateng | Intern | Pay: GHS 1200.00
Yaw Boateng is on a fixed amount.
160-hour employee: H005 | Nana Osei | Hourly | Pay: GHS 4000.00
Total payroll: GHS 13075.00
10% bonus: GHS 437.50
15% bonus: GHS 656.25
```

Compile time polymorphism appears in the overloaded `calculateBonus` methods: Java chooses the method by its argument list. Run time polymorphism appears when `Employee` references in the `Employee[]` array call overridden methods such as `calculatePay()` and `getRole()`. `Employee.toString()` calls those methods, so Java dispatches to the actual object's implementation and prints the correct role and pay.

## Question 4: Abstraction

```sh
cd q4-abstraction
javac *.java
java NotificationTest
```

Sample output:

```text
Push notification is schedulable: false
SMS to 0241234567: This SMS is deliberately longer... (GHS 0.10)
Email to student@example.com: Your assignment is due soon. (GHS 0.00)
Push to tok_123456789: A new faculty notice is availab... (GHS 0.00)
Failed: invalid recipient for SMS.
Total cost: GHS 0.10
SMS scheduled for 2026-12-22 09:00 to 0241234567
Email scheduled for 2026-12-22 09:00 to student@example.com
```

Trying `new Notification("recipient", "message")` in `main` gives a compiler error similar to:

```text
Notification is abstract; cannot be instantiated
```

`Notification` is an abstract class because it holds shared recipient and message data and defines a common `send()` operation, while requiring each channel to provide its own channel name, recipient validation, and cost. `Schedulable` is an interface because it defines a capability that some notification classes support; SMS and email can implement it, while push notifications do not have to.

## AI use

I used ChatGPT to help write and check the Java code, prepare the README, and remember the commands for compiling and running the programs. I reviewed the generated code and ran each test program.
