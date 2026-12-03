package roommateapp;

// FACTORY PATTERN: this is the abstract "product", every chore type extends it
public abstract class Chore {

    private final String name; // chore name, never changes
    private String assignedRoommate; // name of who has to do it
    private boolean completed; // done or not

    protected Chore(String name) { // protected so only the subclasses can use it
        this.name = name;
        this.completed = false; // starts as not completed
    }

    // each chore type has to fill these in with its own rules
    public abstract String getTypeLabel(); // text like "Daily"

    public abstract boolean isRotatable(); // can it move to another roommate when the week ends?

    public String getName() {
        return name;
    }

    public String getAssignedRoommate() {
        return assignedRoommate;
    }

    public void setAssignedRoommate(String assignedRoommate) {
        this.assignedRoommate = assignedRoommate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    @Override
    public String toString() { // this is the text that shows in the chore list on screen
        String status = completed ? "Completed" : "Not completed";

        return "[" + getTypeLabel() + "] " + name + " | "
                + assignedRoommate + " | " + status;
    }
}
