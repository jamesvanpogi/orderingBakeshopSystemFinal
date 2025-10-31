
    package customerDashboard;

    import Main.Main;
    import config.config;
    import java.sql.*;
    import java.util.*;;


    public class customerDashboard {

        public class OrderItem {
            private int productId;
            private int quantity;
            private float subtotal;

            public OrderItem(int productId, int quantity, float subtotal) {
                this.productId = productId;
                this.quantity = quantity;
                this.subtotal = subtotal;
            }

            public int getProductId() { return productId; }
            public int getQuantity() { return quantity; }
            public float getSubtotal() { return subtotal; }
        }

        public void placeOrder() {
            config con = new config();
            List<OrderItem> orderItems = new ArrayList<>();
            
            System.out.println("\n===================================");
            System.out.println("           PLACE ORDER");
            System.out.println("===================================");

            String sql = "SELECT * FROM tbl_product";
            String[] headers = {"ID", "Name", "Price", "Stock"};
            String[] columns = {"p_id", "p_name", "p_price", "p_stock"};
            con.viewRecords(sql, headers, columns);

            float totalAmount = 0;

            while (true) {
                System.out.print("\nEnter Product ID to order (0 to finish): ");
                int pid = Main.inp.nextInt();
                Main.inp.nextLine();
                if (pid == 0) break; 

                System.out.print("Enter Quantity: ");
                int qty = Main.inp.nextInt();
                Main.inp.nextLine();

                String priceQuery = "SELECT p_price, p_stock FROM tbl_product WHERE p_id = ?";
                List<Map<String, Object>> productData = con.fetchRecords(priceQuery, pid);

                if (productData.isEmpty()) {
                    System.out.println("Invalid product ID.");
                    continue;
                }

                float price = Float.parseFloat(productData.get(0).get("p_price").toString());
                int stock = Integer.parseInt(productData.get(0).get("p_stock").toString());

                if (qty > stock) {
                    System.out.println("Not enough stock. Available: " + stock);
                    continue;
                }

                float subtotal = price * qty;
                totalAmount += subtotal;

                orderItems.add(new OrderItem(pid, qty, subtotal));

                String updateStock = "UPDATE tbl_product SET p_stock = ? WHERE p_id = ?";
                con.updateRecord(updateStock, stock - qty, pid);

                System.out.println("Added to order: " + qty + "x (Product ID: " + pid + ")");
            }

            if (orderItems.isEmpty()) {
                System.out.println("No items ordered. Order cancelled.");
                return;
            }

            String sqlOrder = "INSERT INTO tbl_order (u_id, total_amount, o_status, o_date) VALUES (?, ?, 'Pending', datetime('now'))";
            int orderId = con.addRecordReturnId(sqlOrder, Main.loggedInUserId, totalAmount);

            if (orderId > 0) {

                for (OrderItem item : orderItems) {
                    String sqlItem = "INSERT INTO tbl_order_item (o_id, p_id, quantity, subtotal) VALUES (?, ?, ?, ?)";
                    con.addRecord(sqlItem, orderId, item.getProductId(), item.getQuantity(), item.getSubtotal());
                }
                System.out.println("\nOrder placed successfully!");
                System.out.println("Order ID: " + orderId);
                System.out.println("Total Amount: ₱" + totalAmount);
            } else {
                System.out.println("Failed to place order.");
            }
        }

        public void viewMyOrders() {
            if (Main.loggedInUserId <= 0) {
                System.out.println("Error: No logged-in user found. Please log in again.");
                return;
            }

            config con = new config();

            System.out.println("\n===================================");
            System.out.println("          MY ORDERS");
            System.out.println("===================================");

            String sql =
                    "SELECT o.o_id, o.total_amount, o.o_status, o.o_date " +
                    "FROM tbl_order o " +
                    "WHERE o.u_id = ? " +
                    "ORDER BY o.o_date DESC";

            List<Map<String, Object>> orders = con.fetchRecords(sql, Main.loggedInUserId);

            if (orders.isEmpty()) {
                System.out.println("You have no orders yet.");
                return;
            }

            for (Map<String, Object> order : orders) {
                int orderId = (int) order.get("o_id");
                System.out.println("\nOrder ID: " + orderId);
                System.out.println("Total Amount: ₱" + order.get("total_amount"));
                System.out.println("Date: " + order.get("o_date"));
                System.out.println("Status: " + order.get("o_status"));

                String itemQuery = 
                    "SELECT p.p_name, oi.quantity, oi.subtotal " +
                    "FROM tbl_order_item oi " +
                    "JOIN tbl_product p ON oi.p_id = p.p_id " +
                    "WHERE oi.o_id = ?";

                List<Map<String, Object>> items = con.fetchRecords(itemQuery, orderId);

                if (!items.isEmpty()) {
                    System.out.println("   Items:");
                    for (Map<String, Object> item : items) {
                        System.out.println("   - " + item.get("p_name") +
                                " (Qty: " + item.get("quantity") +
                                ", Subtotal: ₱" + item.get("subtotal") + ")");
                    }
                } else {
                    System.out.println("No items found for this order.");
                }
                System.out.println("-----------------------------------");
            }
        }

        public void editProfile() {
            config con = new config();

            System.out.println("\n=========================");
            System.out.println("EDIT PROFILE");
            System.out.println("=========================");

            System.out.print("Enter new Fullname: ");
            String fname = Main.inp.nextLine();

            System.out.print("Enter new Contact Number: ");
            String contact = Main.inp.nextLine();

            String sql = "UPDATE tbl_user SET u_fname = ?, u_contact = ? WHERE u_id = ?";
            con.updateRecord(sql, fname, contact, Main.loggedInUserId);

            System.out.println("Profile updated successfully!");
        }
    }
