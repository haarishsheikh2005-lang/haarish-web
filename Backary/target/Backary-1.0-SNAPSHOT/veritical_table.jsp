<%-- 
    Document   : veritical_table
    Created on : Mar 12, 2026, 1:00:53 PM
    Author     : haari
--%>

<%@page import="model.Client_model"%>
<%@page import="controler.Client_controler"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
   <body>
   <center>
        <h1>Client Data</h1>
        
        <% 
        Client_controler cc=new Client_controler();
        int id = Integer.parseInt(request.getParameter("id"));
        Client_model cm=cc.selectById(id);
        %>
        
        <table style="background-color: cornsilk;font-size: 200%">
            <tr>
                <th>Id</th>
                <td><%= cm.getId() %></td>
            </tr>
            <tr>
                <th>Name</th>
                <td><%= cm.getName()%></td>
            </tr>
            <tr>
                <th>Phone</th>
                <td><%= cm.getPhone() %></td>
            </tr>
            <tr>
                <th>Email</th>
                <td><%= cm.getEmail() %></td>
            </tr>
            <tr>
                <th>Address</th>
                <td><%= cm.getAddress() %></td>
            </tr>
            <tr>
                <th>Created_At</th>
                <td><%= cm.getCreated_at() %></td>
            </tr>
            <tr>
                <th>Updated_At</th>
                <td><%= cm.getUpdated_at() %></td>
            </tr>
            
        </table></center>
    </body>
</html>
