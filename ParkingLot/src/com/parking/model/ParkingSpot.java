package com.parking.model;

public class ParkingSpot 
{
	private final String spotId;
	private final SpotType spotType;
	private boolean occupied;
	private Vehicle vehicle;
	
	public ParkingSpot(String spotId,SpotType spotType)
	{
		this.spotId=spotId;
		this.spotType=spotType;
	}
	
	public boolean isFree()
	{
//		if(occupied==false)
//		{
//			return true;
//		}
//		return false;
		return !occupied;
	}
	
	public boolean canFitVehicle(VehicleType vehicleType)
	{
		if (vehicleType == VehicleType.CAR &&
			    spotType == SpotType.MEDIUM) {
			    return true;
			}
		else if(vehicleType==VehicleType.BIKE && spotType==SpotType.SMALL)
		{
			return true;
		}
		else if(vehicleType==VehicleType.TRUCK && spotType==SpotType.LARGE)
		{
			return true;
		}
		return false;
	}
	
	
}
