package roommateapp;

// command pattern, every action in the app is wrapped in an object that has execute()
public interface Command {
    void execute(); // do the action
}
