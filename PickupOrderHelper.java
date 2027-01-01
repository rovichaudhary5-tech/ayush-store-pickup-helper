import java.io.*;
import java.util.*;

public class PickupOrderHelper {

    static class InventoryItem {
        int id;
        String name;
        String category;
        String unit;
        double price;
        int stockQty;
        int lowStockThreshold;
        String notes;

        InventoryItem(int id, String name, String category, String unit,
                      double price, int stockQty, int lowStockThreshold, String notes) {
            this.id = id;
            this.name = name;
            this.category = category;
            this.unit = unit;
            this.price = price;
            this.stockQty = stockQty;
            this.lowStockThreshold = lowStockThreshold;
            this.notes = notes;
        }
    }

    static class OrderRequest {
        String itemName;
        int qty;

        OrderRequest(String itemName, int qty) {
            this.itemName = itemName.trim();
            this.qty = qty;
        }
    }

    public static Map<String, InventoryItem> loadInventory(String filePath) {
        Map<String, InventoryItem> inventory = new LinkedHashMap<>();
        int lineNumber = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                if (lineNumber == 1 || line.trim().isEmpty()) {
                    continue; // Skip header and blank lines
                }

                String[] parts = line.split(",", -1);
                if (parts.length < 7) {
                    System.out.println("[WARNING] Skipping malformed row " + lineNumber + ": " + line);
                    continue;
                }

                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    String category = parts[2].trim();
                    String unit = parts[3].trim();
                    double price = Double.parseDouble(parts[4].trim());
                    int stockQty = Integer.parseInt(parts[5].trim());
                    int lowThreshold = Integer.parseInt(parts[6].trim());
                    String notes = parts.length > 8 ? parts[8].trim() : "";

                    if (price < 0 || stockQty < 0 || name.isEmpty()) {
                        System.out.println("[WARNING] Skipping invalid values at row " + lineNumber + ": " + line);
                        continue;
                    }

                    inventory.put(name.toLowerCase(), new InventoryItem(
                            id, name, category, unit, price, stockQty, lowThreshold, notes));
                } catch (NumberFormatException e) {
                    System.out.println("[WARNING] Skipping bad numeric row " + lineNumber + ": " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Could not read " + filePath + ": " + e.getMessage());
        }

        return inventory;
    }

