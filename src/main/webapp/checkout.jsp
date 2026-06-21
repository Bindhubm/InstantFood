<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List"%>
<%@ page import="com.tap.model.CartItem"%>
<%@ page import="com.tap.model.Menu"%>
<%@ page import="com.tap.daoimpli.MenuDaoImplementation"%>



<!DOCTYPE html>



<html>

<head>

<meta charset="UTF-8">

<title>Checkout - InstantFood</title>



<link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;700&display=swap" rel="stylesheet">



<style>



:root{

    --deep-forest:#00473c;

    --lime-glow:#e6ff55;

    --cream-canvas:#f4f3e7;

}



*{

    margin:0;

    padding:0;

    box-sizing:border-box;

    font-family:'Inter',sans-serif;

}



body{

    background:var(--cream-canvas);

}



nav{

    background:white;

    padding:20px 60px;

    display:flex;

    justify-content:space-between;

    align-items:center;

    box-shadow:0 2px 10px rgba(0,0,0,.08);

}



.logo{

    font-size:30px;

    font-weight:700;

    color:var(--deep-forest);

}



.checkout-container{

    width:90%;

    max-width:1000px;

    margin:50px auto;

}



.checkout-title{

    text-align:center;

    color:var(--deep-forest);

    font-size:50px;

    margin-bottom:40px;

}



.checkout-grid{

    display:grid;

    grid-template-columns:1fr 400px;

    gap:30px;

}



.card{

    background:white;

    padding:30px;

    border-radius:20px;

    box-shadow:0 4px 20px rgba(0,0,0,.08);

}



.card h2{

    color:var(--deep-forest);

    margin-bottom:20px;

}



input,

textarea,

select{

    width:100%;

    padding:14px;

    margin-bottom:18px;

    border:2px solid #e5e5e5;

    border-radius:12px;

    font-size:15px;

}



textarea{

    resize:none;

    height:120px;

}



.order-row{

    display:flex;

    justify-content:space-between;

    margin-bottom:15px;

}



.total{

    border-top:2px solid #eee;

    padding-top:15px;

    margin-top:15px;

    font-size:22px;

    font-weight:700;

    color:green;

}



.place-btn{

    width:100%;

    padding:16px;

    border:none;

    border-radius:999px;

    background:var(--lime-glow);

    font-size:18px;

    font-weight:700;

    cursor:pointer;

    margin-top:20px;

}



.place-btn:hover{

    opacity:.9;

}



@media(max-width:900px){



.checkout-grid{

    grid-template-columns:1fr;

}



}



</style>



</head>

<body>



<nav>



<div class="logo">

InstantFood

</div>



</nav>



<div class="checkout-container">



<h1 class="checkout-title">

Checkout

</h1>



<form action="placeorder" method="post">



<div class="checkout-grid">



<div class="card">



<h2>Delivery Details</h2>



<input type="text"

name="name"

placeholder="Full Name"

required>



<input type="text"

name="phone"

placeholder="Phone Number"

required>



<textarea

name="address"

placeholder="Delivery Address"

required></textarea>



<select name="paymentMode">



<option>Cash On Delivery</option>

<option>UPI</option>

<option>Credit Card</option>



</select>



</div>



<div class="card">



<h2>Order Summary</h2>



<%
List<CartItem> allCartItems =
(List<CartItem>)request.getAttribute("allCartItems");

MenuDaoImplementation menuDao =
new MenuDaoImplementation();

double grandTotal = 0;
%>

<div class="summary-box">

<%
for(CartItem item : allCartItems){

    Menu menu =
    menuDao.getMenu(item.getMenuId());

    grandTotal += item.getTotalPrice();
%>

<div class="summary-item">

    <span>
        <%= menu.getItemName() %>
        x
        <%= item.getQuantity() %>
    </span>

    <span>
        ₹ <%= item.getTotalPrice() %>
    </span>

</div>

<%
}
%>

<hr>

<h2>
Grand Total :
₹ <%= grandTotal %>
</h2>

</div>

<input type="hidden"
       name="grandTotal"
       value="<%= grandTotal %>">
       



<button type="submit"

class="place-btn">



Place Order



</button>



</div>



</div>



</form>



</div>



</body>

</html>
