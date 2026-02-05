package produit.circuitbreaker;

public class CircuitBreaker {

    enum State {CLOSED, OPEN, HALF_OPEN}
    State state= State.CLOSED;
    final static int FAILURE_MAX = 3;
    int countFailure;
    final static long TIME_IN_OPEN_STATE = 5000;
    long stateOpenTime;

    public String call(UserMicroService userMicroService) {
        switch (state){
            case CLOSED:{
                try{
                    return userMicroService.execute();
                }catch (Exception e){
                    countFailure++;
                    if(countFailure>FAILURE_MAX){
                        tripBreaker();
                    }
                }
                break;
            }
            case OPEN:{
                if(System.currentTimeMillis()-stateOpenTime>TIME_IN_OPEN_STATE){
                    state = State.HALF_OPEN;
                }
                break;
            }
            case HALF_OPEN:{
                try {
                    String response =  userMicroService.execute();
                    restBreaker();
                    return response;
                }catch (Exception e){
                    tripBreaker();
                }
                break;
            }
        }
        return state.name();
    }

    private void tripBreaker() {
        state = State.OPEN;
        stateOpenTime=System.currentTimeMillis();
    }
    private void restBreaker() {
        state = State.CLOSED;
    }
}

