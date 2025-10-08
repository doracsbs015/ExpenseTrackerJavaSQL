package CustomException;

public class NegativeAmountException extends Exception {
	    public NegativeAmountException(String message) {
	        super(message);
	    }
	}

	public class Main {
	    public static void checkAmount(int amount) throws NegativeAmountException {
	        if (amount < 0) {
	            throw new NegativeAmountException("Amount can't be negative!");
	        }
	    }

	    public static void main(String[] args) {
	        try {
	            checkAmount(-50); // Throws exception
	        } catch (NegativeAmountException e) {
	            System.out.println("Caught: " + e.getMessage());
	        }
	    }
	}
