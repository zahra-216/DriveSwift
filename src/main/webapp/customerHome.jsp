<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
	
	<title>Home Page - Customer</title>
	
	<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" integrity="sha512-9usAa10IRO0HhonpyAIVpjrylPvoDwiPUiKdWk5t3PyolY1cOd4DSE0Ga+ri4AuTroPR5aQvXU9xC6qOPnzFeg==" crossorigin="anonymous" referrerpolicy="no-referrer" />
	<link rel = "stylesheet" href = "css/customerHome.css">
</head>

<body>
	<!-- include the header.jsp file -->
	<jsp:include page = "header.jsp"/>

	<section class="hero">
        <div class="hero-left">
            <div class="trusted-badge">
                <span style="font-size: 0.9em; color: #777;">100% Trusted car rental platform in SriLanka</span>
            </div>
            <h1>FAST AND EASY WAY <br> TO RENT A CAR</h1>
            <p>Discover a seam less vehicle rental experience with us. Choose from a range of premium vehicles to suit your style and needs, and hit the road with confidence. Quick, easy, and reliable - rent your ride today!</p>
        </div>
        <div class="hero-right">
            <img src="img/bg1.jpg" alt="blue_car">
        </div>
    </section>

    <section class="how-it-works">
    	<h2>How it Works</h2>
    	<p class="how-it-works-description">Renting a vehicle with us is simple! Choose your vehicle, pick your dates, and complete your booking. We'll handle the rest, ensuring a smooth start to your journey.</p>
    		<div class="steps-container">
		        <div class="step">
		            <div class="step-icon" style="background-color: #ede7f6;">
		                <i class="fas fa-sign-in-alt fa-2x" style="color: #673ab7;"></i>
		            </div>
		            <h3>Login</h3>
		            <p>Login to your account to start your vehicle rental process.</p>
		        </div>
		        <div class="step">
		            <div class="step-icon" style="background-color: #ffe0b2;">
		                <i class="fas fa-car fa-2x" style="color: #ff9800;"></i>
		            </div>
		            <h3>Choose Vehicle</h3>
		            <p>Select from our wide range of vehicles to find the perfect one for your needs.</p>
		        </div>
		        <div class="step">
		            <div class="step-icon" style="background-color: #ffcdd2;">
		                <i class="fas fa-check-circle fa-2x" style="color: #f44336;"></i>
		            </div>
		            <h3>Book Your Vehicle</h3>
		            <p>Complete your booking with just a few clicks and get ready for your trip.</p>
		        </div>
    		</div>
	</section>
	
	<!-- include the footer.jsp file -->
	<jsp:include page = "footer.jsp"/>

</body>
</html>