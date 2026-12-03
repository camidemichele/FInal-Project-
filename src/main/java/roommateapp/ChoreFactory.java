package roommateapp;

// FACTORY PATTERN: builds the right type of chore so nobody else has to use "new DailyChore" etc
public class ChoreFactory {

    public static Chore createChore(String name, String type) { // static so we can call it without making a factory object
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Chore name cannot be empty."); // no empty names allowed
        }

        String cleanName = name.trim(); // remove extra spaces

        if (type.equals("Daily")) { // look at the type text and build the matching chore
            return new DailyChore(cleanName);
        } else if (type.equals("Weekly")) {
            return new WeeklyChore(cleanName);
        } else if (type.equals("One-time")) {
            return new OneTimeChore(cleanName);
        } else {
            throw new IllegalArgumentException("Unknown chore type: " + type); // should never happen
        }
    }
}
