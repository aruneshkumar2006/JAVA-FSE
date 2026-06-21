interface PaymentProcessor{
    void processPayment(double amount);
}
class PaypalGateway{
    public void sendPayment(double amount){
        System.out.println("Paypal amount:"+amount);
    }
}
class RazorpayGateway{
    public void makeTransaction(double amount){
        System.out.println("razorpay amount:"+amount);
    }
}
class PaypalAdapter implements PaymentProcessor{
    private PaypalGateway paypalGateway;

    public PaypalAdapter(PaypalGateway paypalGateway){
        this.paypalGateway = paypalGateway;
    }
    @Override
    public void processPayment(double amount){
        paypalGateway.sendPayment(amount);
    }
}
class RazorpayAdapter implements PaymentProcessor{
    private RazorpayGateway razorpayGateway;

    public RazorpayAdapter(RazorpayGateway razorpayGateway){
        this.razorpayGateway = razorpayGateway;
    }
    @Override
    public void processPayment(double amount){
        razorpayGateway.makeTransaction(amount);
    }
}

public class AdapterPatternExample{
    public static void main(String[] args) {
        PaymentProcessor paypal = new PaypalAdapter(new PaypalGateway());
        PaymentProcessor razorpay = new RazorpayAdapter(new RazorpayGateway());

        System.out.println("Using Paypal:");
        paypal.processPayment(10000);

        System.out.println();

        System.out.println("Using razorpay:");
        razorpay.processPayment(9000);
    }
}