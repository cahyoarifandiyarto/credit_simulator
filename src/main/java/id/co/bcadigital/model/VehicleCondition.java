package id.co.bcadigital.model;

public enum VehicleCondition {

    BEKAS,
    BARU;

    public static VehicleCondition fromString(String s) {
        s = s.toLowerCase();
        return switch (s) {
            case "bekas" -> BEKAS;
            case "baru" -> BARU;
            default -> null;
        };
    }

}
