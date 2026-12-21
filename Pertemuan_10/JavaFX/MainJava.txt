package com.umc;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {
    private double operand1 = 0;
    private String operator = "";
    private boolean newNumber = true;
    private boolean isError = false;
    private TextField display;

    @Override
    public void start(Stage stage) {
        display = new TextField("0");
        display.setEditable(false);
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setStyle("-fx-font-size: 24px; -fx-padding: 10px;");

        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setPadding(new Insets(12));
        grid.setAlignment(Pos.CENTER);

        String[][] tombol = {
            {"C", "±", "÷", "×"},
            {"7", "8", "9", "-"},
            {"4", "5", "6", "+"},
            {"1", "2", "3", "="},
            {"0", "", ".", ""}
        };

        for (int r = 0; r < tombol.length; r++) {
            for (int c = 0; c < tombol[r].length; c++) {
                String label = tombol[r][c];
                if (label.isEmpty()) continue;

                Button btn = new Button(label);
                btn.setPrefSize(70, 60);
                btn.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
                btn.setStyle("-fx-font-size: 18px;");

                if (label.equals("=")) {
                    btn.setStyle("-fx-font-size: 18px; -fx-background-color: #0066cc; -fx-text-fill: white;");
                    GridPane.setRowSpan(btn, 2);
                } else if (label.equals("0")) {
                    GridPane.setColumnSpan(btn, 2);
                } else if (label.equals("C")) {
                    btn.setStyle("-fx-font-size: 18px; -fx-background-color: #e74c3c; -fx-text-fill: white;");
                }

                btn.setOnAction(e -> handleTombol(label));
                grid.add(btn, c, r);
            }
        }

        VBox root = new VBox(12, display, grid);
        root.setPadding(new Insets(16));

        BorderPane pane = new BorderPane(root);
        Scene scene = new Scene(pane, 360, 470);
        stage.setTitle("Kalkulator JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    private void resetState() {
        display.setText("0");
        operand1 = 0;
        operator = "";
        newNumber = true;
        isError = false;
    }

    private void handleTombol(String label) {
        if (label.equals("C")) {
            resetState();
            return;
        }

        if (isError) {
            if (label.equals("±") || label.equals("=") || label.equals("+")
                    || label.equals("-") || label.equals("×") || label.equals("÷")) {
                return;
            }
            resetState();
        }

        switch (label) {
            case "±":
                double v = Double.parseDouble(display.getText());
                display.setText(v == 0 ? "0" : formatHasil(-v));
                break;

            case "+":
            case "-":
            case "×":
            case "÷":
                operand1 = Double.parseDouble(display.getText());
                operator = label;
                newNumber = true;
                break;

            case "=":
                hitung();
                operator = "";
                break;

            case ".":
                if (newNumber) {
                    display.setText("0.");
                    newNumber = false;
                } else if (!display.getText().contains(".")) {
                    display.appendText(".");
                }
                break;

            default:
                if (newNumber || display.getText().equals("0")) {
                    display.setText(label);
                    newNumber = false;
                } else {
                    display.appendText(label);
                }
                break;
        }
    }

    private void hitung() {
        if (operator.isEmpty()) return;

        double operand2 = Double.parseDouble(display.getText());
        double hasil = 0;

        switch (operator) {
            case "+":
                hasil = operand1 + operand2;
                break;
            case "-":
                hasil = operand1 - operand2;
                break;
            case "×":
                hasil = operand1 * operand2;
                break;
            case "÷":
                if (operand2 == 0) {
                    display.setText("Error: div by 0");
                    newNumber = true;
                    isError = true;
                    return;
                }
                hasil = operand1 / operand2;
                break;
            default:
                return;
        }

        display.setText(formatHasil(hasil));
        newNumber = true;
    }

    private String formatHasil(double nilai) {
        if (nilai == (long) nilai) return String.valueOf((long) nilai);
        return String.valueOf(nilai);
    }

    public static void main(String[] args) {
        launch(args);
    }
}