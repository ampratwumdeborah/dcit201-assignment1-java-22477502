# DCIT 201 Assignment 1 (Java)

Ampratwum Deborah Serwaa
22477502
https://github.com/YOUR-USERNAME/dcit201-assignment1-java-22477502

Question 1
cd q1-encapsulation
javac \*.java
java WalletTest

Question 2
cd q2-inheritance
javac \*.java
java VehicleTest

Question 3
cd q3-polymorphism
javac \*.java
java PayrollTest

Question 4
cd q4-abstraction
javac \*.java
java NotificationTest

Output

Question 1
--- Deposits ---
Serwaa deposits 8000: SUCCESS
Serwaa deposits -50: REJECTED
--- Withdrawals and transfer ---
Serwaa withdraws 100 with wrong PIN: REJECTED
Serwaa withdraws 1000: SUCCESS
Serwaa sends Deborah 500: SUCCESS
Serwaa sends to her own wallet: REJECTED
Serwaa sends to null: REJECTED
Deborah withdraws 900 (more than balance): REJECTED
Serwaa withdraws 4000 (breaks daily limit): REJECTED
--- PIN change ---
Deborah changes PIN with wrong old PIN: REJECTED
Deborah changes PIN to 4321: SUCCESS
--- Invalid phone number ---
Caught: Phone number must be 10 digits starting with 0
--- Final wallets ---
Serwaa (024\***\*567): GHS 6500.00
Deborah (020\*\***543): GHS 500.00

Question 2
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: AS-9012-22 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GT-3456-25 | Capacity: 40 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 75.00

Question 3
S001 | Serwaa | Salaried | GHS 4000.00
H002 | Deborah | Hourly | GHS 3500.00
C003 | David | Commission | GHS 2000.00
I004 | Rose | Intern | GHS 1200.00
Total payroll: GHS 10700.00
Serwaa's default bonus: GHS 400.00
Serwaa's 15% bonus: GHS 600.00
Serwaa is on a fixed amount
Deborah worked 170.0 hours
David sold GHS 10000.0
Rose is on a fixed amount

Question 4
SMS to 0241234567: Serwaa, lectures start Monday. (GHS 0.05)
SMS to 0209876543: aaaaaaaaaaaaaaaaaaaaaaaaaaaaaa... (GHS 0.10)
Email to deborah@example.com: Deborah, your results are now ... (GHS 0.00)
Push to tok_david12345: David, the lab is open. (GHS 0.00)
FAILED: invalid Email recipient rose.example.com
Total cost: GHS 0.15
--- Scheduling ---
SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
Email to deborah@example.com scheduled for 2027-01-11 08:00

Question 1
There is no setBalance() because anyone could change the balance without following the rules. There is no getPin() because the PIN is secret and only the wallet needs to check it. If balance were public, code could set it to any amount, even a negative one, without a PIN or the daily limit.

Question 2
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
└── VipBus

Compiler error:

Taxi.java:27: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber()
^
overridden method is final
1 error

getRegistrationNumber() is final in Vehicle, so Taxi cannot override it. This means every vehicle returns its real registration number.

Question 3
Compile-time polymorphism is in Payroll, where there are two calculateBonus methods with different parameters. Java chooses one when compiling.

Run-time polymorphism is when the child classes override calculatePay() and getRole(). Java chooses which version to run while the program is running.

Each employee prints the correct role although the array is Employee[] because Java looks at the actual object, not the array type.

### Question 4

Compiler error:
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated Notification n = new Notification("a", "b"); ^
1 error

Notification is abstract, so an object of it cannot be created. It is an abstract class because all channels share the recipient, message and send() method. Schedulable is an interface because it is an ability that only SMS and email have.

AI use
I used Claude (an AI tool) to explain errors and alos draft the README.
