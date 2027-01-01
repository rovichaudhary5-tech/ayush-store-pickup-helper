# Ayush General Store – Evening Pickup Order Helper

A lightweight Java CLI tool built for **Ayush General Store** to help the shopkeeper quickly handle evening pickup pre-orders from office-going customers (like **Ashwani**), who remember grocery items in the morning and want them checked, priced, and packed before arriving at 7–8 PM.

## How to Run
1. Ensure Java (JDK 11+) is installed.
2. Keep `PickupOrderHelper.java` and `data.csv` in the same folder.
3. Compile and run:
   ```bash
   javac PickupOrderHelper.java
   java PickupOrderHelper

## Sample Output
```text
=== AYUSH GENERAL STORE: PICKUP ORDER CHECK ===
Customer   : Ashwani
Pickup Time: 7:30 PM
-----------------------------------------------
[AVAILABLE]    Mother Dairy Full Cream Milk x2 | Rs.68 (Remaining: 12)
[AVAILABLE]    Britannia Bread x1 | Rs.45 (Remaining: 6)
[OUT OF STOCK] Farm Eggs x1 | Shelf: 0
[AVAILABLE]    Mother Dairy Curd x1 | Rs.35 (Remaining: 2)
[AVAILABLE]    Colgate Toothpaste x1 | Rs.68 (Remaining: 8)
-----------------------------------------------
Estimated Total to Pay at Pickup: Rs.216

[SHOPKEEPER ALERT - Low Stock]:
 - Mother Dairy Curd (Only 2 left after this order)

--- READY-TO-SEND WHATSAPP ACKNOWLEDGEMENT ---
Hi Ashwani, Ayush General Store here.
For your 7:30 PM pickup:
Available & Ready to Pack: Mother Dairy Full Cream Milk x2 (Rs.68), Britannia Bread x1 (Rs.45), Mother Dairy Curd x1 (Rs.35), Colgate Toothpaste x1 (Rs.68).
Unavailable / Partial: Farm Eggs (Out of stock).
Total bill: Rs.216. Please pay when you pick up!
## Screen Recording
- Demo video link: https://drive.google.com/file/d/1RfSJNHp8aNdz_ciQEI5CX5qQDTq5UJ6V/view?usp=drive_link/view (Recorded via phone due to OS screen-recording limitation)