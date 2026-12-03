package roommateapp;

import java.util.ArrayList;
import java.util.List;

// the brain of the chores: this is the "receiver" the commands talk to
// and it's also the one that publishes notifications (Observer pattern)
public class ChoreManager {

    private final List<Chore> chores = new ArrayList<>(); // all the chores in the house
    private final List<Roommate> roommates; // the roommates (same list as RoommateManager has)
    private final NotificationCenter notifications; // used to announce stuff

    private int nextRoommateIndex = 0; // remembers who is next when we rotate chores

    public ChoreManager(List<Roommate> roommates,
                        NotificationCenter notifications) { // constructor gets the roommates and the notification center
        this.roommates = roommates;
        this.notifications = notifications;
    }

    public void addChore(Chore chore, String roommateName) { // called by AssignChoreCommand
        chore.setAssignedRoommate(roommateName); // give the chore to that person
        chores.add(chore); // save it in the list

        notifications.notifyObservers(
                chore.getName() + " was assigned to " + roommateName + "."); // tell everyone
    }

    public void completeChore(Chore chore) { // called by CompleteChoreCommand
        if (!chore.isCompleted()) { // only if it wasn't done already
            chore.setCompleted(true);

            notifications.notifyObservers(
                    chore.getName() + " was marked as completed."); // tell everyone
        }
    }

    public void markIncomplete(Chore chore) { // called by IncompleteChoreCommand
        if (chore.isCompleted()) { // only if it was actually completed
            chore.setCompleted(false);

            notifications.notifyObservers(
                    chore.getName() + " was marked as incomplete."); // tell everyone
        }
    }

    public void removeChore(Chore chore) { // called by DeleteChoreCommand
        if (chores.remove(chore)) { // remove() says true if the chore was really in the list
            notifications.notifyObservers(
                    chore.getName() + " was deleted."); // tell everyone
        }
    }

    public void endWeek() { // rates everybody, then rotates the chores for the new week
        if (roommates.isEmpty() || chores.isEmpty()) {
            return; // nothing to rate or rotate so just leave
        }

        for (Roommate roommate : roommates) { // STEP 1: rate each roommate
            int assigned = 0; // how many chores they had this week
            int done = 0; // how many they finished

            for (Chore chore : chores) {
                if (roommate.getName().equals(chore.getAssignedRoommate())) { // is this chore theirs?
                    assigned++;

                    if (chore.isCompleted()) {
                        done++;
                    }
                }
            }

            if (assigned > 0) { // skip roommates who had no chores (can't rate nothing)
                roommate.addWeek(done, assigned); // saves the week into their rating

                notifications.notifyObservers(
                        roommate.getName() + " finished " + done + " of " + assigned
                                + " chores. Rating: "
                                + String.format("%.1f", roommate.getStars()) + " / 5"); // tell everyone
            }
        }

        chores.removeIf(chore -> !chore.isRotatable() && chore.isCompleted()); // STEP 2: finished one-time chores are gone for good

        for (Chore chore : chores) { // STEP 3: rotate the rest and start a fresh week
            if (chore.isRotatable()) { // one-time chores stay with the same person
                String nextName =
                        roommates.get(nextRoommateIndex).getName(); // name of the next roommate in line

                chore.setAssignedRoommate(nextName);

                nextRoommateIndex =
                        (nextRoommateIndex + 1) % roommates.size(); // % makes it loop back to the first roommate
            }

            chore.setCompleted(false); // new week so everything is not done again
        }

        notifications.notifyObservers("The week ended and the chores have been rotated."); // tell everyone
    }

    public List<Chore> getChores() {
        return chores;
    }
}
