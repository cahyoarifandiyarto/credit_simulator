package id.co.bcadigital.service;

import id.co.bcadigital.model.PaymentInfo;
import id.co.bcadigital.model.VehicleLoanSimulation;

import java.util.List;

public interface LoanCalculatorService {

    List<PaymentInfo> simulate(VehicleLoanSimulation vehicleLoanSimulation);

}
