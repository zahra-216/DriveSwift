<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0" />
	<title>Rental Deals</title>
	
	<link href="https://cdn.jsdelivr.net/npm/remixicon@4.5.0/fonts/remixicon.css" rel="stylesheet" />
	<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/swiper@11/swiper-bundle.min.css" />
    <link rel = "stylesheet" href = "css/vehicles.css">
</head>

<body>
	<!-- include the header.jsp file -->
	<jsp:include page = "header.jsp"/>
	
	<section class="deals" id="deals">
		<div class="section_container deals_container">
	        <h2 class="section_header">Most popular vehicle rental deals</h2>
	        <p class="section_description">
	          Explore our top vehicle rental deals, handpicked to give you the best
	          value and experience. Book now and drive your favorite ride at an
	          incredible rate!
	        </p>
	        
	        <div class="deals_tab">
	          <button class="btn active" data-name="all">Show All</button>
	          <button class="btn" data-name="car">Car</button>
	          <button class="btn" data-name="van">Van</button>
	          <button class="btn" data-name="jeep">Jeep</button>
	          <button class="btn" data-name="suv">SUV</button>
	          <button class="btn" data-name="buddy">Buddy</button>
	        </div>
	        
	        <div class = "filterable_cards">
	        
	        <c:forEach var = "vehicle" items = "${vehicleList}">
	         	<div class="deals_card ${vehicle.availabilityStatus != 'Available' ? 'unavailable' : ''}" data-category = "${vehicle.category.toLowerCase()}">
	                <img src="${vehicle.imagePath}" alt="${vehicle.vehicleName}" onerror="this.onerror=null; this.src='img/default-car.png';" />
		                <div class="deals_rating">
		                <span><i class="ri-star-fill"></i></span>
		                <span><i class="ri-star-fill"></i></span>
		                <span><i class="ri-star-fill"></i></span>
		                <span><i class="ri-star-fill"></i></span>
		                <span><i class="ri-star-line"></i></span>
		                <span>(4.5)</span>
		                </div>
		                <h4>Vehicle ID : ${vehicle.vehicleId}</h4>
		                <h4>${vehicle.vehicleName}</h4>
		                <div class="card_grid">
			                <div> <span><i class="ri-group-line"></i></span> ${vehicle.capacity} People </div>
			                <div> <span><i class="ri-steering-2-line"></i></span> ${vehicle.range} </div>	                
			                <div> <span><i class="ri-car-line"></i></span> Petrol/Diesel </div>
			                <div> <span><i class="ri-speed-up-line"></i></span> 400km </div>
		                </div>
	                	<hr />
		                <div class="card_footer">
		                <h3>${vehicle.costPerKm}<span>/Per km</span></h3>
		                <c:choose>
	                    	<c:when test="${vehicle.availabilityStatus == 'Available'}">
	                        	<a href="booking.jsp?vehicleId=${vehicle.vehicleId}">Rent Now <span><i class="ri-arrow-right-line"></i></span> </a>
	                        </c:when>
	                        <c:otherwise> 
	                            <a href = "#">${vehicle.availabilityStatus == 'Booked' ? 'Booked' : 'Under Maintenance'}</a>
	                        </c:otherwise>
	                    </c:choose>
		                </div>
	            	</div>
	            </c:forEach>
	        </div>
        </div>
    </section>
    
 	<!-- include the footer.jsp file -->
 	<jsp:include page = "footer.jsp" />

	<!-- include the java script file -->
   	<script src = "js/vehicleFilter.js"></script>
</body>
</html>