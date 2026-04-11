package raf.ppantic.accomodation_service.factory;

import raf.ppantic.accomodation_service.entity.Unit;
public class CabinUnit implements AccomodationUnit {
    private final Unit unit;
    public CabinUnit(Unit unit) { this.unit = unit; }
    @Override public Unit getUnit() { return unit; }
    @Override public int getMinStayNights() { return 1; }
    @Override public int getMaxStayNights() { return 14; }
    @Override public int getMaxGuests() { return 2; }
    @Override public double getCleaningFeeMultiplier() { return 0.05; }
}
