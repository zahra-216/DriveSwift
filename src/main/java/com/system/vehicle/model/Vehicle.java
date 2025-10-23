package com.system.vehicle.model;

public class Vehicle {
	private int vehicleId;
	private String vehicleName;
	private String imagePath;
	private String category;
	private double costPerKm;
	private String availabilityStatus;
	private int capacity;
	private String range;

	public Vehicle(int vehicleId) {
		this.vehicleId = vehicleId;
	}

	public Vehicle(int vehicleId, String vehicleName, String imagePath, String category, double costPerKm, String availabilityStatus, int capacity, String range) {
		this.vehicleId = vehicleId;
		this.vehicleName = vehicleName;
		this.imagePath = imagePath;
		this.category = category;
		this.costPerKm = costPerKm;
		this.availabilityStatus = availabilityStatus;
		this.capacity = capacity;
		this.range = range;
	} 

	// getters
	public int getVehicleId() {
		return vehicleId;
	}

	public String getVehicleName() {
		return vehicleName;
	}

	public String getImagePath() {
		return imagePath;
	}

	public String getCategory() {
		return category;
	}

	public double getCostPerKm() {
		return costPerKm;
	}

	public String getAvailabilityStatus() {
		return availabilityStatus;
	}

	public int getCapacity() {
		return capacity;
	}

	public String getRange() {
		return range;
	}
	
}
