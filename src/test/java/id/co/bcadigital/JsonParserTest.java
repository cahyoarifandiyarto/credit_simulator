package id.co.bcadigital;

import id.co.bcadigital.model.VehicleCondition;
import id.co.bcadigital.model.VehicleLoanSimulation;
import id.co.bcadigital.model.VehicleType;
import id.co.bcadigital.util.JsonParser;

public class JsonParserTest {
    
    public void runTests() {
        testValidJsonParsing();
        testJsonParsingWithWhitespace();
        testExtractJsonValue();
        testInvalidVehicleType();
        testInvalidVehicleCondition();
        testMissingFields();
        testEmptyJson();
        testNullJson();
        testInvalidNumberFormat();
        testNegativeValues();
        testBusinessRuleValidation();
        testRealWorldJsonFormat();
        testVehicleYearParsing();
    }
    
    private void testValidJsonParsing() {
        String json = "{\"vehicleType\":\"motor\",\"vehicleCondition\":\"baru\",\"vehicleYear\":2024," +
                     "\"totalLoanAmount\":50000000,\"loanTenure\":5,\"downPayment\":25000000}";
        
        VehicleLoanSimulation result = JsonParser.parseVehicleLoanSimulation(json);
        
        NewTestRunner.assertEquals("JsonParser should parse vehicleType correctly", 
                                    VehicleType.MOTOR, result.getVehicleType());
        NewTestRunner.assertEquals("JsonParser should parse vehicleCondition correctly", 
                                    VehicleCondition.BARU, result.getVehicleCondition());
        NewTestRunner.assertEquals("JsonParser should parse vehicleYears correctly", 
                                    2024, result.getVehicleYears());
        NewTestRunner.assertEquals("JsonParser should parse loanAmount correctly", 
                                    50000000L, result.getLoanAmount());
        NewTestRunner.assertEquals("JsonParser should parse tenorYears correctly", 
                                    5, result.getTenorYears());
        NewTestRunner.assertEquals("JsonParser should parse downPaymentAmount correctly", 
                                    25000000L, result.getDownPaymentAmount());
    }
    
    private void testJsonParsingWithWhitespace() {
        String json = "{\n  \"vehicleType\" : \"mobil\" ,\n  \"vehicleCondition\" : \"bekas\" ,\n" +
                     "  \"vehicleYear\" : 2015 ,\n  \"totalLoanAmount\" : 100000000 ,\n" +
                     "  \"loanTenure\" : 6 ,\n  \"downPayment\" : 30000000\n}";
        
        VehicleLoanSimulation result = JsonParser.parseVehicleLoanSimulation(json);
        
        NewTestRunner.assertEquals("JsonParser should handle whitespace in JSON", 
                                    VehicleType.MOBIL, result.getVehicleType());
        NewTestRunner.assertEquals("JsonParser should handle whitespace in JSON", 
                                    VehicleCondition.BEKAS, result.getVehicleCondition());
    }
    
    private void testExtractJsonValue() {
        String json = "{\"key1\":\"value1\",\"key2\":123,\"key3\":\"value with spaces\"}";
        
        String value1 = JsonParser.extractJsonValue(json, "key1");
        String value2 = JsonParser.extractJsonValue(json, "key2");
        String value3 = JsonParser.extractJsonValue(json, "key3");
        String nonExistent = JsonParser.extractJsonValue(json, "nonExistent");
        
        NewTestRunner.assertEquals("Should extract string value correctly", "value1", value1);
        NewTestRunner.assertEquals("Should extract numeric value correctly", "123", value2);
        NewTestRunner.assertEquals("Should extract value with spaces correctly", "value with spaces", value3);
        NewTestRunner.assertEquals("Should return empty string for non-existent key", "", nonExistent);
    }
    
    private void testInvalidVehicleType() {
        String json = "{\"vehicleType\":\"invalid\",\"vehicleCondition\":\"baru\",\"vehicleYear\":2024," +
                     "\"totalLoanAmount\":50000000,\"loanTenure\":5,\"downPayment\":25000000}";
        
        try {
            JsonParser.parseVehicleLoanSimulation(json);
            NewTestRunner.addResult("Should throw exception for invalid vehicle type", false, 
                                     "Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            NewTestRunner.assertTrue("Should throw exception for invalid vehicle type", 
                                      e.getMessage().contains("Invalid vehicle type"));
        }
    }
    
    private void testInvalidVehicleCondition() {
        String json = "{\"vehicleType\":\"motor\",\"vehicleCondition\":\"invalid\",\"vehicleYear\":2024," +
                     "\"totalLoanAmount\":50000000,\"loanTenure\":5,\"downPayment\":25000000}";
        
        try {
            JsonParser.parseVehicleLoanSimulation(json);
            NewTestRunner.addResult("Should throw exception for invalid vehicle condition", false, 
                                     "Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            NewTestRunner.assertTrue("Should throw exception for invalid vehicle condition", 
                                      e.getMessage().contains("Invalid vehicle condition"));
        }
    }
    
