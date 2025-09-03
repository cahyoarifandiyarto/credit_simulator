package id.co.bcadigital.model;

public enum VehicleType {

    MOTOR,
    MOBIL;

    public static VehicleType fromString(String s) {
        s = s.toLowerCase();
        return switch (s) {
            case "motor" -> MOTOR;
            case "mobil" -> MOBIL;
            default -> null;
        };
    }

}
