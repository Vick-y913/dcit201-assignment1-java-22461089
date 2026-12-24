# DCIT 201: Programming I, Assignment 1

**Name:** Adzinyo Victoria
**Student ID:** 22461089
**Repository:**https://github.com/Vick-y913/dcit201-assignment1-java-22461089

Requires Java 16 or later (tested with Java 21).

## Question 1: Encapsulation

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Valid deposit of 8000: true
Invalid deposit of -50: false
Invalid deposit of 0: false
Withdraw 100 with wrong PIN: false
Withdraw 0: false
Withdraw 1000 with correct PIN: true
Transfer 800 to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Kofi withdraws 2000 (more than balance): false
Withdraw 3500 (breaks daily limit): false
Change PIN with wrong old PIN: false
Change PIN to 12ab: false
Change PIN to 5678: true
Withdraw with old PIN: false
Withdraw with new PIN: true
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama's phone: 024****567, transactions: 4
Kofi's transactions: 1
Ama Mensah (024****567): GHS 6190.00
Kofi Boateng (055****543): GHS 800.00
```

### Why there is no setBalance() and no getPin()

The balance should only change through deposit, withdraw and transfer, because these check the rules. A setBalance() method would let any code set any amount, skipping the PIN, the daily limit and the transaction count. A getPin() method would let any code read the PIN and then use it to withdraw money. The wallet only needs to check whether a given PIN is correct, so the PIN never has to leave the object.

If balance were public, other code could write `wallet.balance = 1000000;` or `wallet.balance = -500;`. Money could be created or lost without any check or record.

## Question 2: Inheritance

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Vehicle: Reg: GR-1000-24 | Capacity: 5
  Fare for 20 km: GHS 35.00
Trotro: Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
  Fare for 20 km: GHS 19.00
Taxi: Reg: GT-2222-23 | Capacity: 4 | A/C: Yes
  Fare for 20 km: GHS 48.00
Taxi: Reg: GW-3333-22 | Capacity: 4 | A/C: No
  Fare for 20 km: GHS 40.00
IntercityBus: Reg: AS-4444-24 | Capacity: 45 | Company: STC
  Fare for 20 km: GHS 50.00
VipBus: Reg: GE-5555-25 | Capacity: 35 | Company: VIP Jeoun | Wi-Fi: Yes
  Fare for 20 km: GHS 75.00
```

### Class hierarchy

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Overriding getRegistrationNumber() in Taxi

I temporarily added this to Taxi:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI";
}
```

The compiler error was:

```
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

getRegistrationNumber() is declared `final` in Vehicle, so no subclass may override it. This guarantees that every vehicle reports its real registration number.

## Question 3: Polymorphism

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
S001 | Akosua Owusu | Salaried | GHS 4000.00
H001 | Yaw Asante | Hourly | GHS 3500.00
C001 | Efua Sam | Commission | GHS 2500.00
I001 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 11200.00
Bonus for Akosua Owusu (10%): GHS 400.00
Bonus for Akosua Owusu (15%): GHS 600.00
Akosua Owusu is on a fixed amount.
Yaw Asante worked 170.0 hours.
Efua Sam sold goods worth GHS 20000.00.
Kwame Addo is on a fixed amount.
H002 | Esi Quaye | Hourly | GHS 3200.00
```

### Compile-time and run-time polymorphism

**Compile-time polymorphism (method overloading):** Payroll has two calculateBonus methods, `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. The compiler chooses one by looking at the arguments.

**Run-time polymorphism (method overriding):** HourlyEmployee and CommissionEmployee override calculatePay(), and HourlyEmployee, CommissionEmployee and Intern override getRole(). The calls in toString() and totalPayroll() run the version that belongs to the actual object.

### Why each employee prints the correct role

The array type Employee[] only says what kind of reference each element is. Each element still refers to an object of its own class. When getRole() is called, Java looks at the class of the object at run time (dynamic method dispatch), so an Intern runs Intern's getRole() even though it is stored as an Employee.

## Question 4: Abstraction

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Lab moved to Friday. (cost GHS 0.05)
SMS to 0559876543: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (cost GHS 0.10)
FAILED: invalid recipient '12345' for SMS
Email to student@st.ug.edu.gh: Your DCIT 201 assignment has b... (cost GHS 0.00)
FAILED: invalid recipient 'student.ug.edu' for Email
Push to tok_abc12345: New notice posted. (cost GHS 0.00)
FAILED: invalid recipient 'tok_1' for Push
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0559876543 scheduled for 2027-01-15 09:00
Email to student@st.ug.edu.gh scheduled for 2027-01-15 09:00
```

### Trying new Notification(...)

I temporarily added `Notification n = new Notification("0241234567", "Hi");` to main. The compiler error was:

```
NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

Notification is abstract. It has methods with no body (getChannel, isValidRecipient and getCost), so Java does not allow an object of it to be created directly. Only a subclass that implements them can be created.

### Why Notification is an abstract class and Schedulable is an interface

Every notification is a kind of Notification and shares the same data (recipient and message) and the same send() method. An abstract class can hold those fields, a constructor and a final method. Schedulable describes an extra ability that only some notifications have. It needs no shared data, and a class can implement an interface while already extending another class. This is why SMS and email are Schedulable and push is not.

## AI use statement

I used Claude (an AI tool by Anthropic) to write the Java code, the test programs and a draft of this README.
