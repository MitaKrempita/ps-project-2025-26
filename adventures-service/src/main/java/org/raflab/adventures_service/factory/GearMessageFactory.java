package org.raflab.adventures_service.factory;

public class GearMessageFactory {
    public static String createGearNotice(String type, String itemName) {
        if (type.equalsIgnoreCase("MANDATORY")) {
            return "Obavezno morate poneti: " + itemName;
        } else {
            return "Preporucujemo da ponesete: " + itemName;
        }
    }
}
