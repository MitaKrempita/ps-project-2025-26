package raf.ppantic.accomodation_service.factory;

import raf.ppantic.accomodation_service.entity.Unit;
public class TentUnit implements AccomodationUnit {
    private final Unit unit;
    public TentUnit(Unit unit) { this.unit = unit; }
    @Override public Unit getUnit() { return unit; }
    @Override public int getMinStayNights() { return 1; }
    @Override public int getMaxStayNights() { return 21; }
    @Override public int getMaxGuests() { return 4; }
    @Override public double getCleaningFeeMultiplier() { return 0.02; }
}
