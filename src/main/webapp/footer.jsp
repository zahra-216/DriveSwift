<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title></title>
    
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css"
    integrity="sha512-9usAa10IRO0HhonpyAIVpjrylPvoDwiPUiKdWk5t3PyolY1cOd4DSE0Ga+ri4AuTroPR5aQvXU9xC6qOPnzFeg=="
    crossorigin="anonymous" referrerpolicy="no-referrer" />
    
    <link rel="stylesheet" href="css/footer.css">
</head>

<body class="body">
    <div class="main-wrapper">
        <main class="main-content">
           
        </main>
        <footer class="footer">
            <div class="container">
                <div class="grid">
                    <div class="footer-section">
                        <div class="logo-area">
                            <img src = "img/logo.png" alt = "logo" class = "footer_logo" width = "70px" height = "57px">
                            <h3 class="logo-text">DriveSwift</h3>
                        </div>
                        <p class="company-description">We're here to provide you with the best vehicles and a seamless rental experience. Stay connected for updates, special offers, and more. Drive with confidence!</p>
                        <div class="social-links">
                            <a href="#" class="social-link"><i class="fab fa-facebook-f social-icon"></i></a>
                            <a href="#" class="social-link"><i class="fab fa-twitter social-icon"></i></a>
                            <a href="#" class="social-link"><i class="fab fa-linkedin-in social-icon"></i></a>
                            <a href="#" class="social-link"><i class="fab fa-instagram social-icon"></i></a>
                        </div>
                    </div>
                    <div class="footer-section">
                        <h3 class="footer-heading">Our Services</h3>
                        <ul class="footer-list">
                            <li><a href="#" class="footer-link">Home</a></li>
                            <li><a href="#" class="footer-link">About</a></li>
                            <li><a href="${pageContext.request.contextPath}/vehicle" class="footer-link">Rental Deals</a></li>
                            <li><a href="#" class="footer-link">Reviews</a></li>
                            <li><a href="#" class="footer-link">Contact</a></li>
                        </ul>
                    </div>
                    <div class="footer-section">
                        <h3 class="footer-heading">Vehicle Types</h3>
                        <ul class="footer-list">
                            <li><a href="#" class="footer-link">Car</a></li>
                            <li><a href="#" class="footer-link">Van</a></li>
                            <li><a href="#" class="footer-link">Jeep</a></li>
                            <li><a href="#" class="footer-link">SUV</a></li>
                            <li><a href="#" class="footer-link">Buddy</a></li>
                        </ul>
                    </div>
                    <div class="footer-section">
                        <h3 class="footer-heading">Contact</h3>
                        <ul class="contact-list">
                            <li class="contact-item">
                                <i class="fas fa-phone-alt contact-icon"></i>
                                <span class="contact-text">+94 78 256 9372</span>
                            </li>
                            <li class="contact-item">
                                <i class="fas fa-map-marker-alt contact-icon"></i>
                                <span class="contact-text">258A, Park Avenue, Colombo, Sri Lanka</span>
                            </li>
                            <li class="contact-item">
                                <i class="fas fa-envelope contact-icon"></i>
                                <span class="contact-text">info@driveswift.com</span>
                            </li>
                        </ul>
                    </div>
                </div>
                <div class="copyright">
                    Copyright © 2024 DriveSwift. All rights reserved.
                </div>
            </div>
        </footer>
    </div>
</body>
</html>