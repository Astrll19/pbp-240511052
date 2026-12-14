package com.umc;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * LKP 5B - Aplikasi Kalkulator JavaFX
 * Pertemuan 10: Event Handling Lanjutan & Aplikasi Kalkulator
 * Fitur: penjumlahan, pengurangan, perkalian, pembagian,
 *        persen (%), backspace, dan clear (C).
 */
public class MainApp extends Application {

    private TextField display;
    private double   angkaPertama = 0;
    private String   operator     = null;
    private boolean  mulaiInputBaru = true;

    @Override
    public void start(Stage stage) {
        // Judul aplikasi
        Label judul = new Label("Kalkulator");
        judul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        // Layar kalkulator (read-only, teks rata kanan)
        display = new TextField("0");
        display.setEditable(false);
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        display.setPrefHeight(50);

        // GridPane untuk layout tombol (sesuai materi 2.1)
        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setAlignment(Pos.CENTER);

        // Multiple event handler untuk tombol angka (sesuai materi 2.2)
        Button[] tombolAngka = new Button[10];
        for (int i = 0; i < 10; i++) {
            final int angka = i;
            tombolAngka[i] = new Button(String.valueOf(i));
            tombolAngka[i].setPrefSize(60, 60);
            tombolAngka[i].setStyle("-fx-font-size: 16px;");
            tombolAngka[i].setOnAction(e -> tekanDigit(String.valueOf(angka)));
        }

        // Tombol koma (titik desimal)
        Button tombolTitik = tombolUkuranStandar(".");
        tombolTitik.setOnAction(e -> tekanTitik());

        // Tombol operator + - x /
        String[] operatorSimbol = {"/", "x", "-", "+"};
        Button[] tombolOperator = new Button[operatorSimbol.length];
        for (int i = 0; i < operatorSimbol.length; i++) {
            final String simbol = operatorSimbol[i];
            tombolOperator[i] = tombolUkuranStandar(simbol);
            tombolOperator[i].setStyle("-fx-font-size: 16px; -fx-base: #4a90d9;");
            tombolOperator[i].setOnAction(e -> tekanOperator(simbol));
        }

        // Tombol sama dengan
        Button tombolSamaDengan = tombolUkuranStandar("=");
        tombolSamaDengan.setStyle("-fx-font-size: 16px; -fx-base: #2ecc71;");
        tombolSamaDengan.setOnAction(e -> tekanSamaDengan());

        // Tombol fungsi: C (clear), % (persen), backspace
        Button tombolC = tombolUkuranStandar("C");
        tombolC.setStyle("-fx-font-size: 16px; -fx-base: #e74c3c;");
        tombolC.setOnAction(e -> reset());

        Button tombolPersen = tombolUkuranStandar("%");
        tombolPersen.setStyle("-fx-font-size: 16px; -fx-base: #95a5a6;");
        tombolPersen.setOnAction(e -> tekanPersen());

        Button tombolBackspace = tombolUkuranStandar("<");
        tombolBackspace.setStyle("-fx-font-size: 16px; -fx-base: #95a5a6;");
        tombolBackspace.setOnAction(e -> tekanBackspace());

        // Susun tombol ke dalam grid: grid.add(node, kolom, baris)
        grid.add(tombolC, 0, 0);
        grid.add(tombolPersen, 1, 0);
        grid.add(tombolBackspace, 2, 0);
        grid.add(tombolOperator[0], 3, 0); // /

        grid.add(tombolAngka[7], 0, 1);
        grid.add(tombolAngka[8], 1, 1);
        grid.add(tombolAngka[9], 2, 1);
        grid.add(tombolOperator[1], 3, 1); // x

        grid.add(tombolAngka[4], 0, 2);
        grid.add(tombolAngka[5], 1, 2);
        grid.add(tombolAngka[6], 2, 2);
        grid.add(tombolOperator[2], 3, 2); // -

        grid.add(tombolAngka[1], 0, 3);
        grid.add(tombolAngka[2], 1, 3);
        grid.add(tombolAngka[3], 2, 3);
        grid.add(tombolOperator[3], 3, 3); // +

        // Tombol 0 lebar 2 kolom di baris paling bawah
        tombolAngka[0].setPrefWidth(128);
        grid.add(tombolAngka[0], 0, 4, 2, 1);
        grid.add(tombolTitik, 2, 4);
        grid.add(tombolSamaDengan, 3, 4);

        // Layout VBox: judul, layar, lalu grid tombol
        VBox root = new VBox(14);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(judul, display, grid);

        // Scene & Stage
        Scene scene = new Scene(root, 320, 440);
        stage.setTitle("Kalkulator JavaFX");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    private Button tombolUkuranStandar(String teks) {
        Button b = new Button(teks);
        b.setPrefSize(60, 60);
        b.setStyle("-fx-font-size: 16px;");
        return b;
    }

    // ===== Logika event handler kalkulator =====

    private void tekanDigit(String digit) {
        if (mulaiInputBaru) {
            display.setText(digit);
            mulaiInputBaru = false;
        } else if (display.getText().length() < 12) {
            display.setText(display.getText() + digit);
        }
    }

    private void tekanTitik() {
        String isi = display.getText();
        if (mulaiInputBaru) {
            display.setText("0.");
            mulaiInputBaru = false;
        } else if (!isi.contains(".")) {
            display.setText(isi + ".");
        }
    }

    private void tekanOperator(String simbol) {
        // Jika sedang ada operasi berjalan, hitung dulu (mis. 2 + 3 lalu tekan x)
        if (operator != null && !mulaiInputBaru) {
            hitung();
        }
        angkaPertama = ambilAngka();
        operator = simbol;
        mulaiInputBaru = true;
    }

    private void tekanSamaDengan() {
        if (operator != null) {
            hitung();
            operator = null;
            mulaiInputBaru = true;
        }
    }

    private void tekanPersen() {
        double nilai = ambilAngka() / 100.0;
        display.setText(formatAngka(nilai));
        mulaiInputBaru = true;
    }

    private void tekanBackspace() {
        String isi = display.getText();
        if (!mulaiInputBaru && isi.length() > 1) {
            display.setText(isi.substring(0, isi.length() - 1));
        } else {
            display.setText("0");
            mulaiInputBaru = true;
        }
    }

    private void reset() {
        display.setText("0");
        angkaPertama = 0;
        operator = null;
        mulaiInputBaru = true;
    }

    private void hitung() {
        double angkaKedua = ambilAngka();
        double hasil = 0;
        switch (operator) {
            case "+" -> hasil = angkaPertama + angkaKedua;
            case "-" -> hasil = angkaPertama - angkaKedua;
            case "x" -> hasil = angkaPertama * angkaKedua;
            case "/" -> {
                if (angkaKedua == 0) {
                    display.setText("Error: bagi nol");
                    mulaiInputBaru = true;
                    operator = null;
                    return;
                }
                hasil = angkaPertama / angkaKedua;
            }
        }
        display.setText(formatAngka(hasil));
    }

    private double ambilAngka() {
        try {
            return Double.parseDouble(display.getText());
        } catch (NumberFormatException ex) {
            return 0;
        }
    }

    // Hilangkan nol dan titik desimal yang tidak perlu (mis. 8.0 -> 8)
    private String formatAngka(double nilai) {
        if (nilai == Math.rint(nilai) && !Double.isInfinite(nilai)) {
            return String.valueOf((long) nilai);
        }
        return String.valueOf(nilai);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