    public static void processOrder(Map<String, InventoryItem> inventory,
                                    String customerName,
                                    String pickupTime,
                                    List<OrderRequest> requests) {
        double totalBill = 0.0;
        List<String> readyItems = new ArrayList<>();
        List<String> lowStockWarnings = new ArrayList<>();
        List<String> unavailableItems = new ArrayList<>();

        System.out.println("\n=== AYUSH GENERAL STORE: PICKUP ORDER CHECK ===");
        System.out.println("Customer   : " + customerName);
        System.out.println("Pickup Time: " + pickupTime);
        System.out.println("-----------------------------------------------");

        for (OrderRequest req : requests) {
            InventoryItem item = inventory.get(req.itemName.toLowerCase());

            if (item == null) {
                unavailableItems.add(req.itemName + " (Not found in store list)");
                System.out.println("[MISSING]      " + req.itemName + " x" + req.qty);
                continue;
            }

            if (item.stockQty == 0) {
                unavailableItems.add(item.name + " (Out of stock)");
                System.out.println("[OUT OF STOCK] " + item.name + " x" + req.qty + " | Shelf: 0");
            } else if (item.stockQty < req.qty) {
                double partialCost = item.stockQty * item.price;
                totalBill += partialCost;
                readyItems.add(item.name + " x" + item.stockQty + " (Rs." + String.format("%.0f", partialCost) + ")");
                unavailableItems.add(item.name + " (Only " + item.stockQty + " left, requested " + req.qty + ")");
                lowStockWarnings.add(item.name + " (Left on shelf: " + item.stockQty + ")");
                System.out.println("[PARTIAL]      " + item.name + " | Can pack: " + item.stockQty + "/" + req.qty + " | Rs." + String.format("%.0f", partialCost));
            } else {
                double cost = req.qty * item.price;
                totalBill += cost;
                readyItems.add(item.name + " x" + req.qty + " (Rs." + String.format("%.0f", cost) + ")");
                int remaining = item.stockQty - req.qty;
                System.out.println("[AVAILABLE]    " + item.name + " x" + req.qty + " | Rs." + String.format("%.0f", cost) + " (Remaining: " + remaining + ")");

                if (remaining <= item.lowStockThreshold) {
                    lowStockWarnings.add(item.name + " (Only " + remaining + " left after this order)");
                }
            }
        }

        System.out.println("-----------------------------------------------");
        System.out.println("Estimated Total to Pay at Pickup: Rs." + String.format("%.0f", totalBill));

        if (!lowStockWarnings.isEmpty()) {
            System.out.println("\n[SHOPKEEPER ALERT - Low Stock]:");
            for (String warning : lowStockWarnings) {
                System.out.println(" - " + warning);
            }
        }

        System.out.println("\n--- READY-TO-SEND WHATSAPP ACKNOWLEDGEMENT ---");
        StringBuilder msg = new StringBuilder();
        msg.append("Hi ").append(customerName).append(", Ayush General Store here.\n");
        msg.append("For your ").append(pickupTime).append(" pickup:\n");
        if (!readyItems.isEmpty()) {
            msg.append("Available & Ready to Pack: ").append(String.join(", ", readyItems)).append(".\n");
        }
        if (!unavailableItems.isEmpty()) {
            msg.append("Unavailable / Partial: ").append(String.join(", ", unavailableItems)).append(".\n");
        }
        msg.append("Total bill: Rs.").append(String.format("%.0f", totalBill)).append(". Please pay when you pick up!");
        System.out.println(msg);
    }

    public static void main(String[] args) {
        String csvFile = "data.csv";
        Map<String, InventoryItem> inventory = loadInventory(csvFile);

        if (inventory.isEmpty()) {
            System.out.println("No inventory loaded. Check data.csv.");
            return;
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter customer name (press Enter for 'Ashwani'): ");
        String customer = sc.nextLine().trim();
        if (customer.isEmpty()) customer = "Ashwani";

        System.out.print("Enter pickup time (press Enter for '7:30 PM'): ");
        String pickupTime = sc.nextLine().trim();
        if (pickupTime.isEmpty()) pickupTime = "7:30 PM";

        System.out.println("Enter items as 'Item Name:Qty' (one per line). Type 'done' to finish.");
        System.out.println("Example: Mother Dairy Full Cream Milk:2  (or type 'demo' to run sample order)");

        List<OrderRequest> requests = new ArrayList<>();
        while (true) {
            System.out.print("> ");
            String input = sc.nextLine().trim();
            if (input.equalsIgnoreCase("done")) {
                break;
            }
            if (input.equalsIgnoreCase("demo")) {
                requests.add(new OrderRequest("Mother Dairy Full Cream Milk", 2));
                requests.add(new OrderRequest("Britannia Bread", 1));
                requests.add(new OrderRequest("Farm Eggs", 1));
                requests.add(new OrderRequest("Mother Dairy Curd", 1));
                requests.add(new OrderRequest("Colgate Toothpaste", 1));
                break;
            }
            String[] parts = input.split(":");
            if (parts.length != 2) {
                System.out.println("Use format 'Item Name:Qty' or type 'done'.");
                continue;
            }
            try {
                int qty = Integer.parseInt(parts[1].trim());
                if (qty <= 0) {
                    System.out.println("Quantity must be greater than 0.");
                    continue;
                }
                requests.add(new OrderRequest(parts[0].trim(), qty));
            } catch (NumberFormatException e) {
                System.out.println("Quantity must be a valid number.");
            }
        }

        if (requests.isEmpty()) {
            System.out.println("No items entered.");
            return;
        }

        processOrder(inventory, customer, pickupTime, requests);
        sc.close();
    }
}