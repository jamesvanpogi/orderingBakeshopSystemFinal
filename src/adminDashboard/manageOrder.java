
package adminDashboard;

import Main.Main;   
import cashierDashboard.cashierDashboard;
import config.config;
import java.util.List;
import java.util.Map;


public class manageOrder {
    
    public void viewOrderDetails() {
        config con = new config();

        System.out.println("\n========================");
        System.out.println("VIEW ORDER DETAILS");
        System.out.println("========================");

        System.out.print("Enter Order ID: ");
        int oid = Main.inp.nextInt();
        Main.inp.nextLine();

        String checkOrder = "SELECT o.o_id, u.u_fname AS customer_name, o.total_amount, o.o_status, o.o_date " +
                            "FROM tbl_order o " +
                            "JOIN tbl_user u ON o.u_id = u.u_id " +
                            "WHERE o.o_id = ?";
        List<Map<String, Object>> orderResult = con.fetchRecords(checkOrder, oid);

        if (orderResult.isEmpty()) {
            System.out.println("Order not found.");
            return;
        }

        Map<String, Object> order = orderResult.get(0);

        System.out.println("\nOrder ID: " + order.get("o_id"));
        System.out.println("Customer: " + order.get("customer_name"));
        System.out.println("Total Amount: ₱" + order.get("total_amount"));
        System.out.println("Status: " + order.get("o_status"));
        System.out.println("Date: " + order.get("o_date"));

        String orderItems = "SELECT p.p_name, oi.quantity, oi.subtotal " +
                            "FROM tbl_order_item oi " +
                            "JOIN tbl_product p ON oi.p_id = p.p_id " +
                            "WHERE oi.o_id = ?";
        List<Map<String, Object>> items = con.fetchRecords(orderItems, oid);

        if (items.isEmpty()) {
            System.out.println("\nNo items found for this order.");
            return;
        }

        System.out.println("\n-----------------------------------------------------------");
        System.out.println(String.format("| %-25s | %-10s | %-10s |", "Product", "Quantity", "Subtotal"));
        System.out.println("-----------------------------------------------------------");

        for (Map<String, Object> item : items) {
            System.out.println(String.format("| %-25s | %-10s | %-10s |", 
                item.get("p_name"), 
                item.get("quantity"), 
                item.get("subtotal")));
        }

        System.out.println("-----------------------------------------------------------");
    }
    
    public void manageOrder(){
        
        
        String res;
        do{
            System.out.println("\n===============");
            System.out.println("MANAGE ORDER");
            System.out.println("================");

            System.out.println("1. View all orders");
            System.out.println("2. View order details");
            System.out.println("3. Approve Order");
            System.out.println("4. Back");

            System.out.print("\nChoose an option: ");
            String option = Main.inp.nextLine();
            cashierDashboard cd = new cashierDashboard();

            switch(option){

                case "1":
                    cd.viewAllOrders();
                    break;

                case "2":
                    viewOrderDetails();
                    break;

                case "3":
                    cd.approveOrder();
                    break;

                case "4":
                    Main.adminDashboard();
                    return;

                default: System.out.println("\nInvalid inputed, try again.");
                manageOrder();
                return;
            }
            System.out.print("\nDo you want to continue? (yes/no): ");
            res = Main.inp.nextLine();
        }while(res.equals("yes") || res.equals("1"));
        Main.adminDashboard();
        return;
    }
    
}
