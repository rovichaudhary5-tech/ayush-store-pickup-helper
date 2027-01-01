# Research & Design Notes: Ayush General Store – Evening Pickup Order Helper

## 1. Problem Statement
**Ayush General Store** is a local neighborhood kirana shop that gets busy during the evening rush (**7:00 PM – 8:30 PM**). Office-going customers like **Ashwani** often remember what groceries they need in the morning, but by evening they either forget items or arrive at the shop only to find that key staples (like milk, bread, eggs, or curd) are out of stock.

The goal is to build a lightweight, dependency-free **Java (JDK 11+) CLI tool** (`PickupOrderHelper.java`) that lets the shopkeeper:
1. Check a customer's pickup list against a local `data.csv` inventory snapshot.
2. Flag `AVAILABLE`, `LOW_STOCK`, `PARTIAL`, `OUT_OF_STOCK`, and `MISSING` items.
3. Calculate the exact pickup bill in INR (`Rs.`).
4. Generate a ready-to-copy **WhatsApp acknowledgement message** with the customer's name, pickup time, available items, unavailable items, and total bill.

## 2. Design Decisions & Trade-offs
- **CLI instead of Web/Mobile App:** The shopkeeper needs speed during peak hours without logging into a dashboard or maintaining a server. A local terminal tool runs in seconds.
- **CSV (`data.csv`) instead of a Database:** A 23-item CSV catalog is easy to open, edit, and verify in any text editor or spreadsheet without installing SQL.
- **Exact Name Matching instead of Fuzzy Search:** Strict matching prevents accidentally packing the wrong brand or packet size (e.g., packing the wrong milk brand).
- **No Online Payments or *Udhaar* Tracking:** Customers already pay in person at pickup, so keeping billing as a simple pickup estimate avoids unnecessary complexity.
- **Standard JDK Libraries Only:** Uses `BufferedReader`, `LinkedHashMap`, `BigDecimal`, and `Scanner` so the tool compiles and runs anywhere with `javac PickupOrderHelper.java && java PickupOrderHelper`.

## 3. Target Console & WhatsApp Output
When checking a sample 5-item order (e.g., Ashwani for 7:30 PM pickup), the tool produces:
- Item-by-item stock status (`AVAILABLE`, `OUT OF STOCK`, remaining shelf count)
- Estimated total in INR (`Rs.`)
- Low-stock shopkeeper alerts (e.g., Mother Dairy Curd running low)
- A copy-ready WhatsApp confirmation message for the customer