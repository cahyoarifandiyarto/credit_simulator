package id.co.bcadigital;

import id.co.bcadigital.service.ApiService;

public class ApiServiceTest {
    
    public void runTests() {
        testConstructorWithNullHttpClient();
        testApiExceptionCreation();
        testDefaultConstructor();
    }
    
    private void testDefaultConstructor() {
        ApiService apiService = new ApiService();
        
        NewTestRunner.assertNotNull("ApiService should be created with default constructor", apiService);
    }
    
    private void testConstructorWithNullHttpClient() {
        ApiService apiService = new ApiService(null);
        
        NewTestRunner.assertNotNull("ApiService should handle null HttpClient", apiService);
    }
    
    private void testApiExceptionCreation() {
        Exception cause = new RuntimeException("Test cause");
        ApiService.ApiException exception1 = new ApiService.ApiException("Test message", cause);
        ApiService.ApiException exception2 = new ApiService.ApiException("Test message");
        
        NewTestRunner.assertEquals("ApiException should store message correctly", 
                                    "Test message", exception1.getMessage());
        NewTestRunner.assertEquals("ApiException should store cause correctly", 
                                    cause, exception1.getCause());
        NewTestRunner.assertEquals("ApiException should store message correctly", 
                                    "Test message", exception2.getMessage());
        NewTestRunner.assertEquals("ApiException should have null cause when not provided", 
                                    null, exception2.getCause());
    }
}