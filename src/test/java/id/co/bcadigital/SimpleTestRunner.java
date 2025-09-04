package id.co.bcadigital;

import java.util.ArrayList;
import java.util.List;

public class SimpleTestRunner {
    
    private static final List<TestResult> results = new ArrayList<>();
    
    public static void main(String[] args) {
        System.out.println("========== Running Tests ==========");
        
        runValidationUtilTests();
        runCurrencyFormatterTests();
        runLoanCalculatorTests();
        runVehicleModelTests();
        runJsonParserTests();
        runApiServiceTests();
        runMainControllerTests();
        
        printTestResults();
    }
    
    private static void runValidationUtilTests() {
        new ValidationUtilTest().runTests();
    }
    
    private static void runCurrencyFormatterTests() {
        new CurrencyFormatterTest().runTests();
    }
    
    private static void runLoanCalculatorTests() {
        new LoanCalculatorTest().runTests();
    }
    
    private static void runVehicleModelTests() {
        new VehicleModelTest().runTests();
    }
    
    private static void runJsonParserTests() {
        try {
            new JsonParserTest().runTests();
        } catch (Exception e) {
            System.out.println("Error running JsonParserTest: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void runApiServiceTests() {
        try {
            new ApiServiceTest().runTests();
        } catch (Exception e) {
            System.out.println("Error running ApiServiceTest: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void runMainControllerTests() {
        try {
            new MainControllerTest().runTests();
        } catch (Exception e) {
            System.out.println("Error running MainControllerTest: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void printTestResults() {
        System.out.println("\n========== Test Results ==========");
        int passed = 0;
        int failed = 0;
        
        for (TestResult result : results) {
            String status = result.passed ? "PASS" : "FAIL";
            System.out.printf("%-50s [%s]%n", result.testName, status);
            if (!result.passed && result.errorMessage != null) {
                System.out.println("  Error: " + result.errorMessage);
            }
            if (result.passed) passed++;
            else failed++;
        }
        
        System.out.println("==================================");
        System.out.printf("Total: %d, Passed: %d, Failed: %d%n", results.size(), passed, failed);
        
        if (failed > 0) {
            System.exit(1);
        }
    }
    
    public static void addResult(String testName, boolean passed, String errorMessage) {
        results.add(new TestResult(testName, passed, errorMessage));
    }
    
    public static void assertTrue(String testName, boolean condition) {
        addResult(testName, condition, condition ? null : "Expected true but was false");
    }
    
    public static void assertFalse(String testName, boolean condition) {
        addResult(testName, !condition, !condition ? null : "Expected false but was true");
    }
    
    public static void assertEquals(String testName, Object expected, Object actual) {
        boolean equal = (expected == null && actual == null) || 
                       (expected != null && expected.equals(actual));
        String errorMessage = equal ? null : 
            String.format("Expected <%s> but was <%s>", expected, actual);
        addResult(testName, equal, errorMessage);
    }
    
    public static void assertNotNull(String testName, Object object) {
        addResult(testName, object != null, object != null ? null : "Expected non-null value");
    }
    
    static class TestResult {
        final String testName;
        final boolean passed;
        final String errorMessage;
        
        TestResult(String testName, boolean passed, String errorMessage) {
            this.testName = testName;
            this.passed = passed;
            this.errorMessage = errorMessage;
        }
    }
}