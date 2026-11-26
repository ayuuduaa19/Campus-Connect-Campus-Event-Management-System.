package main.java.gui;

import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

final class RequiredFields {

    private RequiredFields() {}

    static Label label(String name) {
        Label marker = new Label("*");
        marker.setStyle(
            "-fx-text-fill: #B91C1C; -fx-font-weight: bold;"
        );

        Label label = new Label(name + ":");
        label.setGraphic(marker);
        label.setContentDisplay(ContentDisplay.RIGHT);
        label.setGraphicTextGap(4);
        label.setAccessibleText(name + " (required)");

        return label;
    }

    static Label note() {
        Label note = new Label("* Required fields");
        note.setStyle(
            "-fx-text-fill: #B91C1C; -fx-font-size: 11px;"
        );
        return note;
    }

    static VBox field(String name, Control control) {
        Label label = label(name);
        label.setLabelFor(control);
        control.setAccessibleText(name + " (required)");
        control.setMaxWidth(Double.MAX_VALUE);

        VBox box = new VBox(4, label, control);
        box.setMaxWidth(320);

        return box;
    }
}