package roommateapp;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

// the main screen. it's the "invoker" of the commands: buttons create commands and run them
// it also listens to notifications (Observer) and uses decorators for expenses
public class DashboardScreen {

    private final Stage stage; // the window
    private final RoommateManager roommateManager;
    private final ChoreManager choreManager;
    private final NotificationCenter notifications;

    private final ObservableList<String> choreDisplay =
            FXCollections.observableArrayList(); // list the chore ListView shows (updates the screen automatically)

    private final ObservableList<String> notificationDisplay =
            FXCollections.observableArrayList(); // list the notifications ListView shows

    private ListView<String> choreList; // the box on screen with all chores
    private Label roommateInfo; // the text with each roommate's stars

    public DashboardScreen(Stage stage, RoommateManager roommateManager,
                           ChoreManager choreManager,
                           NotificationCenter notifications) { // constructor, receives everything from MainApp
        this.stage = stage;
        this.roommateManager = roommateManager;
        this.choreManager = choreManager;
        this.notifications = notifications;
    }

    public void show() {
        notifications.addObserver(message -> notificationDisplay.add(message)); // lambda Observer: every notification also gets added to the screen list

        Label title = new Label("Roommate Dashboard");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        VBox choreSection = createChoreSection(); // each section is built in its own method
        VBox roommateSection = createRoommateSection();
        VBox expenseSection = createExpenseSection();

        Label notificationTitle = new Label("Notifications");

        ListView<String> notificationList =
                new ListView<>(notificationDisplay); // connected to the observable list

        notificationList.setPrefHeight(130);

        VBox notificationSection =
                new VBox(8, notificationTitle, notificationList);

        VBox root = new VBox(18, title, choreSection, roommateSection,
                expenseSection, notificationSection); // stacks all the sections

        root.setPadding(new Insets(22));

        ScrollPane scrollPane = new ScrollPane(root); // scroll because the screen is long
        scrollPane.setFitToWidth(true);

        Theme.apply(scrollPane); // pastel pink time
        Scene scene = new Scene(scrollPane, 720, 850);

        stage.setTitle("Roommate Agreement - Dashboard");
        stage.setScene(scene);
        stage.show();

        updateChores(); // fill the lists the first time
        updateRoommateInfo();
    }

    private VBox createChoreSection() {
        Label sectionTitle = new Label("Chore Management");
        sectionTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TextField choreInput = new TextField(); // where you type the chore name
        choreInput.setPromptText("Enter chore name");

        ComboBox<String> roommateChoice = new ComboBox<>(); // dropdown of roommate names

        for (Roommate roommate : roommateManager.getRoommates()) {
            roommateChoice.getItems().add(roommate.getName()); // fill the dropdown
        }

        roommateChoice.setPromptText("Choose roommate");

        ComboBox<String> typeChoice = new ComboBox<>(); // dropdown for Daily / Weekly / One-time
        typeChoice.getItems().addAll("Daily", "Weekly", "One-time");
        typeChoice.setValue("Daily"); // Daily is picked by default

        Button addChore = new Button("Add Chore");
        Button completeChore = new Button("Complete Selected");
        Button incompleteChore = new Button("Mark Incomplete");
        Button deleteChore = new Button("Delete Selected");
        Button rotateChores = new Button("End Week (rate + rotate)");

        choreList = new ListView<>(choreDisplay);
        choreList.setPrefHeight(150);

        addChore.setOnAction(e -> { // what happens when you click "Add Chore"
            String name = choreInput.getText().trim();
            String roommateName = roommateChoice.getValue();

            if (name.isEmpty() || roommateName == null) {
                showMessage("Enter a chore and choose a roommate."); // missing info -> popup
                return;
            }

            Chore chore = ChoreFactory.createChore(name, typeChoice.getValue()); // FACTORY: builds the right chore type

            new AssignChoreCommand(choreManager, chore, roommateName).execute(); // COMMAND: create it and run it right away

            choreInput.clear();
            updateChores(); // refresh the screen
            updateRoommateInfo();
        });

        completeChore.setOnAction(e -> { // click "Complete Selected"
            Chore selected = getSelectedChore();

            if (selected == null) {
                showMessage("Select a chore first.");
                return;
            }

            new CompleteChoreCommand(selected, choreManager).execute(); // COMMAND

            updateChores();
            updateRoommateInfo();
        });

        incompleteChore.setOnAction(e -> { // click "Mark Incomplete"
            Chore selected = getSelectedChore();

            if (selected == null) {
                showMessage("Select a chore first.");
                return;
            }

            new IncompleteChoreCommand(selected, choreManager).execute(); // COMMAND

            updateChores();
            updateRoommateInfo();
        });

        deleteChore.setOnAction(e -> { // click "Delete Selected"
            Chore selected = getSelectedChore();

            if (selected == null) {
                showMessage("Select a chore first.");
                return;
            }

            new DeleteChoreCommand(selected, choreManager).execute(); // COMMAND

            updateChores();
        });

        rotateChores.setOnAction(e -> { // click "End Week"
            choreManager.endWeek(); // no command for this one, it calls the manager directly
            updateChores();
            updateRoommateInfo(); // ratings change when the week ends
        });

        return new VBox(8, sectionTitle, choreInput, roommateChoice,
                typeChoice, addChore, choreList, completeChore, incompleteChore,
                deleteChore, rotateChores); // stack everything in this section
    }

