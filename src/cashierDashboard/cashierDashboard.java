
package cashierDashboard;

import config.config;
import Main.Main;
import java.util.List;
import java.util.Map;

public class cashierDashboard {
    
    public void viewCustomer() {
        config con = new config();

        String sql = "SELECT u_id, u_fname, u_email, u_contact, u_status FROM tbl_user WHERE u_role = 'Customer'";
        String[] headers = {"ID", "Full Name", "Email", "Contact", "Status"};
        String[] columns = {"u_id", "u_fname", "u_email", "u_contact", "u_status"};

        con.viewRecords(sql, headers, columns);
    }

    public void viewAllOrders() {
        config con = new config();

       String sql = "SELECT o.o_id, u.u_fname AS customer_name, o.total_amount, o.o_status, o.o_date " +
                "FROM tbl_order o " +
                "JOIN tbl_user u ON o.u_id = u.u_id " +
                "ORDER BY o.o_date DESC";

        String[] headers = {"Order ID", "Customer", "Total", "Status", "Date"};
        String[] columns = {"o_id", "customer_name", "total_amount", "o_status", "o_date"};

        con.viewRecords(sql, headers, columns);
    }

    // ✅ Approve pending orders
    public void approveOrder() {
        config con = new config();

        viewAllOrders();
        System.out.print("\nEnter Order ID to Approve: ");
        int oid = Main.inp.nextInt();
        Main.inp.nextLine();

        String check = "SELECT * FROM tbl_order WHERE o_id = ?";
        List<Map<String, Object>> result = con.fetchRecords(check, oid);

        if (result.isEmpty()) {
            System.out.println("Invalid Order ID.");
            return;
        }

        String status = result.get(0).get("o_status").toString();
        if (status.equalsIgnoreCase("Approved")) {
            System.out.println("Order already approved.");
            return;
        }

        String update = "UPDATE tbl_order SET o_status = ? WHERE o_id = ?";
        con.updateRecord(update, "Approved", oid);

        System.out.println("Order approved successfully!");
    }
}
