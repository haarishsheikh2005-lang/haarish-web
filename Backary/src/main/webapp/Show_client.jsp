<%@page import="java.util.ArrayList"%>
<%@page import="model.Client_model"%>
<%@page import="controler.Client_controler"%>
<html>
<head>
    <title>table data</title>
    </head>


<body>
    <h1 style="text-align: center">Show Client</h1>
 <table style="background-color: chocolate;border: 50;border-style:solid ;border-color: black" >
    <tr style="font-size: 180%">
     <th>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;id&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</th>
    <th>Name&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</th>    
        <th>Phone&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</th>
        <th>Email&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</th>
        <th>Address&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</th>
        <th>Created_at&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</th>
        <th>Updated_at&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</th>
        <th>Action&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</th>
        
     </tr>
     <% 
Client_controler cc=new Client_controler();
ArrayList<Client_model> clients=cc.selectAll();

for(Client_model client:clients){
               %>
               <tr>
                   <td style="background-color: cornsilk"><%=client.getId() %></td>   
                   <td style="background-color: cornsilk"><%=client.getName() %></td>
                   <td style="background-color: cornsilk"><%=client.getPhone() %></td>
                   <td style="background-color: cornsilk"><%=client.getEmail() %></td>
                   <td style="background-color: cornsilk"><%=client.getAddress() %></td>
                   <td style="background-color: cornsilk"><%=client.getCreated_at() %></td>
                   <td style="background-color: cornsilk"><%=client.getUpdated_at() %></td>
                   
                   <td><button style="background-color: aqua;padding: 5;border-radius: 50px"><a href="veritical_table.jsp?id=<%=client.getId()%>" class="btn btn-danger" style="color: black">view</a></button>
                       <button style="background-color: bisque;padding: 5;border-radius: 50px"><a href="Client_controler?id=<%= client.getId() %>&action=delete" class="btn btn-danger" style="color: black" onclick="return confirm('sure,you want to delete data?');">delete</a></button>
                       <button style="background-color: burlywood;padding: 5;border-radius: 50px"><a href="update_client.jsp?id=<%= client.getId()%>" class="btn btn-danger" style="color: black">update</a></button></td>
             </tr>
               
               <%
         }
     %>
    
    </table>   
    
    
    
    
    
    
    
    
    </body></html>