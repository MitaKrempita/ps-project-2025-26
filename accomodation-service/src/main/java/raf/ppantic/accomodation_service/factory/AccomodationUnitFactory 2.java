package raf.ppantic.accomodation_service.factory;

import org.springframework.stereotype.Component;
import raf.ppantic.accomodation_service.entity.Unit;

@Component
public class AccomodationUnitFactory {
    public AccomodationUnit create(Unit unit) {
        String type = unit.getUnitType().trim().toUpperCase();
        return switch (type) {
            case "APARTMENT" -> new ApartmentUnit(unit);
            case "CABIN" -> new CabinUnit(unit);
            case "TENT" -> new TentUnit(unit);
            default -> throw new IllegalArgumentException("Unsupported unit type " + type);
        };
    }
}
