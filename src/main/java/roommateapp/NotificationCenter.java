package roommateapp;

import java.util.ArrayList;
import java.util.List;

// OBSERVER PATTERN: this is the "subject", the one that shouts messages to everybody listening
public class NotificationCenter {

    private final List<Observer> observers = new ArrayList<>(); // everybody who signed up to hear stuff

    public void addObserver(Observer observer) { // sign up to get notifications
        observers.add(observer);
    }

    public void removeObserver(Observer observer) { // unsubscribe (not really used in the app but it's part of the pattern)
        observers.remove(observer);
    }

    public void notifyObservers(String message) { // send the message to every single observer
        for (Observer observer : observers) {
            observer.update(message); // each one decides what to do with it
        }
    }
}
