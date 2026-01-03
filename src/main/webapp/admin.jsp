<!DOCTYPE html>
<html lang="en">
<head>
  <!-- basic -->
  <meta charset="utf-8">
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <!-- site metas -->
  <title>Admin Furniture Home Page</title>
  <link rel="stylesheet" href="css/bootstrap.min.css">
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
  <%@ include file="header.jsp" %>

  <div class="login_section">
    <div class="container">
      <div class="row">
        <div class="col-sm-9 col-md-7 col-lg-5 mx-auto">
          <div class="card card-signin my-5">
            <div class="card-body text-center">
              <h5 class="card-title">Admin Furniture Home Page</h5>
              <h3>
                WELCOME
                <% String username = (String) request.getAttribute("username"); out.print(username); %>
                To Furniture
              </h3>

              <!-- Local Furniture Image -->
              <img 
                src="images/6d97e600-9c1a-4687-94dc-ee69480ea646.jpg" 
                alt="Furniture showcase" 
                class="img-fluid rounded my-3" 
                style="max-width:100%; height:auto;">

              <p class="text-muted">Explore our fine selection of stylish furniture.</p>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>

  <%@ include file="footer.jsp" %>
</body>
</html>
