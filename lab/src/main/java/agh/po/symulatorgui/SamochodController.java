package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class SamochodController {

    // Pola powiązane z FXML
    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField weightTextField;
    @FXML private TextField speedTextField;
    @FXML private TextField carStateTextField;

    @FXML private TextField gearboxNameTextField;
    @FXML private TextField gearboxPriceTextField;
    @FXML private TextField gearboxWeightTextField;
    @FXML private TextField gearTextField;

    @FXML private TextField engineNameTextField;
    @FXML private TextField enginePriceTextField;
    @FXML private TextField engineWeightTextField;
    @FXML private TextField rpmTextField;

    @FXML private TextField clutchNameTextField;
    @FXML private TextField clutchPriceTextField;
    @FXML private TextField clutchWeightTextField;
    @FXML private TextField clutchStateTextField;

    @FXML private ComboBox<Samochód> carComboBox;
    @FXML private Pane mapPane;
    @FXML private ImageView carImageView;

    // Lista samochodów i aktualnie wybrany pojazd
    private ObservableList<Samochód> samochody = FXCollections.observableArrayList();
    private Samochód samochod;

    @FXML
    public void initialize() {
        // TODO: Dopasuj tworzenie obiektów do swoich konstruktorów z Lab8!
        Silnik silnik1 = new Silnik("1.6 MPI", 5000, 150, 6000);
        SkrzyniaBiegów skrzynia1 = new SkrzyniaBiegów("Manual 5", 3000, 50, 5);
        Sprzęgło sprzeglo1 = new Sprzęgło("Sprzeglo standard", 1000, 15);
        Samochód s1 = new Samochód(silnik1, skrzynia1, sprzeglo1, "Fiat Tipo", "KR 12345", 1200, new Pozycja(20, 20));

        Silnik silnik2 = new Silnik("2.0 TDI", 8000, 180, 5000);
        SkrzyniaBiegów skrzynia2 = new SkrzyniaBiegów("Manual 6", 4500, 60, 6);
        Sprzęgło sprzeglo2 = new Sprzęgło("Sprzeglo sport", 1800, 18);
        Samochód s2 = new Samochód(silnik2, skrzynia2, sprzeglo2, "Audi A4", "KR 67890", 1500, new Pozycja(100, 80));

        samochody.addAll(s1, s2);
        carComboBox.setItems(samochody);

        // Wybór pierwszego auta na start
        carComboBox.getSelectionModel().selectFirst();
        samochod = carComboBox.getSelectionModel().getSelectedItem();

        // Reakcja na zmianę wyboru w ComboBox
        carComboBox.setOnAction(event -> {
            samochod = carComboBox.getSelectionModel().getSelectedItem();
            refresh();
        });

        refresh();
    }

    private void refresh() {
        if (samochod == null) {
            wyczyscPola();
            return;
        }

        // Samochód (TODO: sprawdź nazwy swoich getterów w klasie Samochód)
        modelTextField.setText(samochod.getModel());
        registrationTextField.setText(samochod.getNrRejestr());
        weightTextField.setText(String.valueOf(samochod.getWaga()));
        speedTextField.setText(String.valueOf(samochod.getAktPredkosc()));
        carStateTextField.setText(samochod.isStanWlaczenia() ? "Włączony" : "Wyłączony");

        // Skrzynia biegów
        SkrzyniaBiegów skrzynia = samochod.getSkrzynia();
        gearboxNameTextField.setText(skrzynia.getNazwa());
        gearboxPriceTextField.setText(String.valueOf(skrzynia.getCena()));
        gearboxWeightTextField.setText(String.valueOf(skrzynia.getWaga()));
        gearTextField.setText(String.valueOf(skrzynia.getAktBieg()));

        // Silnik
        Silnik silnik = samochod.getSilnik();
        engineNameTextField.setText(silnik.getNazwa());
        enginePriceTextField.setText(String.valueOf(silnik.getCena()));
        engineWeightTextField.setText(String.valueOf(silnik.getWaga()));
        rpmTextField.setText(String.valueOf(silnik.getObroty()));

        // Sprzęgło
        Sprzęgło sprzeglo = samochod.getSprzeglo();
        clutchNameTextField.setText(sprzeglo.getNazwa());
        clutchPriceTextField.setText(String.valueOf(sprzeglo.getCena()));
        clutchWeightTextField.setText(String.valueOf(sprzeglo.getWaga()));
        clutchStateTextField.setText(sprzeglo.isStanSprzegla() ? "Wciśnięte" : "Zwolnione");

        // Pozycja ikony na mapie
        carImageView.setTranslateX(samochod.getPozycja().getX());
        carImageView.setTranslateY(samochod.getPozycja().getY());
    }

    // --- OBSŁUGA PRZYCISKÓW ---

    @FXML
    private void onStartButton() {
        if (samochod != null) {
            samochod.wlacz();
            refresh();
        }
    }

    @FXML
    private void onStopButton() {
        if (samochod != null) {
            samochod.wylacz();
            refresh();
        }
    }

    @FXML
    private void onGearUpButton() {
        if (samochod == null) return;
        try {
            samochod.getSkrzynia().zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onGearDownButton() {
        if (samochod == null) return;
        try {
            samochod.getSkrzynia().zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onThrottleUpButton() {
        if (samochod != null) {
            samochod.getSilnik().zwiekszObroty(); // TODO: dopasuj nazwę metody (np. dodajGazu)
            refresh();
        }
    }

    @FXML
    private void onThrottleDownButton() {
        if (samochod != null) {
            samochod.getSilnik().zmniejszObroty(); // TODO: dopasuj nazwę metody (np. ujmijGazu)
            refresh();
        }
    }

    @FXML
    private void onPressClutchButton() {
        if (samochod != null) {
            samochod.getSprzeglo().wcisnij();
            refresh();
        }
    }

    @FXML
    private void onReleaseClutchButton() {
        if (samochod != null) {
            samochod.getSprzeglo().zwolnij();
            refresh();
        }
    }

    // Usuwanie samochodu z listy
    @FXML
    private void onRemoveCarButton() {
        if (samochod != null) {
            samochody.remove(samochod);
            if (!samochody.isEmpty()) {
                carComboBox.getSelectionModel().selectFirst();
                samochod = carComboBox.getSelectionModel().getSelectedItem();
            } else {
                samochod = null;
            }
            refresh();
        }
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    private void wyczyscPola() {
        modelTextField.clear();
        registrationTextField.clear();
        weightTextField.clear();
        speedTextField.clear();
        carStateTextField.clear();
        gearboxNameTextField.clear();
        gearboxPriceTextField.clear();
        gearboxWeightTextField.clear();
        gearTextField.clear();
        engineNameTextField.clear();
        enginePriceTextField.clear();
        engineWeightTextField.clear();
        rpmTextField.clear();
        clutchNameTextField.clear();
        clutchPriceTextField.clear();
        clutchWeightTextField.clear();
        clutchStateTextField.clear();
    }
}
