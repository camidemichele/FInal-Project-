package roommateapp;

// FACTORY PATTERN: concrete product #1
public class DailyChore extends Chore {

    public DailyChore(String name) {
        super(name); // send the name up to Chore
    }

    @Override
    public String getTypeLabel() {
        return "Daily";
    }

    @Override
    public boolean isRotatable() {
        return true; // can be rotated between roommates
    }
}
