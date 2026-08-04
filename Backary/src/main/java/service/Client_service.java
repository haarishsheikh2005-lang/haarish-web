/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.Client_dao;
import java.sql.SQLException;
import java.util.ArrayList;
import model.Client_model;

/**
 *
 * @author haari
 */
public class Client_service {

    public String insertClient(Client_model cm) {
    Client_dao cd=new Client_dao(); 
    String massege=cd.insretClient(cm);
    return massege;
    }
    
    public ArrayList<Client_model>selectAll(){
    Client_dao cd=new Client_dao();
    return cd.selectAll();
}
    public Client_model selectById(int id){
        Client_dao cd=new Client_dao();
        return cd.selectById(id);
    }

    public String deleteClient(int id) {
     Client_dao cd=new Client_dao();
     return cd.deleteClient(id);
    }

    public String updateClient(Client_model cm) {
    Client_dao cd=new Client_dao();
    return cd.updateClient(cm);
    }
    
}