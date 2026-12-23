package model.services;

import model.interfaces.OnlinePaymentService;

public class PaypalServices implements OnlinePaymentService {

    //calculo dos juros
    @Override
    public double interest(double amount, int months) {
        return amount + (amount * 0.01 * months);
    }
    //calculo da taxa
    @Override
    public double paymentFee(double amount) {
        return amount + (amount * 0.02);
    }
}
