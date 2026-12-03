package roommateapp;

// here is the command pattern the "assign a chore" action packed into an object
public class AssignChoreCommand implements Command {

    private final ChoreManager choreManager; // the one who really does the work (the receiver)
    private final Chore chore; // which chore to assign
    private final String roommateName; // who gets it

    public AssignChoreCommand(ChoreManager choreManager,
                              Chore chore, String roommateName) { // constructor saves everything the command needs
        this.choreManager = choreManager;
        this.chore = chore;
        this.roommateName = roommateName;
    }

    @Override
    public void execute() {
        choreManager.addChore(chore, roommateName); // command itself does nothing, just tells ChoreManager to do it
    }
}
