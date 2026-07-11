package concertbooking;

public class PaymentGatewayService implements PaymentService{
    @Override
    public boolean process(double amount) {
        System.out.println("Processing payment of: "+amount);
        return true;
    }
}
