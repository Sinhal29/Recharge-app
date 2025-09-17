<%@ page import="Model.Recharge"%>
<%@ page import="java.util.List" %>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Confirm Details</title>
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
        background-image:url(https://cdn.pixabay.com/photo/2019/08/11/13/44/payment-4399011_1280.jpg);
        background-repeat: no-repeat;
        background-size: 240vh 551px;
         height: 551px;
        
     }
     
     .logo{
         padding-top: 8px;
         font-weight: bold;
         color:black;
    }

    .logo img{
        mix-blend-mode:multiply;
    }
    
       .main{
        width:400px;
        height:450px;
        margin:0px auto 0px auto;
        padding-top:30px;
     }
     
     h1{
        text-align:center;
        padding-top:10px;
        font-family: "PT Serif", serif;
     }
     
     .register{
      
        background-color: rgba(0,0,0,0.7);
        width: 100%;
        font-size: 13px;
        border-radius: 10px;
        border: 1px soid rgb(255, 255, 255,0.3);
        box-shadow: 2px 2px 15px rgba(0,0,0,0.9);
        color:white;        
    }
    
    .register form{
               margin: 20px;
              padding-bottom:20px;
    }
    
     .register .ir{
         margin-top:10px;
    }
    
    .ib{
                margin-top:10px;
       
    }
    
    .input{
         display:flex;
        justify-content: space-around;
    }
</style>
<body>
<section class="A">    
     <div class="logo">
        <img src="https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRN7M2DLJoCenyLBVx7dKXH7KIsiqhvVUGBZA&s" 
         alt="" width="40" height="35">FUNDSFUL | ONLINE BANKING
    </div>
    
     <%! List<Recharge> rechargeList=null; %>
     <%
         rechargeList=(List<Recharge>)session.getAttribute("RechargeList");
         Recharge recharge=rechargeList.get(0);
     %>
     
<div class="main">
<div class="register">
           <h1>Recharge Details</h1>  
    <form action="BillController">
         
                    <lable>Mobile Number :</lable>
                    <%= recharge.getRecPNo() %><br>
               
                     <label>Mobile Operator :</label>
                     <%= recharge.getMobOp1() %><br>
                
                     <lable>Recharge Amount :</label>
                     <%= recharge.getRechargeAmt() %><br>
              <div class="input">
                     <div class="ir">
                          <input type="submit" value="Pay" class="btn btn-dark">
                     </div> 
                     <div class="ib">
                          <a href="RechargeView.jsp"><button type="button" class="btn btn-dark">Back</button></a> 
                     </div> 
              </div>
     </form>
</div>
</div>     
</section> 
</body>
</html>