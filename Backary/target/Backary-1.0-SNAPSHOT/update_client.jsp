<%@page import="model.Client_model"%>
<%@page import="controler.Client_controler"%>
<html>
<head>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
    
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css">
    <title>Booking Form</title>
    </head>
<body style="background-color: cornsilk">
    
   <% Client_controler cc=new Client_controler();
   Client_model cm=cc.selectById(Integer.parseInt(request.getParameter("id"))); 
   %>
   <br><br>
<center> <form action="Client_controler" style="border: 5;border-style: solid;border-color: darkred;width: 580;padding: 50;text-align: left;font-size: 20;width: 850">
    <input type="hidden" name="action" value="update">
    <input type="hidden" name="id" value="<%= cm.getId()%>">
    <center>  <b style="color: crimson;text-align: center;font-size: 50">Update Your Insert Data</b></center>
    <br><br>
   
     <label for="name" style="color: black;font-size: 30;font-family: inherit">Name:-</label><br>
     <input type="text" name="name" value="<%= cm.getName()  %>" style="width: 740;background-color: black;border-color: darkorange;color: white"><br><br>
    
    <label for="name" style="color: black">Phone:-</label><br>
    <input type="number" name="phone" value="<%= cm.getPhone() %>" style="width: 740;background-color: black;border-color: darkorange;color: white"><br><br>
    <label for="name" style="color: black">Email:-</label><br>
    <input type="email" name="email" value="<%= cm.getEmail() %>" style="width: 740;background-color: black;border-color: darkorange;color: white"><br><br>
    <label for="name" style="color: black">Address:-</label><br>
    <input type="text" name="address" value="<%= cm.getAddress() %>" style="width: 740;background-color: black;border-color: darkorange;color: white"><br><br>
   
    <center>
        <input type="submit" value="Update" style="background-color: coral;color: white;width: 500;font-style: initial">
    </center>
    

    
    
    
    
    
    
    </form>  </center>  
    <h1>${param.msg}</h1>
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    </body></html>