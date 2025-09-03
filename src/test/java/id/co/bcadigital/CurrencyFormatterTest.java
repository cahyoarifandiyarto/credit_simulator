package id.co.bcadigital;

import id.co.bcadigital.util.CurrencyFormatter;

public class CurrencyFormatterTest {
    
    public void runTests() {
        testCurrencyFormatting();
        testInterestRateFormatting();
        testPaymentInfoFormatting();
    }
    
    private void testCurrencyFormatting() {
        SimpleTestRunner.assertEquals("Format whole number", 
            "1,000,000.00", CurrencyFormatter.format(1000000.0));
        SimpleTestRunner.assertEquals("Format decimal number", 
            "1,234,567.89", CurrencyFormatter.format(1234567.89));
        SimpleTestRunner.assertEquals("Format small number", 
            "100.50", CurrencyFormatter.format(100.50));
        SimpleTestRunner.assertEquals("Format zero", 
            "0.00", CurrencyFormatter.format(0.0));
    }
    
    private void testInterestRateFormatting() {
        SimpleTestRunner.assertEquals("Format whole interest rate", 
            "8%", CurrencyFormatter.formatInterestRate(8.0));
        SimpleTestRunner.assertEquals("Format decimal interest rate", 
            "8.5%", CurrencyFormatter.formatInterestRate(8.5));
        SimpleTestRunner.assertEquals("Format precise decimal rate", 
            "9.1%", CurrencyFormatter.formatInterestRate(9.1));
    }
    
    private void testPaymentInfoFormatting() {
        String expected = "Tahun 1 : Rp. 1,000,000.00/bln , Suku Bunga : 8%";
        String actual = CurrencyFormatter.formatPaymentInfo(1, 1000000.0, 8.0);
        SimpleTestRunner.assertEquals("Format payment info with whole rate", expected, actual);
        
        String expectedDecimal = "Tahun 2 : Rp. 1,234,567.89/bln , Suku Bunga : 8.5%";
        String actualDecimal = CurrencyFormatter.formatPaymentInfo(2, 1234567.89, 8.5);
        SimpleTestRunner.assertEquals("Format payment info with decimal rate", expectedDecimal, actualDecimal);
    }
}