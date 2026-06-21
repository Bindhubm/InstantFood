<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.tap.model.Restaurant" %>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>InstantFood</title>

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
    width:100%;
    padding:25px 60px;
    display:flex;
    justify-content:space-between;
    align-items:center;
    background:white;
}

.logo{
    font-size:30px;
    font-weight:700;
    color:var(--deep-forest);
}

.nav-links{
    display:flex;
    gap:25px;
}

.nav-links a{
    text-decoration:none;
    color:var(--deep-forest);
    font-weight:700;
}

.section{
    width:90%;
    max-width:1200px;
    margin:auto;
    padding:60px 0;
}

.section-title{
    font-size:55px;
    color:var(--deep-forest);
    margin-bottom:30px;
}

.search-form{
    display:flex;
    justify-content:center;
    gap:10px;
    margin-bottom:50px;
}

.search-form input{
    width:400px;
    padding:14px;
    border:2px solid #ddd;
    border-radius:12px;
}

.search-form button{
    background:var(--lime-glow);
    border:none;
    padding:14px 25px;
    border-radius:12px;
    font-weight:700;
    cursor:pointer;
}

.restaurant-grid{
    display:grid;
    grid-template-columns:repeat(auto-fill,minmax(320px,1fr));
    gap:35px;
}

.restaurant-card{
    background:white;
    border-radius:24px;
    overflow:hidden;
    box-shadow:0 4px 20px rgba(0,0,0,.08);
}

.restaurant-card img{
    width:100%;
    height:250px;
    object-fit:cover;
}

.card-content{
    padding:20px;
}

.restaurant-name{
    color:var(--deep-forest);
    margin-bottom:15px;
}

.card-content p{
    margin-bottom:10px;
}

.rating{
    color:green;
    font-weight:bold;
}

.view-btn{
    margin-top:15px;
    background:var(--lime-glow);
    border:none;
    padding:12px 22px;
    border-radius:999px;
    font-weight:700;
    cursor:pointer;
}

.filter-box{
    display:flex;
    justify-content:center;
    gap:10px;
    margin-bottom:40px;
    flex-wrap:wrap;
}

.filter-box button{
    background:#e6ff55;
    border:none;
    padding:12px 20px;
    border-radius:30px;
    cursor:pointer;
    font-weight:700;
}

footer{
    background:var(--deep-forest);
    color:white;
    text-align:center;
    padding:50px;
    margin-top:60px;
}

</style>

</head>

<body>

<nav>

<div class="logo">
    InstantFood
</div>

<div class="nav-links">
    <a href="#">Home</a>
    <a href="login.html">Login</a>
    <a href="register.html">Register</a>
    <a href="profile">Profile</a>
</div>

</nav>

<section class="section">

<h2 class="section-title">
    Popular Restaurants
</h2>

<form action="searchrestaurant" method="get" class="search-form">

    <input type="text"
           name="keyword"
           placeholder="Search Restaurant...">

    <button type="submit">
        Search
    </button>

</form>

<div class="filter-box">

<a href="restaurants">
    <button>All</button>
</a>

<a href="filterrestaurant?cuisine=Indian">
    <button>Indian</button>
</a>

<a href="filterrestaurant?cuisine=Chinese">
    <button>Chinese</button>
</a>

<a href="filterrestaurant?cuisine=Italian">
    <button>Italian</button>
</a>

<a href="filterrestaurant?cuisine=Fast Food">
    <button>Fast Food</button>
</a>

</div>

<div class="restaurant-grid">

<%

List<Restaurant> allRestaurants =
(List<Restaurant>)request.getAttribute("allRestaurants");

if(allRestaurants != null){

for(Restaurant restaurant : allRestaurants){
%>

<div class="restaurant-card">

    <img src="<%= request.getContextPath()+"/"+restaurant.getImagePath() %>">

    <div class="card-content">

        <h2 class="restaurant-name">
            <%= restaurant.getRestaurantName() %>
        </h2>

        <p>
            <strong>Cuisine Type:</strong>
            <%= restaurant.getCuisineType() %>
        </p>

        <p>
            <strong>Delivery Time:</strong>
            <%= restaurant.getDeliveryTime() %> mins
        </p>

        <p>
            <strong>Address:</strong>
            <%= restaurant.getAddress() %>
        </p>

        <p>
            <strong>Rating:</strong>
            <span class="rating">
                ★ <%= restaurant.getRatings() %>
            </span>
        </p>

        <p>
            <strong>Status:</strong>
            <%= restaurant.getIsActive() %>
        </p>

        <a href="menu?restaurantId=<%= restaurant.getRestaurantId() %>">

            <button class="view-btn">
                View Restaurant
            </button>

        </a>

    </div>

</div>

<%
}
}
%>

</div>

</section>

<footer>

<h2>InstantFood</h2>

<p>Fresh food delivered to your doorstep.</p>

</footer>

</body>
</html>