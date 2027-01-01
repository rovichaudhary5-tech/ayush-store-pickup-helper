# Reflection: Ayush General Store – Evening Pickup Order Helper

## What I Got Wrong at the Start
At the beginning, I thought about making this a much bigger project—like a full web app with user logins, a database, and live inventory tracking. After looking at how Ayush General Store actually works during the 7:00 PM – 8:30 PM evening rush, I realized my dad doesn't need another complicated dashboard to maintain. He just needs a fast way to check Ashwani's (or any commuter's) list against what is on the shelf, catch low-stock or out-of-stock items like eggs and curd, and send a quick WhatsApp bill before the customer walks in.

I also missed a few practical edge cases early on. For example, my initial item list didn't include everyday staples like Chawal, Toor Dal, Mustard Oil, and Hair Oil that customers regularly forget until evening, and I hadn't planned for malformed CSV rows or bad numeric inputs in `data.csv`.

## What I Decided to Cut
To keep the tool usable and finish on time, I intentionally cut:
- **Database and user logins:** A simple local `data.csv` file is much easier to inspect and edit than setting up SQL or authentication.
- **Online payment and *udhaar* (credit) tracking:** Customers already pay at pickup, so automating payments would have added unnecessary complexity.
- **Fuzzy search / NLP parsing:** Instead of guessing what a typo means, the CLI strictly matches exact item names so it never accidentally packs the wrong brand or size.

## Where AI Helped and Where It Wasted Time
- **Where AI helped:** AI was useful for quickly structuring the initial Java CLI boilerplate (`PickupOrderHelper.java`), adding edge-case checks for malformed CSV rows, and generating the formatted WhatsApp acknowledgement string.
- **Where it wasted time:** I spent extra time dealing with small setup mismatches—like remembering to type `demo` instead of `sample`, dealing with VS Code vs. Notepad paths when creating `README.md`, and realizing my laptop's OS couldn't run built-in screen recording (so I had to record the demo using my phone and upload it via Google Drive with public link permissions).

## What I Would Improve Next
If I had more time, I would add case-insensitive partial matching (so typing `"milk"` lists both Mother Dairy and Amul Gold options) and automatically update `stock_qty` inside `data.csv` once an order is confirmed for pickup.