    private void testMissingFields() {
        String json = "{\"vehicleType\":\"motor\",\"vehicleCondition\":\"baru\"}";
        
        try {
            JsonParser.parseVehicleLoanSimulation(json);
            NewTestRunner.addResult("Should throw exception for missing fields", false, 
                                     "Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            NewTestRunner.assertTrue("Should throw exception for missing fields", 
                                      e.getMessage().contains("Required field missing"));
        }
    }
    
    private void testEmptyJson() {
        try {
            JsonParser.parseVehicleLoanSimulation("");
            NewTestRunner.addResult("Should throw exception for empty JSON", false, 
                                     "Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            NewTestRunner.assertTrue("Should throw exception for empty JSON", 
                                      e.getMessage().contains("cannot be null or empty"));
        }
    }
    
    private void testNullJson() {
        try {
            JsonParser.parseVehicleLoanSimulation(null);
            NewTestRunner.addResult("Should throw exception for null JSON", false, 
                                     "Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            NewTestRunner.assertTrue("Should throw exception for null JSON", 
                                      e.getMessage().contains("cannot be null or empty"));
        }
    }
    
    private void testInvalidNumberFormat() {
        String json = "{\"vehicleType\":\"motor\",\"vehicleCondition\":\"baru\",\"vehicleYear\":\"abc\"," +
                     "\"totalLoanAmount\":50000000,\"loanTenure\":5,\"downPayment\":25000000}";
        
        try {
            JsonParser.parseVehicleLoanSimulation(json);
            NewTestRunner.addResult("Should throw exception for invalid number format", false, 
                                     "Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            NewTestRunner.assertTrue("Should throw exception for invalid number format", 
                                      e.getMessage().contains("Invalid integer value"));
        }
    }
    
    private void testNegativeValues() {
        String json = "{\"vehicleType\":\"motor\",\"vehicleCondition\":\"baru\",\"vehicleYear\":-1," +
                     "\"totalLoanAmount\":50000000,\"loanTenure\":5,\"downPayment\":25000000}";
        
        try {
            JsonParser.parseVehicleLoanSimulation(json);
            NewTestRunner.addResult("Should throw exception for negative values", false, 
                                     "Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            NewTestRunner.assertTrue("Should throw exception for negative values", 
                                      e.getMessage().contains("cannot be negative"));
        }
    }
    
    private void testBusinessRuleValidation() {
        String json = "{\"vehicleType\":\"motor\",\"vehicleCondition\":\"baru\",\"vehicleYear\":2024," +
                     "\"totalLoanAmount\":50000000,\"loanTenure\":5,\"downPayment\":60000000}";
        
        try {
            JsonParser.parseVehicleLoanSimulation(json);
            NewTestRunner.addResult("Should throw exception when down payment > loan amount", false, 
                                     "Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            NewTestRunner.assertTrue("Should throw exception when down payment > loan amount", 
                                      e.getMessage().contains("Loan amount must be greater than down payment"));
        }
    }
    
    private void testRealWorldJsonFormat() {
        String json = "{\n" +
                     "\"vehicleType\": \"Mobil\",\n" +
                     "\"vehicleCondition\": \"Baru\",\n" +
                     "\"vehicleYear\": 2025,\n" +
                     "\"totalLoanAmount\": 1000000000,\n" +
                     "\"loanTenure\": 6,\n" +
                     "\"downPayment\": 500000000\n" +
                     "}";
        
        VehicleLoanSimulation result = JsonParser.parseVehicleLoanSimulation(json);
        
        NewTestRunner.assertEquals("Should parse real world JSON vehicleType correctly", 
                                    VehicleType.MOBIL, result.getVehicleType());
        NewTestRunner.assertEquals("Should parse real world JSON vehicleCondition correctly", 
                                    VehicleCondition.BARU, result.getVehicleCondition());
        NewTestRunner.assertEquals("Should parse real world JSON vehicleYear correctly", 
                                    2025, result.getVehicleYears());
        NewTestRunner.assertEquals("Should parse real world JSON totalLoanAmount correctly", 
                                    1000000000L, result.getLoanAmount());
        NewTestRunner.assertEquals("Should parse real world JSON loanTenure correctly", 
                                    6, result.getTenorYears());
        NewTestRunner.assertEquals("Should parse real world JSON downPayment correctly", 
                                    500000000L, result.getDownPaymentAmount());
    }
    
    private void testVehicleYearParsing() {
        String json = "{\n" +
                     "\"vehicleType\": \"Motor\",\n" +
                     "\"vehicleCondition\": \"Bekas\",\n" +
                     "\"vehicleYear\": 2020,\n" +
                     "\"totalLoanAmount\": 100000000,\n" +
                     "\"loanTenure\": 3,\n" +
                     "\"downPayment\": 30000000\n" +
                     "}";
        
        VehicleLoanSimulation result = JsonParser.parseVehicleLoanSimulation(json);
        
        NewTestRunner.assertEquals("Should parse vehicleYear as is", 
                                    2020, result.getVehicleYears());
        NewTestRunner.assertEquals("Should parse vehicle type correctly", 
                                    VehicleType.MOTOR, result.getVehicleType());
        NewTestRunner.assertEquals("Should parse vehicle condition correctly", 
                                    VehicleCondition.BEKAS, result.getVehicleCondition());
    }
}