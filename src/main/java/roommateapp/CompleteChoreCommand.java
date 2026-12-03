package roommateapp;

// COMMAND PATTERN: the "mark chore as completed" action
public class CompleteChoreCommand implements Command {

    private final Chore chore; // chore to complete
    private final ChoreManager choreManager; // receiver that does the real work

    public CompleteChoreCommand(Chore chore, ChoreManager choreManager) { // constructor
        this.chore = chore;
        this.choreManager = choreManager;
    }

    @Override
    public void execute() {
        choreManager.completeChore(chore); // passes the job to ChoreManager
    }
}
