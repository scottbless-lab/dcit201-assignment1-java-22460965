NAME: SCOTT BLESSING YAWSON
STUDENT ID:22460965
LINK TO REPOSITORY:https://github.com/scottbless-lab/dcit201-assignment1-java-22460965
HOW TO RUN: The question can be executed by running the MomoWalletTest,PayrollTest and NotificationTest in each of the folder

QUESTION ONE OUTPUT
Scott (024****356): GHS 0.00
Blessing (050****222): GHS 0.00
You have deposited GHS 150.00
Scott (024****356): GHS 150.00
You have attempted to deposit GHS -10.00
Scott (024****356): GHS 150.00
Withdrawal Successful: false
Withdrawal Successful: false
Transfer successful: false
Withdrawal successful: false
Withdrawal successful: false
PIN changed successfully: false
Exception caught: The phone number must be equal to 10 digit and must start with 0!

===== FINAL WALLET DETAILS =====
Scott (024****356): GHS 150.00
Blessing (050****222): GHS 0.00

===== TRANSACTION COUNTS =====
Ama's transactions: 1
Kofi's transactions: 0


QUESTION TWO OUTPUT
Reg:GR-5434-24|Capacity: 24
The fare for 20 km: GHC 46.0
--------------------------------
Reg:GR-2222-24|Capacity: 18Route: Accra - Madina
The fare for 20 km: GHC 24.0
--------------------------------
Reg:GR-3333-24|Capacity: 4A/C: Yes
The fare for 20 km: GHC 40.8
--------------------------------
Reg:GR-4444-24|Capacity: 50Company: STC
The fare for 20 km: GHC 50.0
--------------------------------
Reg:GR-1355-24|Capacity: 30Company: VIP SCOTT | Wi-Fi: true
The fare for 20 km: GHC 75.0


QUESTION THREE OUTPUT
========== EMPLOYEE PAYROLL ==========
Staff ID: EMPLY001
Name: Blessing Scott
Role: Salaried Employee
Pay: GHS 7560.0
--------------------------------
Staff ID: EMPLY002
Name: Mary Jackson
Role: Hourly Employee
Pay: GHS 3000.0
--------------------------------
Staff ID: EMPLY013
Name: Kofi Antwi
Role: Commission Employee
Pay: GHS 2420.0
--------------------------------
Staff ID: EMPLY014
Name: Ben Bright
Role: Internship role
Pay: GHS 1200.0
--------------------------------
Total Payroll: GHS 14180.0

========== BONUS CALCULATIONS ==========
10% Bonus for Blessing: GHS 756.0
15% Bonus for Blessing: GHS 1134.0

========== EMPLOYEE DESCRIPTIONS ==========
Blessing Scott is a salaried employee.
Mary Jackson worked 150.0 hours.
Kofi Antwi made sales of GHS 1200.0
Ben Bright is on a fixed stipend.

QUESTION FOUR OUTPUT
===== SENDING NOTIFICATIONS =====
Channel: SMS, Recipient: 0241234567, Message: Your account has been credited..., Cost: GHS 0.05
Channel: Email, Recipient: blessingscott176@gmail.com, Message: Welcome! Your registration was..., Cost: GHS 0.00
Channel: Push Notification, Recipient: token_12345678, Message: You have a new notification., Cost: GHS 0.00

Total Cost: GHS 0.05

===== SCHEDULING NOTIFICATIONS =====
SMS scheduled for 0241234567 at 2026-12-23 11:35 AM
Email scheduled for blessingscott176@gmail.com at 2026-12-23 11:35 AM


ENCAPSULATION
The setBalance() method is not provided because the balance should not be changed directly from outside the class. The balance is accessed through deposit(),withdraw() and transfer() methods which validates every transaction before changing the balance. As a result, it prevent unauthorized changes.
The getPin() method is not provided because it is a confidential information. So allowing it to be retrieved using the get getPin() make it exposed to unauthorized access. Therefore, pin must not have getPin() method.
If the balance is made public, other classes can change the value of it without following the wallet’s rules. This could allow unauthorized money creation, incorrect transactions and financial losses. Therefore, balance should not be public.


INHERITANCE
                    Vehicle
                        |
                        |
        --------------------------------------
            |           |               |
      IntercityBus      Taxi		Trotro
            |
        VipBus

public final String getRegistrationNumber() {
return registrationNumber;
}
@Override
public String getRegistrationNumber() {
return "Taxi Registration";
}

Compiler error message:
getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle
overridden method is final
The error occurs because the getRegistrationNumber() method in the Vehicle class was declared using the final keyword. Also in java, a method declared as final cannot be overridden by any subclass.

POLYMORPHISM
Compile-time polymorphism occurs when a class has multiple methods with the same name but different parameter lists.This methods are calculateSalary() and calculateSalary(double bonus).So during the compilation, the complier determines the method tobe executed based on the given argument supplied to the method.

Run-time polymorphism occurs when a subclass overrides a method inherited from its parent class.From the code public String getRole() was from the parent class “Employee” and the child classes thus” CommissionEmployee and SalariedEmployee” override the method.

Java uses dynamic method dispatch to determine which overridden method to execute at runtime. The array type is Employee[], but it stores objects of different subclasses. Therefore, each employee prints the correct role because Java checks the actual object type at runtime, not just the reference type (Employee).

ABSTRACTION
If you try to create a Notification object directly in your main method:
public class Main {
public static void main(String[] args) {
Notification notification = new Notification("123456789", "Hello");
}
}
The compiler error was “Notification is abstract; cannot be instantiated”. The error occurs because Notification is an abstract class. In Java, an abstract class cannot be instantiated directly using the new keyword.
Schedulable is an interface because it defines scheduling abilities that different classes can implement, regardless of their inheritance relationship.

AI DECLARATION
I used AI to explain some of the concept and show me how to implement and test.
