package roommateapp;

// DECORATOR PATTERN: adds the "split between roommates" feature
public class SplitExpenseDecorator extends ExpenseDecorator {

    private final int roommateCount; // how many people are splitting it

    public SplitExpenseDecorator(Expense expense, int roommateCount) { // constructor
        super(expense); // send the wrapped expense up to ExpenseDecorator
        this.roommateCount = roommateCount;
    }

    public double getAmountPerRoommate() { // new feature the plain expense doesn't have
        return getAmount() / roommateCount; // total divided by number of people
    }

    public int getRoommateCount() {
        return roommateCount;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " (split between "
                + roommateCount + " roommates)"; // adds the split text at the end
    }
}
