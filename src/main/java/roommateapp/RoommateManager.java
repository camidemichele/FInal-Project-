package roommateapp;

import java.util.ArrayList;
import java.util.List;

// just keeps the list of roommates, nothing fancy
public class RoommateManager {

    private final List<Roommate> roommates = new ArrayList<>(); // everyone who lives in the house

    public void addRoommate(Roommate roommate) { // add a new roommate to the list
        roommates.add(roommate);
    }

    public List<Roommate> getRoommates() {
        return roommates;
    }

    public Roommate findRoommate(String name) { // search a roommate by name
        for (Roommate roommate : roommates) {
            if (roommate.getName().equals(name)) {
                return roommate;
            }
        }

        return null; // not found
    }
}
