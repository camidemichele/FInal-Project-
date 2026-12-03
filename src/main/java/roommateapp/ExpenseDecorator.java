package roommateapp;

// DECORATOR PATTERN: base decorator, it IS an Expense and it HAS an Expense inside
public abstract class ExpenseDecorator implements Expense {

    protected final Expense expense; // the expense being wrapped

    public ExpenseDecorator(Expense expense) { // constructor takes whatever it's going to wrap
        this.expense = expense;
    }

    @Override
    public String getDescription() {
        return expense.getDescription(); // by default just pass it through
    }

    @Override
    public double getAmount() {
        return expense.getAmount(); // by default just pass it through
    }
}
