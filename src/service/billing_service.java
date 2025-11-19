package service;

import entity.invoice;

import java.sql.SQLException;
import java.util.List;

public class billing_service {
    public customer_service  customer_service= new customer_service();
    public invoice_service  invoice_service= new invoice_service();
    public void createInvoice(int customerID, int vehicleID, List<Integer> serviceIDs) throws SQLException {
        for(int serviceID: serviceIDs){
            invoice_service.addInvoice(new invoice(0,customerID,vehicleID,serviceID));
        }
        System.out.println("invoice generated successfully");
    }

    public void showAllInvoices() throws SQLException {
        List<invoice> invoices= invoice_service.getAllInvoice();
        for(invoice invoice:invoices){
            System.out.println(invoice);
        }
    }

}
