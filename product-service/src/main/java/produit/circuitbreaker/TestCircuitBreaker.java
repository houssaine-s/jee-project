package produit.circuitbreaker;

public class TestCircuitBreaker {
    public static void main(String[] args) throws InterruptedException {

        UserMicroService userMicroService = new UserMicroService();
        userMicroService.setUp(false);
        CircuitBreaker circuitBreaker = new CircuitBreaker();
        for (int request = 0; request < 10; request++) {
            String response = circuitBreaker.call(userMicroService);
            if(request==5) {
                Thread.sleep(7000);
                userMicroService.setUp(true);
            }
            System.out.println(response);
        }

    }
}