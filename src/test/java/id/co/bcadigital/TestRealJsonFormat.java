package id.co.bcadigital;

import id.co.bcadigital.model.VehicleCondition;
import id.co.bcadigital.model.VehicleLoanSimulation;
import id.co.bcadigital.model.VehicleType;
import id.co.bcadigital.util.JsonParser;

public class TestRealJsonFormat {
    public static void main(String[] args) {
        String jsonResponse = "{\n" +
                "\"vehicleType\": \"Mobil\",\n" +
                "\"vehicleCondition\": \"Baru\",\n" +
                "\"vehicleYear\": 2025,\n" +
                "\"totalLoanAmount\": 1000000000,\n" +
                "\"loanTenure\": 6,\n" +
                "\"downPayment\": 500000000\n" +
                "}";
        
        System.out.println("Testing with actual JSON format:");
        System.out.println(jsonResponse);
        System.out.println();
        
        try {
            VehicleLoanSimulation simulation = JsonParser.parseVehicleLoanSimulation(jsonResponse);
            
            System.out.println("Parsing successful!");
            System.out.println("Vehicle Type: " + simulation.getVehicleType());
            System.out.println("Vehicle Condition: " + simulation.getVehicleCondition());
            System.out.println("Vehicle Year: " + simulation.getVehicleYears());
            System.out.println("Loan Amount: " + simulation.getLoanAmount());
            System.out.println("Tenor: " + simulation.getTenorYears() + " years");
            System.out.println("Down Payment: " + simulation.getDownPaymentAmount());
            
            System.out.println("\nExpected values:");
            System.out.println("Vehicle Type: MOBIL - " + (simulation.getVehicleType() == VehicleType.MOBIL ? "✓" : "✗"));
            System.out.println("Vehicle Condition: BARU - " + (simulation.getVehicleCondition() == VehicleCondition.BARU ? "✓" : "✗"));
            System.out.println("Vehicle Year: 2025 - " + (simulation.getVehicleYears() == 2025 ? "✓" : "✗"));
            System.out.println("Loan Amount: 1000000000 - " + (simulation.getLoanAmount() == 1000000000L ? "✓" : "✗"));
            System.out.println("Tenor: 6 years - " + (simulation.getTenorYears() == 6 ? "✓" : "✗"));
            System.out.println("Down Payment: 500000000 - " + (simulation.getDownPaymentAmount() == 500000000L ? "✓" : "✗"));
            
        } catch (Exception e) {
            System.out.println("Parsing failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}