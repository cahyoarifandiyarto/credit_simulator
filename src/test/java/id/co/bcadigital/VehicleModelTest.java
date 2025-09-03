package id.co.bcadigital;

import id.co.bcadigital.model.*;

public class VehicleModelTest {
    
    public void runTests() {
        testVehicleTypeEnum();
        testVehicleConditionEnum();
        testVehicleLoanSimulationModel();
        testPaymentInfoModel();
        testSheetModel();
    }
    
    private void testVehicleTypeEnum() {
        SimpleTestRunner.assertEquals("Vehicle type from motor string", 
            VehicleType.MOTOR, VehicleType.fromString("motor"));
        SimpleTestRunner.assertEquals("Vehicle type from mobil string", 
            VehicleType.MOBIL, VehicleType.fromString("mobil"));
        SimpleTestRunner.assertEquals("Vehicle type case insensitive", 
            VehicleType.MOTOR, VehicleType.fromString("MOTOR"));
        SimpleTestRunner.assertEquals("Invalid vehicle type", 
            null, VehicleType.fromString("invalid"));
    }
    
    private void testVehicleConditionEnum() {
        SimpleTestRunner.assertEquals("Vehicle condition from bekas string", 
            VehicleCondition.BEKAS, VehicleCondition.fromString("bekas"));
        SimpleTestRunner.assertEquals("Vehicle condition from baru string", 
            VehicleCondition.BARU, VehicleCondition.fromString("baru"));
        SimpleTestRunner.assertEquals("Vehicle condition case insensitive", 
            VehicleCondition.BEKAS, VehicleCondition.fromString("BEKAS"));
        SimpleTestRunner.assertEquals("Invalid vehicle condition", 
            null, VehicleCondition.fromString("invalid"));
    }
    
    private void testVehicleLoanSimulationModel() {
        VehicleLoanSimulation simulation = new VehicleLoanSimulation(
            VehicleType.MOBIL, 
            VehicleCondition.BARU, 
            2024, 
            100000000L, 
            3, 
            35000000L
        );
        
        SimpleTestRunner.assertEquals("Vehicle type", VehicleType.MOBIL, simulation.getVehicleType());
        SimpleTestRunner.assertEquals("Vehicle condition", VehicleCondition.BARU, simulation.getVehicleCondition());
        SimpleTestRunner.assertEquals("Vehicle years", 2024, simulation.getVehicleYears());
        SimpleTestRunner.assertEquals("Loan amount", 100000000L, simulation.getLoanAmount());
        SimpleTestRunner.assertEquals("Tenor years", 3, simulation.getTenorYears());
        SimpleTestRunner.assertEquals("Down payment amount", 35000000L, simulation.getDownPaymentAmount());
        
        SimpleTestRunner.assertNotNull("ToString should not be null", simulation.toString());
        SimpleTestRunner.assertTrue("ToString should contain vehicle type", 
            simulation.toString().contains("MOBIL"));
    }
    
    private void testPaymentInfoModel() {
        PaymentInfo paymentInfo = new PaymentInfo(1, 2500000.0, 8.0);
        
        SimpleTestRunner.assertEquals("Year", 1, paymentInfo.getYear());
        SimpleTestRunner.assertEquals("Monthly payment", 2500000.0, paymentInfo.getMonthlyPayment());
        SimpleTestRunner.assertEquals("Annual interest rate", 8.0, paymentInfo.getAnnualInterestRate());
        
        SimpleTestRunner.assertNotNull("ToString should not be null", paymentInfo.toString());
        SimpleTestRunner.assertTrue("ToString should contain year", 
            paymentInfo.toString().contains("year=1"));
    }
    
    private void testSheetModel() {
        VehicleLoanSimulation simulation = new VehicleLoanSimulation(
            VehicleType.MOTOR, VehicleCondition.BEKAS, 2020, 20000000L, 2, 5000000L
        );
        PaymentInfo payment1 = new PaymentInfo(1, 1000000.0, 9.0);
        PaymentInfo payment2 = new PaymentInfo(2, 1050000.0, 9.5);
        
        java.util.List<PaymentInfo> payments = java.util.Arrays.asList(payment1, payment2);
        Sheet sheet = new Sheet(simulation, payments);
        
        SimpleTestRunner.assertEquals("Sheet simulation", simulation, sheet.getVehicleLoanSimulation());
        SimpleTestRunner.assertEquals("Sheet payment infos", payments, sheet.getPaymentInfos());
        SimpleTestRunner.assertEquals("Sheet payment count", 2, sheet.getPaymentInfos().size());
        
        SimpleTestRunner.assertNotNull("ToString should not be null", sheet.toString());
        SimpleTestRunner.assertTrue("ToString should contain Sheet", 
            sheet.toString().contains("Sheet"));
    }
}