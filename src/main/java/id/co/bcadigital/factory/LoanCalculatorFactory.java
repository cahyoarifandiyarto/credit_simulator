package id.co.bcadigital.factory;

import id.co.bcadigital.model.VehicleType;
import id.co.bcadigital.service.CarLoanCalculatorServiceImpl;
import id.co.bcadigital.service.LoanCalculatorService;
import id.co.bcadigital.service.MotorCycleLoanCalculatorServiceImpl;

public class LoanCalculatorFactory {

    public static LoanCalculatorService create(VehicleType vehicleType) {
        return switch (vehicleType) {
            case MOBIL -> new CarLoanCalculatorServiceImpl();
            case MOTOR -> new MotorCycleLoanCalculatorServiceImpl();
        };
    }

}
