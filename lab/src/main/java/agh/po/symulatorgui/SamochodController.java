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

    private ObservableList<Samochód> samochody = FXCollections.observableArrayList();
    private Samochód samochod;

    @FXML
    public void initialize() {

        Silnik silnik1 = new Silnik("Nissan", "GT-R R34 2.6 Twin-Turbo", 8000);
        Sprzęgło sprzeglo1 = new Sprzęgło("Nismo", "Twin Plate Sport");
        SkrzyniaBiegów skrzynia1 = new SkrzyniaBiegów("Getrag", "Manual 6", 6, sprzeglo1);
        Samochód s1 = new Samochód(silnik1, skrzynia1, new Pozycja(60, 140));

        Silnik silnik2 = new Silnik("Lexus", "LFA 4.8 V10", 9000);
        Sprzęgło sprzeglo2 = new Sprzęgło("Aisin", "Sport Single Plate");
        SkrzyniaBiegów skrzynia2 = new SkrzyniaBiegów("Aisin", "ASG 6", 6, sprzeglo2);
        Samochód s2 = new Samochód(silnik2, skrzynia2, new Pozycja(150, 50));

        Silnik silnik3 = new Silnik("Honda", "NSX 3.2 V6 VTEC", 8000);
        Sprzęgło sprzeglo3 = new Sprzęgło("Exedy", "Racing Dual");
        SkrzyniaBiegów skrzynia3 = new SkrzyniaBiegów("Honda", "Manual 6", 6, sprzeglo3);
        Samochód s3 = new Samochód(silnik3, skrzynia3, new Pozycja(240, 120));


        samochody.addAll(s1, s2, s3);
        carComboBox.setItems(samochody);

        carComboBox.getSelectionModel().selectFirst();
        samochod = carComboBox.getSelectionModel().getSelectedItem();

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

        Silnik silnik = samochod.getSilnik();
        SkrzyniaBiegów skrzynia = samochod.getSkrzynia();
        Sprzęgło sprzeglo = skrzynia.getSprzęgło();

        //samochód
        modelTextField.setText(silnik.getProducent() + " " + silnik.getModel());
        registrationTextField.setText("KR 12345");
        weightTextField.setText("-");
        speedTextField.setText(String.format("%.1f", samochod.getAktPredkosc()));
        carStateTextField.setText(silnik.getObroty() > 0 ? "Włączony" : "Wyłączony");

        //skrzynia biegów
        gearboxNameTextField.setText(skrzynia.getProducent());
        gearboxPriceTextField.setText(skrzynia.getModel());
        gearboxWeightTextField.setText("-");
        gearTextField.setText(String.valueOf(skrzynia.getAktualnyBieg()));

        //silnik
        engineNameTextField.setText(silnik.getProducent());
        enginePriceTextField.setText(silnik.getModel());
        engineWeightTextField.setText("-");
        rpmTextField.setText(String.valueOf(silnik.getObroty()));

        // sprzęgło
        clutchNameTextField.setText(sprzeglo.getProducent());
        clutchPriceTextField.setText(sprzeglo.getModel());
        clutchWeightTextField.setText("-");
        clutchStateTextField.setText(sprzeglo.isStanSprzęgła() ? "Wciśnięte" : "Zwolnione");

        //pozycja ikony na mapie
        carImageView.setTranslateX(samochod.getPozycja().getX());
        carImageView.setTranslateY(samochod.getPozycja().getY());
    }

    //obsluga przyciskow

    @FXML
    private void onStartButton() {
        if (samochod != null) {
            samochod.włącz();
            refresh();
        }
    }

    @FXML
    private void onStopButton() {
        if (samochod != null) {
            samochod.wyłącz();
            refresh();
        }
    }

    @FXML
    private void onGearUpButton() {
        if (samochod == null) return;
        try {
            samochod.getSkrzynia().zwiększBieg();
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
            samochod.getSilnik().zwiekszObroty(200);
            refresh();
        }
    }

    @FXML
    private void onThrottleDownButton() {
        if (samochod != null) {
            samochod.getSilnik().zwiekszObroty(-200);
            refresh();
        }
    }

    @FXML
    private void onPressClutchButton() {
        if (samochod != null) {
            samochod.getSkrzynia().getSprzęgło().wciśnij();
            refresh();
        }
    }

    @FXML
    private void onReleaseClutchButton() {
        if (samochod != null) {
            samochod.getSkrzynia().getSprzęgło().zwolnij();
            refresh();
        }
    }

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
