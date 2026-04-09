package raf.ppantic.accomodation_service.factory;


import raf.ppantic.accomodation_service.entity.Unit;

public class ApartmentUnit implements AccomodationUnit {
    private final Unit unit;
    public ApartmentUnit(Unit unit) { this.unit = unit; }
    @Override public Unit getUnit() { return unit; }
    @Override public int getMinStayNights() { return 2; }
    @Override public int getMaxStayNights() { return 30; }
    @Override public int getMaxGuests() { return 6; }
    @Override public double getCleaningFeeMultiplier() { return 0.10; }
}
