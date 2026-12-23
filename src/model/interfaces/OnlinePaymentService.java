package model.interfaces;

public interface OnlinePaymentService {

    //juros
    public double interest(double amount, int months);

    //taxa de pagamento
    public double paymentFee(double amount);

}
