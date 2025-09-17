<%@ page import="Model.Bill" %>
<%@ page import="java.util.List" %>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Print Bill</title>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz" crossorigin="anonymous"></script>
</head>
<style>
         *{
        margin: 0;
        border: none;
        padding: 0;
    }

     .A{
          background-color:green;
          height:300px;
          width:1280px;
     }

    
       .main{
        width:400px;
        height:200px;
        margin:0px auto 0px auto;
        padding-top:50px;
        
     }
     
      .register{
      
        padding:30px;
        background-color:white;
        padding-left:50px;
        width: 100%;
        font-size: 15px;
        border: 1px soid rgb(255, 255, 255,0.3);
        box-shadow: 2px 2px 15px rgba(0,0,0,0.9);
        color:black;         
    }
    
    .rs img{
        mix-blend-mode:multiply;
        height:130px;
        widht:130px;
        padding-left:580px;
    }
  
    .rs p{
          color:black;
          text-align:center;
          font-weight: bold;
          font-size: 60px;
    }
    
  
     .navbar ul{
        display: flex;
        text-align: justify;
        list-style: none;
        padding-left:1180px;
    }
    

    .navbar ul li a{
        text-decoration: none;/* anchor tag dene ke baad jo line ati he usko hatane ke liye */
        color: black;
        font-size: 1.2rem;
        font-weight: bold;
        font-family: "PT Serif", serif;
    }
    
</style>
<body>
<section class="A">
 <div class="navbar">
           <nav>
            <ul>
                <li class="R">
                   <a href="Home.html" >Home</a> 
                </li>
            </ul>
        </nav>
     </div>
     
<div class="rs">
      <img src="https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQOxC_eZV74MGFZEc6TktiYLSHG12GRzwCpMw&s">
      <p>RECHARGE SUCCESSFUL</p>
</div>
     
<div class="main">
<div class="register">
     <%! List<Bill> billList=null; %>
     
     <%
         billList=(List<Bill>)session.getAttribute("BillList");
         Bill bill=billList.get(0);
     %>

               <label>Sender's Phone Number:</label>
               <%= bill.getUserPNo() %><br>
           
               <label>Receiver's Phone Number:</label>
               <%= bill.getRecPNo() %><br>
           
               <lable>Mobile Operator:</lable>
               <%= bill.getMobOp() %><br>
         
               <label>Recharge Amount:</label>
               <%= bill.getReAmt() %><br>
          
               <label>Date:</label>
               <%= bill.getDate() %><br>
         
</div>
</div>
</section>
</body>
</html>