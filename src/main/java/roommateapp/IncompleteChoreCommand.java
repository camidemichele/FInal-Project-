package roommateapp;

// the "undo completed" action is marked chore as incomplete
public class IncompleteChoreCommand implements Command {

    private final Chore chore; // chore to unmark
    private final ChoreManager choreManager; // receiver

    public IncompleteChoreCommand(Chore chore, ChoreManager choreManager) { // constructor
        this.chore = chore;
        this.choreManager = choreManager;
    }

    @Override
    public void execute() {
        choreManager.markIncomplete(chore); // ChoreManager does the real work
    }
}
