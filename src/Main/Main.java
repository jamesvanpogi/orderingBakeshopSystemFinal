
package Main;


import adminDashboard.manageOrder;
import adminDashboard.manageProduct;
import adminDashboard.manageUser;
import cashierDashboard.cashierDashboard;
import customerDashboard.customerDashboard;
import java.util.Scanner;
import mainDashboard.mainDashboard;


public class Main {
    
    public static Scanner inp = new Scanner(System.in);
    public static int loggedInUserId = -1; 
    
    public static void main(String[] args) {
        
        System.out.println("\n===================================");
        System.out.println("WELCOME TO ORDERING BAKESHOP SYSTEM");
        System.out.println("===================================");
        
        System.out.println("1. Login");
        System.out.println("2. register");
        System.out.println("3. Exit");
        
        System.out.print("\nChoose an option: ");
        String option = inp.nextLine();
        
        mainDashboard md = new mainDashboard();
        
        switch(option){
            
            case "1":
                md.login();
                break;
                
            case "2":
                md.register();
                break;
                
            case "3":
                System.out.println("Exit..");
                break;
                
            default: System.out.println("\nInvalid Inputed, Try again");
            main(null);
            return;
        }
    }
    
    public static void adminDashboard(){
        
        String res;
        do{
            System.out.println("\n===============");
            System.out.println("ADMIN DASHBOARD");
            System.out.println("================");

            System.out.println("1. Manage User");
            System.out.println("2. Manage Products");
            System.out.println("3. Manage Orders");
            System.out.println("4. Reports");
            System.out.println("5. Logout");

            System.out.print("\nchoose an option: ");
            String option = Main.inp.nextLine();
            
            manageUser mu = new manageUser();
            manageProduct mp = new manageProduct();
            manageOrder mo = new manageOrder();
            
            switch(option){

                case "1":
                    mu.manageUser();
                    break;

                case "2":
                    mp.manageProduct();
                    break;
                    
                case "3":   
                    mo.manageOrder();
                    break;
                    
                case "5":
                    main(null);return;
            }
            System.out.print("\nDo you want to continue? (yes/no): ");
            res = Main.inp.nextLine();
        }while(res.equals("yes") || res.equals("1"));
        main(null);
    }
    
    public static void cashierDashboard(){
        
        String res;
        do{
            System.out.println("\n=================");
            System.out.println("CASHIER DASHBOARD");
            System.out.println("=================");

            System.out.println("1. View Product");
            System.out.println("2. Approve Order");
            System.out.println("3. View Orders");
            System.out.println("4. Logout");

            System.out.print("\nChoose an option: ");
            String option = inp.nextLine();

            manageProduct mp = new manageProduct();
            cashierDashboard cd = new cashierDashboard();
            switch(option){

                case "1":
                    mp.viewProduct();
                    break;

                case "2":
                    cd.approveOrder();
                    break;

                case "3":
                    cd.viewAllOrders();
                    break;

                case "4":
                    main(null);return;
            }
            System.out.print("\nDo you want to continue? (yes/no): ");
            res = Main.inp.nextLine();
        }while(res.equals("yes") || res.equals("1"));
        main(null);
        return;
    }
    
    public static void customerDashboard(){
        
        String res;
        do{
            System.out.println("\n==============================");
            System.out.println("CUSTOMER DASHBOARD");
            System.out.println("==============================");

            System.out.println("1. View Products");
            System.out.println("2. Place Order");
            System.out.println("3. View My Orders");
            System.out.println("4. Edit Profile");
            System.out.println("5. Logout");

            System.out.print("\nChoose an option: ");
            String option = inp.nextLine();
            
            customerDashboard cud = new customerDashboard();
            manageProduct mp = new manageProduct();
            
            switch(option){

                case "1":
                    mp.viewProduct();
                    break;
                    
                case "2":
                    cud.placeOrder();
                    break;
                    
                case "3":
                    cud.viewMyOrders();
                    break;
                    
                case "4":
                    cud.editProfile();
                    break;
                    
                case "5":
                    main(null);return;
                    
                default: System.out.println("Invalid option. Try again.");
                
            }
            System.out.print("\nDo you want to continue? (yes/no): ");
            res = Main.inp.nextLine();
        }while(res.equals("yes") || res.equals("1"));
        main(null);
        return;
    }
    
}
