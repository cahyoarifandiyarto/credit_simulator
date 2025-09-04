package id.co.bcadigital;

public class DebugTestRunner {
    public static void main(String[] args) {
        System.out.println("========== Debug Test Runner ==========");
        
        try {
            System.out.println("Running JsonParserTest...");
            new JsonParserTest().runTests();
            System.out.println("JsonParserTest completed");
        } catch (Exception e) {
            System.out.println("Error in JsonParserTest: " + e.getMessage());
            e.printStackTrace();
        }
        
        try {
            System.out.println("Running ApiServiceTest...");
            new ApiServiceTest().runTests();
            System.out.println("ApiServiceTest completed");
        } catch (Exception e) {
            System.out.println("Error in ApiServiceTest: " + e.getMessage());
            e.printStackTrace();
        }
        
        try {
            System.out.println("Running MainControllerTest...");
            new MainControllerTest().runTests();
            System.out.println("MainControllerTest completed");
        } catch (Exception e) {
            System.out.println("Error in MainControllerTest: " + e.getMessage());
            e.printStackTrace();
        }
    }
}