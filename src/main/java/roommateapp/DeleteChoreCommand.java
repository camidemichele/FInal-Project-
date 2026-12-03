package roommateapp;

// COMMAND PATTERN: the "delete a chore" action packed into an object
public class DeleteChoreCommand implements Command {

    private final Chore chore; // chore to delete
    private final ChoreManager choreManager; // receiver that does the real work

    public DeleteChoreCommand(Chore chore, ChoreManager choreManager) { // constructor
        this.chore = chore;
        this.choreManager = choreManager;
    }

    @Override
    public void execute() {
        choreManager.removeChore(chore); // passes the job to ChoreManager
    }
}
