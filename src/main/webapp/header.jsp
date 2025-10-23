<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
  
  	<!-- include the header.css -->  
	<link rel = "stylesheet" href = "css/header.css">

</head>

<body>
    <header>
        <nav class="navbar">
            <div class="navbar-left">
                <img src = "img/logo.png" alt = "logo" class = "logo" width = "80px" height = "55px">
                <span class = "name">DriveSwift</span>
            </div>
            <button class="hamburger">
                <span class="hamburger-line"></span>
                <span class="hamburger-line"></span>
                <span class="hamburger-line"></span>
            </button>
            <div class="navbar-middle">
                <ul>
                    <li><a href="customerHome.jsp">Home</a></li>
                    <li><a href="#">About</a></li>
                    <li><a href="${pageContext.request.contextPath}/vehicle">Rental Deals</a></li>
                    <li><a href="#">Reviews</a></li>
                    <li><a href="#">Contact</a></li>
                </ul>
            </div>
            <div class="navbar-right">
                <a href="login.jsp" class= "button" id = "login">Login</a>
                <a href="registerCustomer.jsp" class= "button" id = "sign-up">Sign Up</a>
            </div>
        </nav>
    </header>

    <script>
        const hamburger = document.querySelector('.hamburger');
        const navbarMiddle = document.querySelector('.navbar-middle');

        hamburger.addEventListener('click', () => {
            navbarMiddle.classList.toggle('active');
        });
    </script>
    
</body>
</html>