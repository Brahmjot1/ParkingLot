package com.parking.model;



public class Vehicle 
{
  private final String vehicleNo;
  private final VehicleType vehicleType;
public String getVehicleNo() {
	return vehicleNo;
}
public VehicleType getVehicleType() {
	return vehicleType;
}
public Vehicle(String vehicleNo, VehicleType vehicleType) {
	super();
	this.vehicleNo = vehicleNo;
	this.vehicleType = vehicleType;
}
   
}
