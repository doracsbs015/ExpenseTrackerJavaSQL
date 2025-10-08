package CustomException;


public class AmountCantBeNegative extends Exception {

    public AmountCantBeNegative(String message) {
        super(message); 
    }
}
