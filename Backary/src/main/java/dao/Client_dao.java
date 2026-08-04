/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import com.mysql.cj.protocol.Resultset;
import com.sun.org.apache.bcel.internal.generic.RETURN;
import database.Database;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Client_model;

/**
 *
 * @author haari
 */
public class Client_dao {

    public String insretClient(Client_model cm) {
String massege=null;
        Connection con=Database.connectDb();
        CallableStatement cs=null;
        try{
           String sql= "insert into client_table(name,email,phone,address)values(?,?,?,?)";
           cs=con.prepareCall(sql);
           cs.setString(1, cm.getName());
           cs.setString(2, cm.getEmail());
           cs.setString(3, cm.getPhone());
           cs.setString(4, cm.getAddress());
           int rows=cs.executeUpdate();
           if (rows>=1){
               massege="record insert successfull";
           }

        }//try complete
catch(SQLException e){
    massege="unable to insert"+e.getMessage();
}
        return massege;

    }
    
    
   ////select all
    
    public ArrayList<Client_model>selectAll(){
    Connection con=Database.connectDb();
    CallableStatement cs=null;
        ResultSet rs=null;
        //arraylist object 
        ArrayList<Client_model> clients=new ArrayList();
        
        try{
            String sql="select * from client_table";
            cs=con.prepareCall(sql);
            rs= cs.executeQuery();
            while(rs.next()){
             clients.add(new Client_model(
             rs.getInt("id"),
                     rs.getString("name"),
                     rs.getString("email"),
                     rs.getString("phone"),
                     rs.getString("address"),
                     rs.getString("created_at"),
                     rs.getString("updated_at")
             
             )
             
             );
                     
                
            }
        }
        //try complete
        
        catch (Exception e){
            System.out.println("Record not found"+e.getMessage());
        }
        return clients;
    }
            
   public Client_model selectById(int id){
   Connection con=Database.connectDb();
    CallableStatement cs=null;
        ResultSet rs=null;
        Client_model client=null;
        try{
            String sql="select * from client_table where id="+id;
            cs=con.prepareCall(sql);
            rs= cs.executeQuery();
             while(rs.next()){
             client = new Client_model (
             rs.getInt("id"),
                     rs.getString("name"),
                     rs.getString("email"),
                     rs.getString("phone"),
                     rs.getString("address"),
                     rs.getString("created_at"),
                     rs.getString("updated_at")
             
             
             
             );
                     
                
            }
        }
     //try complete
     catch (Exception e){
         System.out.println("error in SelectById :"+e.getMessage());
     }
        return client;
   }

    public String deleteClient(int id) {
    Connection con=Database.connectDb();
   CallableStatement cs=null;
   String massage=null;
   
   try{
      String sql ="delete from client_table where id="+id;
      cs=con.prepareCall(sql);
      int rows = cs.executeUpdate();
      if(rows >= 1){
          massage = "Client delete Successfull";
          
      }
   }
   catch (Exception e){
       massage = "unable to delete because of"+e.getMessage();
   }
   return massage;
    }

    public String updateClient(Client_model cm) {
Connection con=Database.connectDb();
CallableStatement cs=null;
String massage=null;
 
    try{
        String sql="update Client_table set name=? , phone=?, email=?, address=? where id=?";
        cs=con.prepareCall(sql);
        cs.setString(1, cm.getName());
        cs.setString(2, cm.getPhone());
        cs.setString(3, cm.getEmail());
        cs.setString(4, cm.getAddress());
        cs.setInt(5, cm.getId());
        
        int rows=cs.executeUpdate();
        
        if(rows>=1){
            massage="Client update successfull";
            
        }
        
    }
    catch (Exception e){
        massage="unable to update because of:"+e.getMessage();
        
    }
    return massage;
    }
    
}
