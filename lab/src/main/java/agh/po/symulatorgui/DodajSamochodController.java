package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class DodajSamochodController {

    @FXML private TextField brandTextField;
    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private ComboBox<RodzajSilnika> engineComboBox;
    @FXML private ComboBox<Integer> gearsComboBox;
    @FXML private Button confirmButton;
    @FXML private Button cancelButton;

    private SamochodController mainController;

    public void setMainController(SamochodController mainController) {
        this.mainController = mainController;
    }

    @FXML
    public void initialize() {
        engineComboBox.getItems().addAll(RodzajSilnika.values());
        engineComboBox.getSelectionModel().selectFirst();

        gearsComboBox.getItems().addAll(5, 6);
        gearsComboBox.getSelectionModel().selectFirst();
    }

    @FXML
    private void onConfirmButton() {
        String marka = brandTextField.getText().trim();
        String model = modelTextField.getText().trim();
        String rejestracja = registrationTextField.getText().trim();

        //walidacja pustych pól
        if (marka.isEmpty() || model.isEmpty() || rejestracja.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Uzupełnij markę, model oraz numer rejestracyjny!").showAndWait();
            return;
        }
        if (mainController.czyRejestracjaIstnieje(rejestracja)) {
            new Alert(Alert.AlertType.ERROR, "Samochód o takim numerze rejestracyjnym już istnieje!").showAndWait();
            return;
        }

        RodzajSilnika wybrany = engineComboBox.getValue();
        Silnik bazowy = wybrany.utworz();

        //tworze silnik z marką i modelem auta oraz obrotami z wybranego silnika
        Silnik silnik = new Silnik(marka, model + " (" + bazowy.getModel() + ")", bazowy.getMaxObroty());

        int biegi = gearsComboBox.getValue();
        Sprzęgło sprzeglo = new Sprzęgło("Standard", "Basic");
        SkrzyniaBiegów skrzynia = new SkrzyniaBiegów("Manual", biegi + "-biegowa", biegi, sprzeglo);

        Samochód nowy = new Samochód(silnik, skrzynia, new Pozycja(50, 50));
        nowy.setNrRejestr(rejestracja);
        mainController.dodajSamochod(nowy);

        ((Stage) confirmButton.getScene().getWindow()).close();
    }

    @FXML
    private void onCancelButton() {
        ((Stage) cancelButton.getScene().getWindow()).close();
    }
}
