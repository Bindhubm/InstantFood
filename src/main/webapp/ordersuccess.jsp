<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>

<html>
<head>
<meta charset="UTF-8">
<title>Order Confirmed - InstantFood</title>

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
    min-height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
}

.success-card{
    width:600px;
    background:white;
    padding:50px;
    border-radius:25px;
    text-align:center;
    box-shadow:0 10px 30px rgba(0,0,0,.08);
}

.success-icon{
    font-size:80px;
    margin-bottom:20px;
}

.success-title{
    font-size:42px;
    color:green;
    font-weight:700;
    margin-bottom:15px;
}

.success-text{
    color:#666;
    font-size:18px;
    margin-bottom:30px;
}

.order-id{
    background:#f4f3e7;
    padding:15px;
    border-radius:12px;
    font-weight:700;
    color:var(--deep-forest);
    margin-bottom:20px;
}

.delivery-time{
    font-size:20px;
    color:var(--deep-forest);
    font-weight:600;
    margin-bottom:35px;
}

.btn-group{
    display:flex;
    gap:15px;
    justify-content:center;
}

.btn{
    padding:15px 30px;
    border:none;
    border-radius:999px;
    font-size:16px;
    font-weight:700;
    cursor:pointer;
    text-decoration:none;
}

.primary-btn{
    background:var(--lime-glow);
    color:black;
}

.secondary-btn{
    background:#00473c;
    color:white;
}

.btn:hover{
    opacity:.9;
}

</style>

</head>

<body>

<div class="success-card">

<div class="success-icon">
🎉
</div>

<h1 class="success-title">
Order Confirmed!
</h1>

<p class="success-text">
Your delicious food is being prepared.
</p>

<div class="order-id">
Order ID : #1001
</div>

<div class="delivery-time">
Estimated Delivery : 25 - 30 Minutes
</div>

<div class="btn-group">

<a href="restaurants"
class="btn primary-btn">

Continue Ordering

</a>

<a href="viewcart"
class="btn secondary-btn">

View Cart

</a>

</div>

</div>

</body>
</html>
