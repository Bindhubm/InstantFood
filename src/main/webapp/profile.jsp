<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.tap.model.User"%>
<%@ page import="com.tap.model.OrderTable"%>

<%
User user =
(User)request.getAttribute("user");

List<OrderTable> orders =
(List<OrderTable>)request.getAttribute("orders");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Profile</title>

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

.logout-btn{
    text-decoration:none;
    background:#ff4d4d;
    color:white;
    padding:10px 20px;
    border-radius:30px;
    font-weight:600;
}

.container{
    width:90%;
    max-width:1100px;
    margin:40px auto;
}

.profile-title{
    text-align:center;
    color:var(--deep-forest);
    font-size:50px;
    margin-bottom:40px;
}

.profile-grid{
    display:grid;
    grid-template-columns:350px 1fr;
    gap:30px;
}

.card{
    background:white;
    border-radius:20px;
    padding:30px;
    box-shadow:0 4px 20px rgba(0,0,0,.08);
}

.profile-card{
    text-align:center;
}

.avatar{
    width:120px;
    height:120px;
    border-radius:50%;
    background:var(--lime-glow);
    display:flex;
    align-items:center;
    justify-content:center;
    font-size:50px;
    font-weight:bold;
    color:var(--deep-forest);
    margin:auto;
    margin-bottom:20px;
}

.profile-card h2{
    color:var(--deep-forest);
    margin-bottom:20px;
}

.info{
    text-align:left;
}

.info p{
    margin-bottom:15px;
}

.info strong{
    color:var(--deep-forest);
}

.orders-card h2{
    color:var(--deep-forest);
    margin-bottom:20px;
}

.order-item{
    border:1px solid #eee;
    border-radius:15px;
    padding:20px;
    margin-bottom:15px;
}

.order-item h3{
    color:var(--deep-forest);
    margin-bottom:10px;
}

.amount{
    color:green;
    font-weight:bold;
    font-size:20px;
}

.status{
    display:inline-block;
    background:#e6ff55;
    padding:8px 15px;
    border-radius:20px;
    margin-top:10px;
    font-weight:600;
}

.no-orders{
    text-align:center;
    color:#777;
    padding:30px;
}

@media(max-width:768px){

.profile-grid{
    grid-template-columns:1fr;
}

.profile-title{
    font-size:40px;
}

.edit-btn{
    display:inline-block;
    margin-top:20px;
    padding:12px 25px;
    background:var(--lime-glow);
    color:var(--deep-forest);
    text-decoration:none;
    border-radius:30px;
    font-weight:700;
}

.edit-btn:hover{
    opacity:.9;
}

}

</style>

</head>

<body>

<nav>

    <div class="logo">
        InstantFood
    </div>

    <a href="logout" class="logout-btn">
        Logout
    </a>

</nav>

<div class="container">

    <h1 class="profile-title">
        My Profile
    </h1>

    <div class="profile-grid">

        <!-- USER DETAILS -->

        <div class="card profile-card">

    <div class="avatar">
        <%= user.getUserName().substring(0,1).toUpperCase() %>
    </div>

    <h2>
        <%= user.getUserName() %>
    </h2>

    <div class="info">

        <p>
            <strong>User ID :</strong>
            <%= user.getUserId() %>
        </p>

        <p>
            <strong>Username :</strong>
            <%= user.getUserName() %>
        </p>

        <p>
            <strong>Email :</strong>
            <%= user.getEmail() %>
        </p>

        <p>
            <strong>Address :</strong>
            <%= user.getAdress() %>
        </p>

        <p>
            <strong>Role :</strong>
            <%= user.getRole() %>
        </p>

        <p>
            <strong>Created :</strong>
            <%= user.getCreatedDate() %>
        </p>

        <p>
            <strong>Last Login :</strong>
            <%= user.getLastLoginDate() %>
        </p>

    </div>
    <a href="editprofile" class="edit-btn">
    Edit Profile
</a>

</div>

        <!-- ORDER HISTORY -->

        <div class="card orders-card">

            <h2>
                Order History
            </h2>

            <%

            if(orders != null && !orders.isEmpty()){

                for(OrderTable order : orders){
            %>

            <div class="order-item">

                <h3>
                    Order #<%= order.getOrderId() %>
                </h3>

                <p>
                    Amount :
                    <span class="amount">
                        ₹ <%= order.getTotalAmount() %>
                    </span>
                </p>

                <p>
                    Payment :
                    <%= order.getPaymentMode() %>
                </p>

                <span class="status">
                    <%= order.getStatus() %>
                </span>

            </div>

            <%
                }
            }
            else{
            %>

            <div class="no-orders">
                No Orders Found
            </div>

            <%
            }
            %>

        </div>

    </div>

</div>

</body>
</html>