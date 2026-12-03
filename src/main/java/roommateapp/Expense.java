package roommateapp;

// DECORATOR PATTERN: the "component" interface, everything that is an expense has these two
public interface Expense {
    String getDescription(); // what the expense is

    double getAmount(); // how much it costs
}
