<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.tap.model.Menu"%>
<%@ page import="com.tap.daoimpli.CartItemDaoImplimentation" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Menu - InstantFood</title>

<link
	href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;700&display=swap"
	rel="stylesheet">

<style>
:root {
	--deep-forest: #00473c;
	--lime-glow: #e6ff55;
	--cream-canvas: #f4f3e7;
	--forest-shadow: #0e150e;
}

* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: 'Inter', sans-serif;
}

body {
	background: var(--cream-canvas);
	color: var(--forest-shadow);
}

/* NAVBAR */
nav {
	background: white;
	padding: 20px 60px;
	display: flex;
	justify-content: space-between;
	align-items: center;
	box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
}

.logo {
	font-size: 30px;
	font-weight: 700;
	color: var(--deep-forest);
}

.nav-links {
	display: flex;
	gap: 25px;
}

.nav-links a {
	text-decoration: none;
	color: var(--deep-forest);
	font-weight: 700;
}

/* HEADER */
.header {
	text-align: center;
	padding: 60px 20px;
}

.header h1 {
	font-size: 55px;
	color: var(--deep-forest);
}

.header p {
	color: #666;
	margin-top: 10px;
}

/* MENU GRID */
.menu-container {
	width: 90%;
	max-width: 1200px;
	margin: auto;
	padding-bottom: 80px;
}

.menu-grid {
	display: grid;
	grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
	gap: 30px;
}

.menu-card {
	background: white;
	border-radius: 20px;
	overflow: hidden;
	box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
	transition: .3s;
}

.menu-card:hover {
	transform: translateY(-5px);
}

.menu-card img {
	width: 100%;
	height: 220px;
	object-fit: cover;
}

.card-content {
	padding: 20px;
}

.item-name {
	font-size: 24px;
	font-weight: 700;
	color: var(--deep-forest);
	margin-bottom: 10px;
}

.card-content p {
	margin-bottom: 8px;
	font-size: 14px;
}

.card-content strong {
	color: var(--deep-forest);
}

.price {
	color: green;
	font-weight: 700;
}

.available {
	color: green;
	font-weight: 700;
}

.add-btn {
	margin-top: 15px;
	width: 100%;
	background: var(--lime-glow);
	border: none;
	padding: 12px;
	border-radius: 999px;
	font-weight: 700;
	cursor: pointer;
}

.success-message{
    width:300px;
    margin:20px auto;
    background:#d4edda;
    color:#155724;
    padding:12px;
    border-radius:10px;
    text-align:center;
    font-weight:bold;
}

.qty-box{
    display:flex;
    justify-content:center;
    align-items:center;
    gap:15px;
    margin-top:15px;
}

.qty-box form{
    margin:0;
}

.qty-btn{
    width:40px;
    height:40px;
    border:none;
    border-radius:50%;
    background:var(--lime-glow);
    font-size:22px;
    font-weight:bold;
    cursor:pointer;
}

.qty-count{
    font-size:20px;
    font-weight:700;
    color:var(--deep-forest);
}
.search-form{
    display:flex;
    justify-content:center;
    gap:10px;
    margin-bottom:40px;
}

.search-form input[type=text]{
    width:350px;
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

footer {
	background: var(--deep-forest);
	color: white;
	text-align: center;
	padding: 40px;
	margin-top: 50px;
}

@media ( max-width :768px) {
	nav {
		flex-direction: column;
		gap: 15px;
	}
	.header h1 {
		font-size: 40px;
	}
}

</style>
</head>

<body>

	<nav>

		<div class="logo">InstantFood</div>

		<div class="nav-links">
			<a href="restaurant">Restaurants</a> <a href="viewcart">Cart</a> <a
				href="login.html">Login</a>
		</div>

	</nav>
	
	<%
if("true".equals(request.getParameter("added"))){
%>

<div class="success-message">
    ✓ Item Added To Cart
</div>

<%
}
%>

	<section class="header">
    <h1>Restaurant Menu</h1>
    <p>Choose your favorite dishes</p>
</section>

<%
List<Menu> allMenu =
(List<Menu>)request.getAttribute("allMenu");
%>

<%
if(allMenu != null && !allMenu.isEmpty()){
%>

<form action="searchmenu"
      method="get"
      class="search-form">

    <input type="hidden"
           name="restaurantId"
           value="<%= allMenu.get(0).getRestaurantId() %>">

    <input type="text"
           name="keyword"
           placeholder="Search Food Items...">

    <button type="submit">
        Search
    </button>

</form>

<%
}
%>

<div class="menu-container">
		<div class="menu-grid">

			<!-- CARD 1 -->

			<%

			CartItemDaoImplimentation cartDao =
			        new CartItemDaoImplimentation();

for(Menu menu : allMenu){
%>

			<div class="menu-card">

				<img src="<%= request.getContextPath()+"/"+menu.getImagePath() %>">

				<div class="card-content">

					<h2 class="item-name">
						<%= menu.getItemName() %>
					</h2>

					<p>
						<strong>Restaurant Id:</strong>
						<%= menu.getRestaurantId() %>
					</p>

					<p>
						<strong>Description:</strong>
						<%= menu.getDescription() %>
					</p>

					<p>
						<strong>Price:</strong> <span class="price"> ₹ <%= menu.getPrice() %>
						</span>
					</p>

					<p>
						<strong>Available:</strong> <span class="available"> <%= menu.getIsAvailable() %>
						</span>
					</p>

					<p>
						<strong>Rating:</strong> ★
						<%= menu.getRatings() %>
					</p>
					
					<%
int qty =
cartDao.getQuantityByMenuId(
        1,
        menu.getMenuId());
%>
<p>
Quantity = <%= qty %>
</p>

					<%
if(qty == 0){
%>

<form action="cart" method="post">

    <input type="hidden" name="menuId"
           value="<%= menu.getMenuId() %>">

    <input type="hidden" name="price"
           value="<%= menu.getPrice() %>">

    <input type="hidden" name="restaurantId"
           value="<%= menu.getRestaurantId() %>">
           
      <input type="hidden"
           name="action"
           value="add">

    <button type="submit" class="add-btn">
        Add
    </button>

</form>

<%
}else{
%>

<div class="qty-box">

    <!-- Minus Button -->

    <form action="cart" method="post">

        <input type="hidden" name="menuId"
               value="<%= menu.getMenuId() %>">

        <input type="hidden" name="price"
               value="<%= menu.getPrice() %>">

        <input type="hidden" name="restaurantId"
               value="<%= menu.getRestaurantId() %>">

        <input type="hidden"
               name="action"
               value="minus">

        <button type="submit" class="qty-btn">
            -
        </button>

    </form>

    <span class="qty-count">
        <%= qty %>
    </span>

    <!-- Plus Button -->

    <form action="cart" method="post">

        <input type="hidden" name="menuId"
               value="<%= menu.getMenuId() %>">

        <input type="hidden" name="price"
               value="<%= menu.getPrice() %>">

        <input type="hidden" name="restaurantId"
               value="<%= menu.getRestaurantId() %>">

        <input type="hidden"
               name="action"
               value="plus">

        <button type="submit" class="qty-btn">
            +
        </button>

    </form>

</div>

 <%
}
%>

                </div> <!-- card-content -->

            </div> <!-- menu-card -->

<%
}
%>

        </div> <!-- menu-grid -->

    </div> <!-- menu-container -->

    <footer>
        <h2>InstantFood</h2>
        <p>Delicious food delivered fast.</p>
    </footer>

</body>
</html>