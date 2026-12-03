
package com.leydisystems.metodosbusqueda.controller;

import com.leydisystems.metodosbusqueda.classes.SearchAlgorithms;
import com.leydisystems.metodosbusqueda.classes.SearchAlgorithms.SearchResult;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.Alert;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainController {

    @FXML
    private TextField numberField;

    @FXML
    private TextField searchField;

    @FXML
    private TextArea originalArea;

    @FXML
    private TextArea procedureArea;

    @FXML
    private TextArea resultArea;

    @FXML
    private Label timeLabel;

    @FXML
    private Label countLabel;

    @FXML
    private Label messageLabel;

    private final List<Integer> numbers = new ArrayList<>();

    // ADD NUMBERS
    @FXML
    private void addNumbers() {
        String text = numberField.getText().trim();

        if (text.isEmpty()) {
            showMessage("Escribe los números primero.");
            return;
        }

        try {
            String[] parts = text.replace(",", " ").trim().split("\\s+");

            List<Integer> newNumbers = new ArrayList<>();

            for (String part : parts) {
                int value = Integer.parseInt(part);

                if (value < 0) {
                    showMessage("No se permiten números negativos.");
                    return;
                }

                newNumbers.add(value);
            }

            if (numbers.size() + newNumbers.size() > 100) {
                showMessage("El máximo permitido es de 100 números.");
                return;
            }

            numbers.addAll(newNumbers);

            updateOriginal();
            numberField.clear();

            messageLabel.setText("Números agregados correctamente.");

        } catch (NumberFormatException e) {
            showMessage("Ingresa únicamente números enteros.");
        }
    }

    // GENERATE RANDOM NUMBERS
    @FXML
    private void generateRandom() {
        Random random = new Random();

        numbers.clear();

        int quantity = 10;

        for (int i = 0; i < quantity; i++) {
            numbers.add(random.nextInt(100) + 1);
        }

        updateOriginal();
        clearResults();

        messageLabel.setText("Se generaron 10 números aleatorios.");
    }

    // UPDATE ORIGINAL LIST
    private void updateOriginal() {
        originalArea.clear();
        originalArea.setText(numbers.toString());
    }

    // GET SEARCH VALUE
    private Integer getSearchValue() {
        if (numbers.isEmpty()) {
            showMessage("Primero agrega o genera números.");
            return null;
        }

        try {
            int value = Integer.parseInt(searchField.getText().trim());

            if (value < 0) {
                showMessage("No se permiten números negativos.");
                return null;
            }

            return value;

        } catch (NumberFormatException e) {
            showMessage("Escribe un número entero para buscar.");
            return null;
        }
    }

    // EXECUTE SEARCH
    private void executeSearch(String methodName, int method) {
        Integer target = getSearchValue();

        if (target == null) {
            return;
        }

        int[] data = numbers.stream()
                .mapToInt(Integer::intValue)
                .toArray();

        long startTime = System.nanoTime();

        SearchResult result;

        switch (method) {
            case 1:
                result = SearchAlgorithms.sequentialSearch(data, target);
                break;

            case 2:
                result = SearchAlgorithms.binarySearch(data, target);
                break;

            case 3:
                result = SearchAlgorithms.jumpSearch(data, target);
                break;

            case 4:
                result = SearchAlgorithms.interpolationSearch(data, target);
                break;

            case 5:
                result = SearchAlgorithms.exponentialSearch(data, target);
                break;

            default:
                return;
        }

        long endTime = System.nanoTime();

        double elapsed = (endTime - startTime) / 1_000_000.0;

        procedureArea.clear();

        procedureArea.appendText(
                "MÉTODO: " + methodName + "\n\n"
        );

        for (int i = 0; i < result.steps.size(); i++) {
            procedureArea.appendText(
                    "Paso " + (i + 1) + ": " +
                            result.steps.get(i) + "\n"
            );
        }

        resultArea.clear();

        if (result.index != -1) {
            resultArea.setText(
                    "¡NÚMERO ENCONTRADO!\n\n" +
                            "Valor: " + target + "\n" +
                            "Posición en la lista utilizada: " + result.index
            );

            messageLabel.setText("Búsqueda exitosa.");

        } else {
            resultArea.setText(
                    "NÚMERO NO ENCONTRADO\n\n" +
                            "Valor buscado: " + target
            );

            messageLabel.setText("El número no está en la lista.");
        }

        timeLabel.setText(String.format("%.6f ms", elapsed));

        countLabel.setText(
                String.valueOf(result.comparisons)
        );
    }

    // SEARCH BUTTONS
    @FXML
    private void sequentialSearch() {
        executeSearch("Búsqueda secuencial", 1);
    }

    @FXML
    private void binarySearch() {
        executeSearch("Búsqueda binaria", 2);
    }

    @FXML
    private void jumpSearch() {
        executeSearch("Búsqueda por salto", 3);
    }

    @FXML
    private void interpolationSearch() {
        executeSearch("Búsqueda por interpolación", 4);
    }

    @FXML
    private void exponentialSearch() {
        executeSearch("Búsqueda exponencial", 5);
    }

    // CLEAR RESULTS
    private void clearResults() {
        procedureArea.clear();
        resultArea.clear();
        timeLabel.setText("0.000000 ms");
        countLabel.setText("0");
    }

    // CLEAR EVERYTHING
    @FXML
    private void clearAll() {
        numbers.clear();

        numberField.clear();
        searchField.clear();
        originalArea.clear();

        clearResults();

        messageLabel.setText("Todos los datos fueron eliminados.");
    }

    // SHOW MESSAGE
    private void showMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Aviso");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
