<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.tap.model.CartItem" %>
<%@ page import="com.tap.model.Menu" %>
<%@ page import="com.tap.daoimpli.MenuDaoImplementation" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Cart - InstantFood</title>

<link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;700&display=swap" rel="stylesheet">

<style>

:root{
    --deep-forest:#00473c;
    --lime-glow:#e6ff55;
    --cream-canvas:#f4f3e7;
    --forest-shadow:#0e150e;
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
}

.logo{
    font-size:30px;
    font-weight:700;
    color:var(--deep-forest);
}

.header{
    text-align:center;
    padding:50px 20px;
}

.header h1{
    font-size:55px;
    color:var(--deep-forest);
}

.cart-container{
    width:90%;
    max-width:1000px;
    margin:auto;
    padding-bottom:80px;
}

.cart-card{
    background:white;
    margin-bottom:25px;
    padding:25px;
    border-radius:20px;
    box-shadow:0 4px 20px rgba(0,0,0,.08);

    display:flex;
    justify-content:space-between;
    align-items:center;
    gap:30px;
}
.cart-card img{
    width:250px;
    height:180px;
    object-fit:cover;
    border-radius:15px;
   
}

.cart-details{
    flex:1;
}

.cart-summary{
    text-align:right;
}

.cart-summary h3{
    color:green;
    font-size:28px;
    margin-top:10px;
}

.cart-card h2{
    color:var(--deep-forest);
    margin-bottom:10px;
}

.cart-card p{
    margin:8px 0;
}

.price{
    color:green;
    font-weight:bold;
}

.checkout-btn{
    width:100%;
    padding:15px;
    border:none;
    border-radius:999px;
    background:var(--lime-glow);
    font-size:18px;
    font-weight:700;
    cursor:pointer;
    margin-top:20px;
}

.empty-cart{
    text-align:center;
    font-size:20px;
    color:#666;
    padding:40px;
}
.qty-pill{
    display:inline-block;
    background:#f1f1f1;
    padding:8px 16px;
    border-radius:30px;
    font-weight:700;
    margin-top:10px;
}
footer{
    background:var(--deep-forest);
    color:white;
    text-align:center;
    padding:40px;
    margin-top:50px;
}

</style>
</head>
<body>

<nav>
    <div class="logo">InstantFood</div>
</nav>

<section class="header">
    <h1>My Cart</h1>
</section>

<div class="cart-container">

<%
List<CartItem> allCartItems =
(List<CartItem>)request.getAttribute("allCartItems");

double grandTotal = 0;

MenuDaoImplementation menuDao =
        new MenuDaoImplementation();

if(allCartItems != null && !allCartItems.isEmpty()){

    for(CartItem item : allCartItems){

        Menu menuObj =
                menuDao.getMenu(item.getMenuId());

        grandTotal += item.getTotalPrice();
%>

<div class="cart-card">

    <img src="<%= request.getContextPath()+"/"+menuObj.getImagePath() %>">

<div class="cart-details">

    <h2><%= menuObj.getItemName() %></h2>

    <div class="qty-pill">
    Qty : <%= item.getQuantity() %>
</div>

    <p>
        Quantity :
        <%= item.getQuantity() %>
    </p>

</div>

<div class="cart-summary">

    <p>
        ₹ <%= menuObj.getPrice() %>
        x
        <%= item.getQuantity() %>
    </p>

    <h3>
        ₹ <%= item.getTotalPrice() %>
    </h3>

</div>

</div>

<%
    }
%>

<div class="cart-card">

    <div>
        <h2>Grand Total</h2>
        <h1 class="price">
            ₹ <%= grandTotal %>
        </h1>
    </div>

<form action="<%=request.getContextPath()%>/checkout" method="post">
    <button class="checkout-btn">
        Proceed To Checkout
    </button>

</form>

</div>

<%
}else{
%>

<div class="empty-cart">
    Your Cart is Empty
</div>

<%
}
%>

</div>

<footer>
    <h2>InstantFood</h2>
    <p>Fresh food delivered fast.</p>
</footer>

</body>
</html>