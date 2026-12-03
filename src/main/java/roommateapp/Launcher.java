package roommateapp;

// this class only exists so the green "run" button works in IntelliJ
// (JavaFX complains if the main class extends Application, so we start from here instead)
public class Launcher {

    public static void main(String[] args) {
        MainApp.main(args); // just calls the real app
    }
}
