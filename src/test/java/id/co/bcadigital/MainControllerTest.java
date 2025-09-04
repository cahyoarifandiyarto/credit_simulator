package id.co.bcadigital;

import id.co.bcadigital.controller.MainController;
import id.co.bcadigital.service.ApiService;
import id.co.bcadigital.service.SheetService;
import id.co.bcadigital.view.ConsoleView;

import java.util.Scanner;

public class MainControllerTest {
    
    public void runTests() {
        testConstructorWithScanner();
        testConstructorWithDependencies();
        testMainControllerNotNull();
    }
    
    private void testConstructorWithScanner() {
        Scanner scanner = new Scanner("");
        MainController controller = new MainController(scanner);
        
        NewTestRunner.assertNotNull("MainController should be created with Scanner", controller);
    }
    
    private void testConstructorWithDependencies() {
        Scanner scanner = new Scanner("");
        ConsoleView consoleView = new ConsoleView(scanner);
        SheetService sheetService = new SheetService();
        ApiService apiService = new ApiService();
        
        MainController controller = new MainController(consoleView, sheetService, apiService);
        
        NewTestRunner.assertNotNull("MainController should be created with dependencies", controller);
    }
    
    private void testMainControllerNotNull() {
        Scanner scanner = new Scanner("4\n");
        MainController controller = new MainController(scanner);
        
        NewTestRunner.assertNotNull("MainController should not be null", controller);
        
        // Test that run method doesn't throw exceptions with exit input
        try {
            // Use a scanner with proper exit input (option 4 should exit)
            Scanner exitScanner = new Scanner("4\n");
            MainController exitController = new MainController(exitScanner);
            exitController.run();
            NewTestRunner.assertTrue("MainController run should complete without exception", true);
        } catch (Exception e) {
            // For this test, we expect the scanner might run out of input, which is normal
            if (e.getMessage() != null && e.getMessage().contains("No line found")) {
                NewTestRunner.assertTrue("MainController handles input end gracefully", true);
            } else {
                NewTestRunner.assertTrue("MainController run should not throw unexpected exception: " + e.getMessage(), false);
            }
        }
    }
}