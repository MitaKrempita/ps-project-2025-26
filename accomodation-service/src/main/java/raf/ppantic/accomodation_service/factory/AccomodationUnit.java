package raf.ppantic.accomodation_service.factory;

import raf.ppantic.accomodation_service.entity.Unit;

public interface AccomodationUnit {
    Unit getUnit();
    int getMinStayNights();
    int getMaxStayNights();
    int getMaxGuests();
    double getCleaningFeeMultiplier();
}
