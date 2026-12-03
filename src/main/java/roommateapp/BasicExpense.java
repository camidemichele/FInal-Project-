package roommateapp;

// DECORATOR PATTERN: the plain expense, the one that gets wrapped by decorators
public class BasicExpense implements Expense {

    private final String description; // e.g. "Wifi"
    private final double amount; // e.g. 60.0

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
