package produit.circuitbreaker;

public class UserMicroService {

    private boolean up;

    public boolean isUp() {
        return up;
    }

    public void setUp(boolean up) {
        this.up = up;
    }

    public String execute() {
        if (up) {
            return "Réponse OK";
        } else {
            throw new RuntimeException();
        }
    }
}
