package service;

import config.DBconfig;
import entity.customer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class customer_service  {
    public void  addCustomer(customer customer) throws SQLException {
        Connection conn= DBconfig.getConnection();
        PreparedStatement ps=conn.prepareStatement( "INSERT INTO customers(name,phone)  VALUES (?,?)");
      ps.setString(1,customer.getName());
      ps.setString(2,customer.getPhone());
      ps.executeUpdate();
      ps.close();
      conn.close();

    }

    public List<customer> getAllCustomer() throws SQLException {
      List <customer>list=new ArrayList<customer>();
      Connection conn= DBconfig.getConnection();
      Statement st=conn.createStatement();
       ResultSet rs=st.executeQuery("SELECT * FROM customers");
       while(rs.next()){
           list.add(new customer(rs.getInt("ID"), rs.getString("name"), rs.getString("phone")));
       }
       return list;



    }

}
