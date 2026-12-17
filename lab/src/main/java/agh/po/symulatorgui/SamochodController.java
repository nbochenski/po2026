package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.effect.ColorAdjust;


public class SamochodController implements SamochodListener {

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
        s1.setNrRejestr("KR 34GTR");

        Silnik silnik2 = new Silnik("Lexus", "LFA 4.8 V10", 9000);
        Sprzęgło sprzeglo2 = new Sprzęgło("Aisin", "Sport Single Plate");
        SkrzyniaBiegów skrzynia2 = new SkrzyniaBiegów("Aisin", "ASG 6", 6, sprzeglo2);
        Samochód s2 = new Samochód(silnik2, skrzynia2, new Pozycja(150, 50));
        s2.setNrRejestr("KR 10LFA");

        Silnik silnik3 = new Silnik("Honda", "NSX 3.2 V6 VTEC", 8000);
        Sprzęgło sprzeglo3 = new Sprzęgło("Exedy", "Racing Dual");
        SkrzyniaBiegów skrzynia3 = new SkrzyniaBiegów("Honda", "Manual 6", 6, sprzeglo3);
        Samochód s3 = new Samochód(silnik3, skrzynia3, new Pozycja(240, 120));
        s3.setNrRejestr("KR 92NSX");

        samochody.addAll(s1, s2, s3);
        carComboBox.setItems(samochody);

        carComboBox.setOnAction(event ->
                ustawAktywny(carComboBox.getSelectionModel().getSelectedItem()));

        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());

        // Kliknięcie myszka na mapie ustawia cel
        mapPane.setOnMouseClicked(event -> {
            if (samochod != null) {
                Pozycja cel = new Pozycja(event.getX(), event.getY());
                samochod.jedzDo(cel);
            }
        });
    }

    private void ustawAktywny(Samochód nowy) {
        if (samochod != null) samochod.removeListener(this);
        samochod = nowy;
        if (samochod != null) samochod.addListener(this);
        refresh();
    }

    @Override
    public void update() {
        Platform.runLater(() -> refresh());
    }

    private void refresh() {
        if (samochod == null) {
            wyczyscPola();
            return;
        }

        Silnik silnik = samochod.getSilnik();
        SkrzyniaBiegów skrzynia = samochod.getSkrzynia();
        Sprzęgło sprzeglo = skrzynia.getSprzęgło();

        modelTextField.setText(silnik.getProducent() + " " + silnik.getModel());
        registrationTextField.setText("KR 12345");
        weightTextField.setText("-");
        speedTextField.setText(String.format("%.1f", samochod.getAktPredkosc()));
        carStateTextField.setText(silnik.getObroty() > 0 ? "Włączony" : "Wyłączony");

        gearboxNameTextField.setText(skrzynia.getProducent());
        gearboxPriceTextField.setText(skrzynia.getModel());
        gearboxWeightTextField.setText("-");
        gearTextField.setText(String.valueOf(skrzynia.getAktualnyBieg()));

        engineNameTextField.setText(silnik.getProducent());
        enginePriceTextField.setText(silnik.getModel());
        engineWeightTextField.setText("-");
        rpmTextField.setText(String.valueOf(silnik.getObroty()));

        clutchNameTextField.setText(sprzeglo.getProducent());
        clutchPriceTextField.setText(sprzeglo.getModel());
        clutchWeightTextField.setText("-");
        clutchStateTextField.setText(sprzeglo.isStanSprzęgła() ? "Wciśnięte" : "Zwolnione");

        carImageView.setTranslateX(samochod.getPozycja().getX());
        carImageView.setTranslateY(samochod.getPozycja().getY());

        //zmiana koloru auta w zależności od marki
        ColorAdjust kolorAuta = new ColorAdjust();
        String producent = silnik.getProducent().toLowerCase();

        if (producent.contains("nissan")) {
            kolorAuta.setHue(0.0);
        } else if (producent.contains("lexus")) {
            kolorAuta.setHue(-0.85); //zloty
        } else if (producent.contains("honda")) {
            kolorAuta.setHue(0.65); //czerwony
        } else {
            kolorAuta.setHue(-0.4); //zielony
        }

        carImageView.setEffect(kolorAuta);
        registrationTextField.setText(samochod.getNrRejestr());

    }

    //przyciski

    @FXML
    private void onStartButton() {
        if (samochod != null) samochod.włącz();
    }

    @FXML
    private void onStopButton() {
        if (samochod != null) samochod.wyłącz();
    }

    @FXML
    private void onGearUpButton() {
        if (samochod == null) return;
        try {
            samochod.zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onGearDownButton() {
        if (samochod == null) return;
        try {
            samochod.zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onThrottleUpButton() {
        if (samochod != null) samochod.zwiekszObroty(200);
    }

    @FXML
    private void onThrottleDownButton() {
        if (samochod != null) samochod.zwiekszObroty(-200);
    }

    @FXML
    private void onPressClutchButton() {
        if (samochod != null) samochod.wcisnijSprzeglo();
    }

    @FXML
    private void onReleaseClutchButton() {
        if (samochod != null) samochod.zwolnijSprzeglo();
    }

    @FXML
    private void onRemoveCarButton() {
        if (samochod != null) {
            samochody.remove(samochod);
            if (!samochody.isEmpty()) {
                carComboBox.getSelectionModel().selectFirst();
                ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
            } else {
                ustawAktywny(null);
            }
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
    @FXML
    private void onAddCarButton() throws java.io.IOException {
        javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(
                getClass().getResource("dodaj-samochod-view.fxml"));
        javafx.stage.Stage stage = new javafx.stage.Stage();
        stage.setScene(new javafx.scene.Scene(loader.load()));
        stage.setTitle("Dodaj nowy samochód");
        DodajSamochodController ctrl = loader.getController();
        ctrl.setMainController(this);
        stage.show();
    }

    public void dodajSamochod(Samochód nowy) {
        samochody.add(nowy);
        carComboBox.getSelectionModel().select(nowy);
        ustawAktywny(nowy);
    }
    public boolean czyRejestracjaIstnieje(String nrRejestr) {
        for (Samochód s : samochody) {
            if (s.getNrRejestr().equalsIgnoreCase(nrRejestr)) {
                return true;
            }
        }
        return false;
    }

}