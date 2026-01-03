<!DOCTYPE html>
<html lang="en">
<head>
  <!-- basic -->
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <!-- site metas -->
  <title>Home</title>
  <!-- bootstrap css -->
  <link rel="stylesheet" type="text/css" href="css/bootstrap.min.css">
  <link rel="stylesheet" type="text/css" href="css/style.css">
  <link rel="stylesheet" href="css/responsive.css">
</head>

<body>
<%@include file="adminheader.jsp" %>

<div class="login_section">
  <div class="container">
    <div class="row">
      <div class="col-sm-12 text-center my-4">
        <h5 class="card-title">Admin Furniture Home Page</h5>
        <h3>WELCOME 
          <%
          String username = (String)request.getAttribute("username");
          out.print(username);
          %>
          To Furniture
        </h3>
      </div>

     
      <div class="col-sm-12 d-flex justify-content-center gap-4">

        
          <img src="images/couch.png" alt="Add Product" width="200" height="150">
          
        </a>

        
        
          <img src="images/img-grid-1.jpg" alt="List Products" width="200" height="150">
          
        </a>

        
          <img src="images/img-grid-2.jpg" alt="Search Product" width="200" height="150">
          
        </a>
      </div>

      
    </div>
  </div>
</div>

<%@include file="footer.jsp" %>
</body>
</html>