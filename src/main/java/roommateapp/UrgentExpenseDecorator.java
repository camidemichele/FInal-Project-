package roommateapp;

// DECORATOR PATTERN: adds the "urgent" label
public class UrgentExpenseDecorator extends ExpenseDecorator {

    public UrgentExpenseDecorator(Expense expense) { // constructor
        super(expense); // wraps whatever expense we give it
    }

    @Override
    public String getDescription() {
        return "URGENT: " + super.getDescription(); // puts URGENT in front of the description
    }
}