    private VBox createRoommateSection() {
        Label sectionTitle = new Label("Roommate Ratings");
        sectionTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        roommateInfo = new Label(); // text is filled in by updateRoommateInfo()
        updateRoommateInfo();

        return new VBox(8, sectionTitle, roommateInfo);
    }

    private VBox createExpenseSection() {
        Label sectionTitle = new Label("Expense Management");
        sectionTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TextField expenseName = new TextField();
        expenseName.setPromptText("Expense description");

        TextField expenseAmount = new TextField();
        expenseAmount.setPromptText("Total amount");

        Label splitInfo = new Label("Split equally between all "
                + roommateManager.getRoommates().size() + " roommates"); // just a note, the split is always everybody in the house

        CheckBox urgentChoice = new CheckBox("Urgent expense");
        Button addExpense = new Button("Add Expense");

        addExpense.setOnAction(e -> { // click "Add Expense"
            try {
                String description = expenseName.getText().trim();

                double amount =
                        Double.parseDouble(expenseAmount.getText().trim()); // turns the text into a number (crashes if it's not a number, that's why the try)

                int splitCount = roommateManager.getRoommates().size(); // divide by the number of roommates that were entered

                if (description.isEmpty() || amount <= 0) {
                    showMessage("Enter a description and a positive amount.");
                    return;
                }

                Expense expense = new BasicExpense(description, amount); // DECORATOR: start with the plain expense

                SplitExpenseDecorator split =
                        new SplitExpenseDecorator(expense, splitCount); // wrap it with the split feature

                expense = split; // now "expense" points to the wrapped version

                if (urgentChoice.isSelected()) {
                    expense = new UrgentExpenseDecorator(expense); // wrap it AGAIN with urgent if the checkbox is on
                }

                notificationDisplay.add(
                        expense.getDescription()
                                + " | Total: $" + String.format("%.2f", expense.getAmount())
                                + " | Each pays: $" + String.format("%.2f",
                                split.getAmountPerRoommate())); // shows the result in the notifications box (%.2f = 2 decimals)

                expenseName.clear(); // reset the form
                expenseAmount.clear();
                urgentChoice.setSelected(false);

            } catch (NumberFormatException ex) {
                showMessage("Please enter a valid amount."); // they typed letters instead of a number
            }
        });

        return new VBox(8, sectionTitle, expenseName, expenseAmount,
                splitInfo, urgentChoice, addExpense);
    }

    private Chore getSelectedChore() { // finds which chore is clicked in the list
        int index = choreList.getSelectionModel().getSelectedIndex(); // -1 if nothing is selected

        if (index < 0 || index >= choreManager.getChores().size()) {
            return null;
        }

        return choreManager.getChores().get(index); // same position in the real list
    }

    private void updateChores() { // redraws the chore list on screen
        choreDisplay.clear();

        for (Chore chore : choreManager.getChores()) {
            choreDisplay.add(chore.toString()); // uses Chore.toString()
        }
    }

    private void updateRoommateInfo() { // redraws the stars text
        StringBuilder result = new StringBuilder(); // StringBuilder is better than + for building text in a loop

        for (Roommate roommate : roommateManager.getRoommates()) {
            result.append(roommate.getName()).append(" - ");

            if (roommate.hasRating()) {
                result.append(String.format("%.1f", roommate.getStars())).append(" / 5 stars\n"); // one decimal like 2.5
            } else {
                result.append("No rating yet\n"); // first week hasn't ended
            }
        }

        roommateInfo.setText(result.toString());
    }

    private void showMessage(String message) { // small popup window with a message
        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Roommate Agreement");
        Theme.apply(alert.getDialogPane()); // popups are pink too
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait(); // waits until they close it
    }
}