package roommateapp;

// FACTORY PATTERN: concrete product #3
public class OneTimeChore extends Chore {

    public OneTimeChore(String name) {
        super(name); // send the name up to Chore
    }

    @Override
    public String getTypeLabel() {
        return "One-time";
    }

    // one-time chores stay with whoever they were given to
    @Override
    public boolean isRotatable() {
        return false; // endWeek() doesn't rotate these (and removes them once they're done)
    }
}
