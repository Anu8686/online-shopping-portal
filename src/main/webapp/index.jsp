<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
  <meta name="author" content="Untree.co">
  <link rel="shortcut icon" href="favicon.png">

  <meta name="description" content="" />
  <meta name="keywords" content="bootstrap, bootstrap4" />

  <!-- Bootstrap CSS -->
  <link href="css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css" rel="stylesheet">
  <link href="css/tiny-slider.css" rel="stylesheet">
  <link href="css/style.css" rel="stylesheet">
  <title>Furniture Free Bootstrap 5 Template for Furniture and Interior Design Websites by Untree.co</title>

  <style>
    .login-box {
      width: 350px;
      padding: 30px;
      margin: 50px 50px 0 500px;
      background: #ffffff;
      border-radius: 12px;
      box-shadow: 5px 5px 8px rgba(0,0,0,0.1);
    }

    .login-box label {
      display: block;
      margin-bottom: 4px;
      font-weight: bold;
      color: #3b5d50;
    }

    .login-box input[type="text"],
    .login-box input[type="password"],
    .login-box input[type="email"] {
      width: 100%;
      padding: 6px;
      margin-bottom: 8px;
      border: 1px solid #ccc;
      border-radius: 6px;
      box-sizing: border-box;
    }

    .login-box input[type="submit"] {
      width: 100%;
      padding: 8px;
      background: #3b5d50;
      color: #fff;
      border: none;
      border-radius: 5px;
      cursor: pointer;
      font-size: 14px;
    }

    .login-box input[type="submit"]:hover {
      background: #2f4a3e;
    }

    .login-box .register-link {
      display: block;
      text-align: center;
      margin-top: 8px;
      color: #3b5d50;
      text-decoration: none;
    }

    .login-box .register-link:hover {
      text-decoration: underline;
    }
  </style>
</head>

<body>

<%@include file="header.jsp" %>

<%
String msg = (String)session.getAttribute("msg");
if(msg!=null) {
    out.println(msg);
}
%>

<div class="box-container">
  <div class="login-box">
    <h1 style="color: #3c5c54;">Registration Page</h1>

    <form action="RegistrationServlet" method="post">
      <label for="username">Username</label>
      <input type="text" placeholder="Enter Username" name="username" id="username" required>

      <label for="email">Email</label>
      <input type="email" placeholder="Enter Email" name="email" id="email" required>

      <label for="password">Password</label>
      <input type="password" placeholder="Enter Password" name="password" id="password" required minlength="4" maxlength="16">

      <label for="phone">Phone</label>
      <input type="text" placeholder="Enter Phone" name="phone" id="phone" required>

      <label for="address">Address</label>
      <input type="text" placeholder="Enter Address" name="address" id="address" required>

      <input type="submit" value="Register">

      <a href="login.jsp" class="register-link">Already Registered? Login</a>
    </form>
  </div>
</div>
<br>

<%@include file="footer.jsp" %>

</body>
</html>
