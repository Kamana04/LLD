package Parkinglot.LookupStrategy;

import Parkinglot.Entity.ParkingSpot;

import java.util.List;

public interface ParkingSpotLookUpStrategy {

    ParkingSpot selectSpot(List<ParkingSpot> spots);
}
