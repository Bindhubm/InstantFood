<%@ page import="com.tap.model.User" %>

<%
User user =
(User)request.getAttribute("user");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Profile - InstantFood</title>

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

.container{
    width:90%;
    max-width:600px;
    margin:50px auto;
    background:white;
    padding:40px;
    border-radius:25px;
    box-shadow:0 4px 20px rgba(0,0,0,.08);
}

.avatar{
    width:110px;
    height:110px;
    border-radius:50%;
    background:var(--lime-glow);
    color:var(--deep-forest);
    font-size:45px;
    font-weight:bold;
    display:flex;
    justify-content:center;
    align-items:center;
    margin:auto;
    margin-bottom:20px;
}

h1{
    text-align:center;
    color:var(--deep-forest);
    margin-bottom:10px;
}

.subtitle{
    text-align:center;
    color:#777;
    margin-bottom:30px;
}

label{
    display:block;
    margin-bottom:8px;
    color:var(--deep-forest);
    font-weight:600;
}

input{
    width:100%;
    padding:15px;
    margin-bottom:20px;
    border:2px solid #e5e5e5;
    border-radius:12px;
    font-size:15px;
}

input:focus{
    outline:none;
    border-color:var(--deep-forest);
}

button{
    width:100%;
    padding:16px;
    border:none;
    border-radius:999px;
    background:var(--lime-glow);
    font-size:17px;
    font-weight:700;
    cursor:pointer;
}

button:hover{
    opacity:.9;
}

.cancel-btn{
    display:block;
    text-align:center;
    margin-top:15px;
    text-decoration:none;
    color:#666;
    font-weight:600;
}

</style>

</head>
<body>

<div class="container">

    <div class="avatar">
        <%= user.getUserName().substring(0,1).toUpperCase() %>
    </div>

    <h1>Edit Profile</h1>

    <p class="subtitle">
        Update your account information
    </p>

    <form action="updateprofile" method="post">

        <label>Username</label>

        <input type="text"
               name="username"
               value="<%= user.getUserName() %>"
               required>

        <label>Email</label>

        <input type="email"
               name="email"
               value="<%= user.getEmail() %>"
               required>

        <label>Address</label>

        <input type="text"
               name="address"
               value="<%= user.getAdress() %>"
               required>

        <button type="submit">
            Save Changes
        </button>

        <a href="profile"
           class="cancel-btn">
           Cancel
        </a>

    </form>

</div>

</body>
</html>