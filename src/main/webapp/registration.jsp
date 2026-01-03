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


<body>
<%@include file="header.jsp" %>
<%
String msg = (String)session.getAttribute("reg_msg");
if(msg != null) {
    out.println("<p style='color: green;'>" + msg + "</p>");
    session.removeAttribute("reg_msg");
}
%>

<form action="registerServlet" method="post">
    <h2>New User Registration</h2>
    Full Name: <input type="text" name="fullname" placeholder="Enter your full name" required><br><br>
    Username: <input type="text" name="username" placeholder="Choose a username" required><br><br>
    Password: <input type="password" name="password" placeholder="Choose a password" required minlength="4" maxlength="16"><br><br>
    Email: <input type="email" name="email" placeholder="Enter your email" required><br><br>
    Phone: <input type="text" name="phone" placeholder="Enter your phone number" pattern="[0-9]{10}" title="10 digit number" required><br><br>

    <input type="submit" value="Register"><br><br>
    <a href="login.jsp">Already have an account? Login</a>
</form>
<%@include file="footer.jsp" %>

</body>
</html>