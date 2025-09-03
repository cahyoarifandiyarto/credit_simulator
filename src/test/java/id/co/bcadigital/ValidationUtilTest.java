package id.co.bcadigital;

import id.co.bcadigital.model.VehicleCondition;
import id.co.bcadigital.util.ValidationUtil;

public class ValidationUtilTest {
    
    public void runTests() {
        testMenuSelectionValidation();
        testVehicleYearValidation();
        testLoanAmountValidation();
        testTenorYearsValidation();
        testDownPaymentValidation();
    }
    
    private void testMenuSelectionValidation() {
        SimpleTestRunner.assertTrue("Valid menu selection 1", 
            ValidationUtil.isValidMenuSelection("1", 1, 3));
        SimpleTestRunner.assertTrue("Valid menu selection 3", 
            ValidationUtil.isValidMenuSelection("3", 1, 3));
        SimpleTestRunner.assertFalse("Invalid menu selection 0", 
            ValidationUtil.isValidMenuSelection("0", 1, 3));
        SimpleTestRunner.assertFalse("Invalid menu selection 4", 
            ValidationUtil.isValidMenuSelection("4", 1, 3));
        SimpleTestRunner.assertFalse("Invalid menu selection text", 
            ValidationUtil.isValidMenuSelection("abc", 1, 3));
    }
    
    private void testVehicleYearValidation() {
        SimpleTestRunner.assertTrue("Valid 4-digit year", 
            ValidationUtil.isValidVehicleYear("2024"));
        SimpleTestRunner.assertFalse("Invalid 3-digit year", 
            ValidationUtil.isValidVehicleYear("202"));
        SimpleTestRunner.assertFalse("Invalid 5-digit year", 
            ValidationUtil.isValidVehicleYear("20242"));
        SimpleTestRunner.assertFalse("Invalid text year", 
            ValidationUtil.isValidVehicleYear("abcd"));
        SimpleTestRunner.assertFalse("Null year", 
            ValidationUtil.isValidVehicleYear(null));
            
        SimpleTestRunner.assertTrue("New vehicle current year", 
            ValidationUtil.isVehicleYearValidForCondition(2024, VehicleCondition.BARU));
        SimpleTestRunner.assertTrue("Used vehicle any year", 
            ValidationUtil.isVehicleYearValidForCondition(2020, VehicleCondition.BEKAS));
    }
    
    private void testLoanAmountValidation() {
        SimpleTestRunner.assertTrue("Valid loan amount", 
            ValidationUtil.isValidLoanAmount("50000000"));
        SimpleTestRunner.assertFalse("Zero loan amount", 
            ValidationUtil.isValidLoanAmount("0"));
        SimpleTestRunner.assertFalse("Too high loan amount", 
            ValidationUtil.isValidLoanAmount("1000000000"));
        SimpleTestRunner.assertFalse("Invalid loan amount text", 
            ValidationUtil.isValidLoanAmount("abc"));
    }
    
    private void testTenorYearsValidation() {
        SimpleTestRunner.assertTrue("Valid tenor 3 years", 
            ValidationUtil.isValidTenorYears("3"));
        SimpleTestRunner.assertTrue("Valid tenor 1 year", 
            ValidationUtil.isValidTenorYears("1"));
        SimpleTestRunner.assertTrue("Valid tenor 6 years", 
            ValidationUtil.isValidTenorYears("6"));
        SimpleTestRunner.assertFalse("Invalid tenor 0 years", 
            ValidationUtil.isValidTenorYears("0"));
        SimpleTestRunner.assertFalse("Invalid tenor 7 years", 
            ValidationUtil.isValidTenorYears("7"));
        SimpleTestRunner.assertFalse("Invalid tenor text", 
            ValidationUtil.isValidTenorYears("abc"));
    }
    
    private void testDownPaymentValidation() {
        long loanAmount = 100000000L; // 100 million
        
        SimpleTestRunner.assertTrue("Valid down payment for new vehicle", 
            ValidationUtil.isValidDownPayment(35000000L, loanAmount, VehicleCondition.BARU));
        SimpleTestRunner.assertTrue("Valid down payment for used vehicle", 
            ValidationUtil.isValidDownPayment(25000000L, loanAmount, VehicleCondition.BEKAS));
        SimpleTestRunner.assertFalse("Invalid down payment for new vehicle", 
            ValidationUtil.isValidDownPayment(20000000L, loanAmount, VehicleCondition.BARU));
        SimpleTestRunner.assertFalse("Invalid down payment for used vehicle", 
            ValidationUtil.isValidDownPayment(20000000L, loanAmount, VehicleCondition.BEKAS));
            
        SimpleTestRunner.assertEquals("Min down payment for new vehicle", 
            35000000L, ValidationUtil.calculateMinDownPayment(loanAmount, VehicleCondition.BARU));
        SimpleTestRunner.assertEquals("Min down payment for used vehicle", 
            25000000L, ValidationUtil.calculateMinDownPayment(loanAmount, VehicleCondition.BEKAS));
        
        SimpleTestRunner.assertEquals("Down payment percentage for new vehicle", 
            35, ValidationUtil.getDownPaymentPercentage(VehicleCondition.BARU));
        SimpleTestRunner.assertEquals("Down payment percentage for used vehicle", 
            25, ValidationUtil.getDownPaymentPercentage(VehicleCondition.BEKAS));
    }
}