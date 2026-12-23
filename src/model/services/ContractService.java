package model.services;

import model.entities.Contract;
import model.entities.Installment;
import model.interfaces.OnlinePaymentService;

import java.time.LocalDate;

public class ContractService {
    public void processContract(Contract contract, int months, OnlinePaymentService onlinePaymentServices) {

        if(months <= 0){
            throw new IllegalArgumentException("Number of installments must be greater than zero");
        }

        double installmentAmount = contract.getTotalValue() / months;

        //percorre os meses
        for (int i = 1; i <= months; i++) {
            LocalDate date = contract.getDate().plusMonths(i);
            //faz os cálculos dos juros e taxas.
            double paymentAmount = onlinePaymentServices.interest(installmentAmount, i);
            double valueInstallment = onlinePaymentServices.paymentFee(paymentAmount);
            //adiciona na parcela e na lista de parcela do contrato
            Installment installment = new Installment(date, valueInstallment);
            contract.addListOfInstallment(installment);
        }
    }
}
