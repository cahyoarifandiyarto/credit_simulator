package id.co.bcadigital;

public class TestJsonParser {
    public static void main(String[] args) {
        System.out.println("Testing JsonParser directly...");
        try {
            new JsonParserTest().runTests();
            System.out.println("JsonParser tests completed");
        } catch (Exception e) {
            System.out.println("Error running JsonParser tests: " + e.getMessage());
            e.printStackTrace();
        }
    }
}