package roommateapp;

import javafx.scene.Node;

// holds the pastel pink colors so every screen looks the same
public class Theme {

    private static final String PINK_STYLE =
            "-fx-base: #ffd6e0;" // main color of buttons and controls
            + "-fx-background: #fff0f5;" // light pink background of the screens
            + "-fx-control-inner-background: #fffafc;" // inside of text boxes and lists
            + "-fx-accent: #ff9bb5;" // color of selected stuff (like a picked chore)
            + "-fx-focus-color: #ff9bb5;" // outline when you click a box
            + "-fx-faint-focus-color: transparent;"
            + "-fx-text-base-color: #5a3a45;" // soft dark text instead of pure black
            + "-fx-font-family: 'Arial';" // Arial instead of the default Mac font, the default one looks cramped when it's bold
            + "-fx-background-color: #fff0f5;"; // background of the root layout

    public static void apply(Node root) { // paints a screen (and everything inside it) pink
        root.setStyle(PINK_STYLE);
    }
}
