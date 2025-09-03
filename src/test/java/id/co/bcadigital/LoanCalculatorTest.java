package id.co.bcadigital;

import id.co.bcadigital.model.*;
import id.co.bcadigital.service.*;
import java.util.List;

public class LoanCalculatorTest {
    
    public void runTests() {
        testCarLoanCalculator();
        testMotorcycleLoanCalculator();
        testLoanCalculationResults();
    }
    
    private void testCarLoanCalculator() {
        CarLoanCalculatorServiceImpl carCalculator = new CarLoanCalculatorServiceImpl();
        VehicleLoanSimulation simulation = new VehicleLoanSimulation(
            VehicleType.MOBIL, 
            VehicleCondition.BARU, 
            2024, 
            100000000L, 
            3, 
            35000000L
        );
        
        List<PaymentInfo> results = carCalculator.simulate(simulation);
        
        SimpleTestRunner.assertNotNull("Car loan results should not be null", results);
        SimpleTestRunner.assertEquals("Car loan should have 3 payment periods", 3, results.size());
        
        PaymentInfo firstYear = results.get(0);
        SimpleTestRunner.assertEquals("First year should be year 1", 1, firstYear.getYear());
        SimpleTestRunner.assertEquals("First year interest rate should be 8%", 8.0, firstYear.getAnnualInterestRate());
        SimpleTestRunner.assertTrue("First year monthly payment should be positive", 
            firstYear.getMonthlyPayment() > 0);
    }
    
    private void testMotorcycleLoanCalculator() {
        MotorCycleLoanCalculatorServiceImpl motorcycleCalculator = new MotorCycleLoanCalculatorServiceImpl();
        VehicleLoanSimulation simulation = new VehicleLoanSimulation(
            VehicleType.MOTOR, 
            VehicleCondition.BEKAS, 
            2020, 
            20000000L, 
            2, 
            5000000L
        );
        
        List<PaymentInfo> results = motorcycleCalculator.simulate(simulation);
        
        SimpleTestRunner.assertNotNull("Motorcycle loan results should not be null", results);
        SimpleTestRunner.assertEquals("Motorcycle loan should have 2 payment periods", 2, results.size());
        
        PaymentInfo firstYear = results.get(0);
        SimpleTestRunner.assertEquals("First year should be year 1", 1, firstYear.getYear());
        SimpleTestRunner.assertEquals("First year interest rate should be 9%", 9.0, firstYear.getAnnualInterestRate());
        SimpleTestRunner.assertTrue("First year monthly payment should be positive", 
            firstYear.getMonthlyPayment() > 0);
    }
    
    private void testLoanCalculationResults() {
        CarLoanCalculatorServiceImpl calculator = new CarLoanCalculatorServiceImpl();
        VehicleLoanSimulation simulation = new VehicleLoanSimulation(
            VehicleType.MOBIL, 
            VehicleCondition.BARU, 
            2024, 
            100000000L, 
            2, 
            35000000L
        );
        
        List<PaymentInfo> results = calculator.simulate(simulation);
        
        SimpleTestRunner.assertEquals("Should have 2 years of payments", 2, results.size());
        
        PaymentInfo year1 = results.get(0);
        PaymentInfo year2 = results.get(1);
        
        SimpleTestRunner.assertEquals("Year 1 interest rate", 8.0, year1.getAnnualInterestRate());
        SimpleTestRunner.assertEquals("Year 2 interest rate", 8.1, year2.getAnnualInterestRate());
        
        SimpleTestRunner.assertTrue("Year 1 payment should be different from year 2", 
            Math.abs(year1.getMonthlyPayment() - year2.getMonthlyPayment()) > 0.01);
    }
}