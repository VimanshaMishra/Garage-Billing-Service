package service;

import config.DBconfig;
import entity.customer;
import entity.invoice;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class invoice_service {
    public void addInvoice( invoice invoice) throws SQLException {
     Connection conn= DBconfig.getConnection();
      PreparedStatement ps=conn.prepareStatement( "INSERT INTO invoices(customer_id,vehicle_id,service_id)  VALUES (?,?,?)");
      ps.setInt(1, invoice.getCustomer_id());
     ps.setInt(2,invoice.getVehicle_id());
     ps.setInt(3,invoice.getService_id());
     ps.executeUpdate();
     ps.close();
     conn.close();
    }

    public List<invoice> getAllInvoice() throws SQLException {
        List <invoice>list=new ArrayList<invoice>();
        Connection conn= DBconfig.getConnection();
        Statement st=conn.createStatement();
        ResultSet rs=st.executeQuery("SELECT * FROM invoices");
        while(rs.next()){
            list.add(new invoice(rs.getInt("ID"),
                    rs.getInt("customer_id"),
                    rs.getInt("vehicle_id"), rs.getInt("service_id")));
        }
        return list;



    }
}
