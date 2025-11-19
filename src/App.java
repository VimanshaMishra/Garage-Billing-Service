import entity.customer;
import service.billing_service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws SQLException {
        Scanner sc=new Scanner(System.in);
        billing_service service =new billing_service();
        while(true){
            System.out.println("1.add customer \n 2. generate invoice \n 3. get invoice \n 4.exit");
            int choice=sc.nextInt();
            switch (choice){
                case 1:
                    System.out.println("Enter customer name");
                   String name=sc.next();
                    System.out.println("Enter customer phone");
                    String phone=sc.next();
                    service.customer_service.addCustomer(new customer( 0,name,phone));
                    break;
                case 2:
                        System.out.println("Enter customer id");
                        int cid=sc.nextInt();
                        System.out.println("Enter vehicle id");
                        int vid=sc.nextInt();
                      1  System.out.println("Enter invoice id");
                        int n=sc.nextInt();
                        int sid=sc.nextInt();
                        List<Integer> sids=new ArrayList<>();
                        for(int i=0;i<n;i++){
                            System.out.println("Enter the service id:");
                            sids.add(sc.nextInt());
                        }
                        service.createInvoice(cid,vid,sids);
                        break;
                case 3:
                        service.showAllInvoices();
                        break;
                case 4:
                        System.exit(0);
                         break;
                default:
                         System.out.println("Invalid choice");
                         break;






            }
        }

    }
}
