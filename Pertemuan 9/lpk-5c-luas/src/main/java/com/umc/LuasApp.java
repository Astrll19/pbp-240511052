package com.umc;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * LKP 5C (Bonus) - Aplikasi Hitung Luas
 * Menggabungkan materi Pertemuan 9 & 10:
 * VBox + GridPane, ComboBox, dan multiple event handler.
 * Rumus:
 *   Luas segitiga = 1/2 x alas x tinggi
 *   Luas persegi  = sisi x sisi
 */
public class LuasApp extends Application {

    private ComboBox<String> pilihBentuk;
    private TextField inputNilai1;
    private TextField inputNilai2;
    private Label labelNilai1;
    private Label labelNilai2;
    private Label hasil;

    @Override
    public void start(Stage stage) {
        // Komponen
        Label judul = new Label("Aplikasi Hitung Luas");
        judul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Label labelBentuk = new Label("Pilih bangun datar:");
        pilihBentuk = new ComboBox<>();
        pilihBentuk.getItems().addAll("Segitiga", "Persegi");
        pilihBentuk.setValue("Segitiga");

        labelNilai1 = new Label("Alas (m):");
        inputNilai1 = new TextField();
        inputNilai1.setPromptText("Contoh: 10");

        labelNilai2 = new Label("Tinggi (m):");
        inputNilai2 = new TextField();
        inputNilai2.setPromptText("Contoh: 6");

        Button tombolHitung = new Button("Hitung!");

        hasil = new Label();
        hasil.setWrapText(true);
        hasil.setStyle("-fx-text-fill: #0066cc; -fx-font-size: 16px;");

        // Event handler ComboBox: ubah label sesuai bangun datar yang dipilih
        pilihBentuk.setOnAction(e -> perbaruiLabel());

        // Event handler tombol Hitung
        tombolHitung.setOnAction(e -> hitungLuas());

        // Layout GridPane untuk form (kolom 0 = label, kolom 1 = input)
        javafx.scene.layout.GridPane grid = new javafx.scene.layout.GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);
        grid.add(labelBentuk, 0, 0);
        grid.add(pilihBentuk, 1, 0);
        grid.add(labelNilai1, 0, 1);
        grid.add(inputNilai1, 1, 1);
        grid.add(labelNilai2, 0, 2);
        grid.add(inputNilai2, 1, 2);
        grid.add(tombolHitung, 1, 3);

        // Layout VBox
        VBox root = new VBox(14);
        root.setPadding(new Insets(24));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(judul, grid, hasil);

        // Scene & Stage
        Scene scene = new Scene(root, 400, 360);
        stage.setTitle("Hitung Luas");
        stage.setScene(scene);
        stage.show();
    }

    // Ganti label input ketika pilihan bentuk berubah
    private void perbaruiLabel() {
        if (pilihBentuk.getValue().equals("Persegi")) {
            labelNilai1.setText("Sisi (m):");
            labelNilai2.setVisible(false);
            inputNilai2.setVisible(false);
        } else {
            labelNilai1.setText("Alas (m):");
            labelNilai2.setVisible(true);
            inputNilai2.setVisible(true);
        }
        hasil.setText("");
    }

    // Validasi input, lalu hitung luas sesuai rumus
    private void hitungLuas() {
        String teks1 = inputNilai1.getText().trim();
        String teks2 = inputNilai2.isVisible() ? inputNilai2.getText().trim() : teks1;

        if (teks1.isEmpty() || teks2.isEmpty()) {
            hasil.setText("Input tidak boleh kosong!");
            hasil.setStyle("-fx-text-fill: red; -fx-font-size: 16px;");
            return;
        }

        double nilai1, nilai2;
        try {
            nilai1 = Double.parseDouble(teks1);
            nilai2 = Double.parseDouble(teks2);
        } catch (NumberFormatException ex) {
            hasil.setText("Input harus berupa angka!");
            hasil.setStyle("-fx-text-fill: red; -fx-font-size: 16px;");
            return;
        }

        if (nilai1 <= 0 || nilai2 <= 0) {
            hasil.setText("Nilai harus lebih besar dari 0!");
            hasil.setStyle("-fx-text-fill: red; -fx-font-size: 16px;");
            return;
        }

        if (pilihBentuk.getValue().equals("Persegi")) {
            double luas = nilai1 * nilai2;
            hasil.setText(String.format("Luas persegi = %.2f m2", luas));
        } else {
            double luas = 0.5 * nilai1 * nilai2;
            hasil.setText(String.format("Luas segitiga = 1/2 x %.2f x %.2f = %.2f m2",
                    nilai1, nilai2, luas));
        }
        hasil.setStyle("-fx-text-fill: #0066cc; -fx-font-size: 16px;");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
