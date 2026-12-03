package roommateapp;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

// the start of the app: welcome screen -> how many roommates -> names -> dashboard
// it also builds all the objects and connects them together
public class MainApp extends Application {

    private Stage stage; // the window

    @Override
    public void start(Stage stage) { // JavaFX calls this when the app opens
        this.stage = stage;
        showWelcomeScreen(); // first screen
    }

    private void showWelcomeScreen() {
        Label title = new Label("Welcome to the Roommate App!");
        title.setStyle("-fx-font-size: 25px; -fx-font-weight: bold;"); // makes the text big and bold

        Button startButton = new Button("Let's start!");
        startButton.setOnAction(e -> showRoommateCountScreen()); // click -> go to next screen

        VBox layout = new VBox(25, title, startButton); // VBox stacks things vertically, 25 = space between them
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));

        showScene(layout, "Roommate Agreement", 650, 420);
    }

    private void showRoommateCountScreen() {
        Label title = new Label("How many roommates are living together?");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        ToggleGroup group = new ToggleGroup(); // makes the radio buttons work together (only one can be picked)

        RadioButton two = new RadioButton("2 roommates");
        RadioButton three = new RadioButton("3 roommates");
        RadioButton four = new RadioButton("4 roommates");

        two.setToggleGroup(group);
        three.setToggleGroup(group);
        four.setToggleGroup(group);

        Button continueButton = new Button("Continue");
        continueButton.setDisable(true); // disabled until they pick one

        group.selectedToggleProperty().addListener((obs, oldValue, newValue) ->
                continueButton.setDisable(newValue == null)); // when something is picked, enable the button

        continueButton.setOnAction(e -> {
            RadioButton selected = (RadioButton) group.getSelectedToggle();
            int count = Integer.parseInt(selected.getText().substring(0, 1)); // takes the first character ("2", "3" or "4") and turns it into a number
            showNameEntryScreen(count);
        });

        VBox layout = new VBox(18, title, two, three, four, continueButton);
        layout.setAlignment(Pos.CENTER_LEFT);
        layout.setPadding(new Insets(35));

        showScene(layout, "Roommate Setup", 650, 420);
    }

    private void showNameEntryScreen(int roommateCount) {
        Label title = new Label("Enter everyone's names");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        List<TextField> nameFields = new ArrayList<>(); // keeps all the name boxes so we can read them later

        VBox layout = new VBox(12);
        layout.setPadding(new Insets(30));
        layout.getChildren().add(title);

        for (int i = 1; i <= roommateCount; i++) { // one text box per roommate
            TextField nameField = new TextField();
            nameField.setPromptText("Roommate " + i + " name");
            nameFields.add(nameField);
            layout.getChildren().add(nameField);
        }

        Label error = new Label();
        error.setStyle("-fx-text-fill: red;"); // red text for the error message

        Button continueButton = new Button("Create household");

        continueButton.setOnAction(e -> {
            List<String> names = new ArrayList<>();

            for (TextField field : nameFields) {
                String name = field.getText().trim();

                if (name.isEmpty()) {
                    error.setText("Please enter a name for every roommate."); // blank name -> show error
                    return; // stop here
                }

                names.add(name);
            }

            RoommateManager roommateManager = new RoommateManager(); // keeps the roommates
            NotificationCenter notifications = new NotificationCenter(); // the Observer pattern subject

            for (String name : names) {
                Roommate roommate = new Roommate(name);
                roommateManager.addRoommate(roommate);
                notifications.addObserver(roommate); // every roommate subscribes to notifications
            }

            ChoreManager choreManager =
                    new ChoreManager(roommateManager.getRoommates(), notifications); // gets the same roommate list + the notification center

            DashboardScreen dashboard =
                    new DashboardScreen(stage, roommateManager, choreManager, notifications); // hands everything to the main screen

            dashboard.show(); // open the dashboard
        });

        layout.getChildren().addAll(error, continueButton);

        ScrollPane scrollPane = new ScrollPane(layout); // scroll in case 4 names don't fit
        scrollPane.setFitToWidth(true);

        showScene(scrollPane, "Roommate Names", 650, 500);
    }

    private void showScene(javafx.scene.Parent root, String title,
                           int width, int height) { // helper so we don't repeat the same 4 lines every screen
        Theme.apply(root); // pastel pink time
        Scene scene = new Scene(root, width, height);
        stage.setTitle(title);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        System.setProperty("prism.lcdtext", "false"); // turns off the blurry colored text smoothing so letters look sharp
        launch(args); // starts JavaFX
    }
}
