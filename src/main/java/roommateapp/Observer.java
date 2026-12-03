package roommateapp;

// OBSERVER PATTERN: this is the "listener" interface
public interface Observer {
    void update(String message); // anyone who wants notifications has to implement this
}
