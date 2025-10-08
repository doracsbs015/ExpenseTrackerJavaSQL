package testingPackage;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import CustomException.AmountCantBeNegative;
import ExpenseTrackingPackage.Expense;

public class ExpenseTest {

    @Test
    public void testAmountCantBeNegativeException() {
        Exception exception = assertThrows(AmountCantBeNegative.class, () -> {
            Expense.addExpense(1, -50, "Test Description", 1);  // Negative amount to trigger exception
        });

        // Check if the exception message is as expected
        assertEquals("Amount cannot be negative.", exception.getMessage());
    }
}
