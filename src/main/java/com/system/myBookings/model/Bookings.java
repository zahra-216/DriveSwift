package com.system.myBookings.model;

import java.util.Date;

public class Bookings {
	private int user_id;
	private int booking_id;
	private int vehicle_id;
	private Date booking_date;
	private Date rental_start_date;
	private Date rental_end_date;
	
	public Bookings(int user_id, int booking_id, int vehicle_id, Date booking_date, Date rental_start_date, Date rental_end_date) {
		this.user_id = user_id;
		this.booking_id = booking_id;
		this.vehicle_id = vehicle_id;
		this.booking_date = booking_date;
		this.rental_start_date = rental_start_date;
		this.rental_end_date = rental_end_date;
	} 
	
	public int getUser_id() {
		return user_id;
	}

	public int getBooking_id() {
		return booking_id;
	}

	public int getVehicle_id() {
		return vehicle_id;
	}

	public Date getBooking_date() {
		return booking_date;
	}

	public Date getRental_start_date() {
		return rental_start_date;
	}

	public Date getRental_end_date() {
		return rental_end_date;
	}

	

}
