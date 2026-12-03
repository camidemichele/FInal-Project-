package roommateapp;

// factory pattern concrete product
public class WeeklyChore extends Chore {

    public WeeklyChore(String name) {
        super(name); // send the name up to Chore
    }

    @Override
    public String getTypeLabel() {
        return "Weekly";
    }

    @Override
    public boolean isRotatable() {
        return true; // can be rotated between roommates
    }
}
