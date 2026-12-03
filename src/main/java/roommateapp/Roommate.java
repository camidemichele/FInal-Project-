package roommateapp;

import java.util.ArrayList;
import java.util.List;

// a roommate is also an Observer, so they get every notification the app sends
public class Roommate implements Observer {

    private final String name; // name never changes after creating
    private int choresDone; // chores finished, counting all the weeks
    private int choresAssigned; // chores they had, counting all the weeks
    private final List<String> notifications; // every message this roommate received

    public Roommate(String name) { // constructor: makes a new roommate
        this.name = name;
        this.notifications = new ArrayList<>(); // starts with no messages (and no rating yet)
    }

    public String getName() {
        return name;
    }

    public boolean hasRating() { // false until the first week ends
        return choresAssigned > 0;
    }

    public double getStars() { // rating from 0 to 5
        if (choresAssigned == 0) {
            return 0; // no rating yet
        }

        return 5.0 * choresDone / choresAssigned; // 5.0 so it's decimal math (4 of 5 chores = 4.0 stars, 1 of 2 = 2.5)
    }

    public void addWeek(int done, int assigned) { // called when a week ends
        choresDone += done;
        choresAssigned += assigned;
    }

    public List<String> getNotifications() {
        return notifications;
    }

    @Override
    public void update(String message) { // called by NotificationCenter whenever something happens
        notifications.add(message); // just save the message
    }
}
