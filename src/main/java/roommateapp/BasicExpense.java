package roommateapp;

// decorator pattern, here is the plain expense, the one that gets wrapped by decorators
public class BasicExpense implements Expense {

    private final String description;
    private final double amount;

    public BasicExpense(String description, double amount) { // constructor
        this.description = description;
        this.amount = amount;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public double getAmount() {
        return amount;
    }
}
