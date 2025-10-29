package com.example.finalprojectj2;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.*;

public class HelloController {
    private Scene scene;
    private Stage stage;
    private Parent mainScene;
    private Parent Root;
    @FXML
    private Button btnWhiteLamborghini, btnWhiteFerrari, btnWhiteHummerSUV, btnWhiteHummerPick, btnWhiteGenesis, btnWhiteLucid, btnWhiteFerrariCONV, btnWhiteMaser;
    @FXML
    private Button btnRedLucid, btnRedFerrari, btnRedRivian, btnRedMercedes, btnRedCadillac, btnRedAston, btnRedMclaren, btnRedMaserati;
    @FXML
    private Button btnYellowMclaren, btnYellowLamborghini, btnYellowFerrari;
    @FXML
    private Button btnBlackLincoln, btnBlackLamborghiniCONV, btnBlackLamborghini, btnBlackFerrari, btnBlackMclaren, btnBlackMaserati, btnBlackAston;
    @FXML
    private Button btnBlueMaserati, btnBlueHummer, btnBlueLamborghini, btnBlueAston, btnBlueFerrari, btnBlueRivian, btnBlueLucid, btnBlueMclaren, btnBlueCadillac;
    @FXML
    private Button btnGreyHummer, btnGreyLincoln, btnGreyTesla;
    @FXML
    private Button btnGreenMclaren, btnGreenLamborghini, btnGreenAston;
    @FXML
    private Button btnOrangeMclaren, btnOrangeHummer;
    @FXML
    private Button btnGoldRollsRoyce, btnGoldBMW;                                       // create variables
    @FXML
    private CheckBox Mercedes, BMW, Tesla, Lincoln, Lamborghini, Ferrari, Mclaren, Aston, Lucid, Cadillac, Hummer, RollsRoyce, Maserati, Rivian, Genesis, Maser;
    @FXML
    private CheckBox Convertible, Pickup, SUV, Normal;
    @FXML
    private CheckBox Electric, Gas;
    @FXML
    private CheckBox D50To190K, D200KTo290K, D300KTo390K, D400KTo500K;
    @FXML
    private TextField FirstName, LastName, CCNumber, CC3digits, CCExpirationMonth, CCExpirationYear, CarName;
    @FXML
    private Label ErrorMessage;

    public void Receipt(ActionEvent event) throws IOException {
        // Transfer text from text-fields to string variables
        String FName = FirstName.getText();
        String LName = LastName.getText();
        String CCard = CCNumber.getText();
        String CC3dig = CC3digits.getText();
        String ExpirationMonth = CCExpirationMonth.getText();
        String ExpirationYear = CCExpirationYear.getText();
        String Car = CarName.getText();
        String Price = "";
        int year = Integer.parseInt(ExpirationYear);
        int counter = 0;

        // create validation for each of the strings
        for (int i = 0; i < FName.length(); i++){
            if(FName.charAt(i) == '1' || FName.charAt(i) == '2' || FName.charAt(i) == '3' || FName.charAt(i) == '4' || FName.charAt(i) == '5' ||
                    FName.charAt(i) == '6' || FName.charAt(i) == '7' || FName.charAt(i) == '8' || FName.charAt(i) == '9' || FName.charAt(i) == '0'){
                FirstName.clear();
                ErrorMessage.setText("Invalid Input Name");
                counter ++;
            }
        }
        for (int i = 0; i < LName.length(); i++){
            if(LName.charAt(i) == '1' || LName.charAt(i) == '2' || LName.charAt(i) == '3' || LName.charAt(i) == '4' || LName.charAt(i) == '5' ||
                    LName.charAt(i) == '6' || LName.charAt(i) == '7' || LName.charAt(i) == '8' || LName.charAt(i) == '9' || LName.charAt(i) == '0'){
                LastName.clear();
                ErrorMessage.setText("Invalid Input");
                counter ++;
            }
        }
        if(CCard.length() > 16){
            CCNumber.clear();
            ErrorMessage.setText("Invalid Input");
        }
        for (int i = 0; i < CCard.length(); i++){
            if(CCard.charAt(i) != '1' && CCard.charAt(i) != '2' && CCard.charAt(i) != '3' && CCard.charAt(i) != '4' && CCard.charAt(i) != '5' &&
                    CCard.charAt(i) != '6' && CCard.charAt(i) != '7' && CCard.charAt(i) != '8' && CCard.charAt(i) != '9' && CCard.charAt(i) != '0'){
                CCNumber.clear();
                ErrorMessage.setText("Invalid Input");
                counter ++;
            }
        }
        if(CC3dig.length() > 3){
            CC3digits.clear();
            ErrorMessage.setText("Invalid Input");
        }
        for (int i = 0; i < CC3dig.length(); i++) {
            if (CC3dig.charAt(i) != '1' && CC3dig.charAt(i) != '2' && CC3dig.charAt(i) != '3' && CC3dig.charAt(i) != '4' && CC3dig.charAt(i) != '5' &&
                    CC3dig.charAt(i) != '6' && CC3dig.charAt(i) != '7' && CC3dig.charAt(i) != '8' && CC3dig.charAt(i) != '9' && CC3dig.charAt(i) != '0') {
                CC3digits.clear();
                ErrorMessage.setText("Invalid Input");
                counter ++;
            }
        }
        if(!Objects.equals(ExpirationMonth, "January") && !Objects.equals(ExpirationMonth, "February") && !Objects.equals(ExpirationMonth, "March") && !Objects.equals(ExpirationMonth, "April")
                && !Objects.equals(ExpirationMonth, "May") && !Objects.equals(ExpirationMonth, "June") && !Objects.equals(ExpirationMonth, "July")
                && !Objects.equals(ExpirationMonth, "August") && !Objects.equals(ExpirationMonth, "September") && !Objects.equals(ExpirationMonth, "October") &&
                !Objects.equals(ExpirationMonth, "November") && !Objects.equals(ExpirationMonth, "December")){
            CCExpirationMonth.clear();
            counter ++;
        }
        for(int i = 0; i < ExpirationMonth.length(); i++){
            if (ExpirationMonth.charAt(i) == '1' && ExpirationMonth.charAt(i) == '2' && ExpirationMonth.charAt(i) == '3' && ExpirationMonth.charAt(i) == '4' && ExpirationMonth.charAt(i) == '5' &&
                    ExpirationMonth.charAt(i) == '6' && ExpirationMonth.charAt(i) == '7' && ExpirationMonth.charAt(i) == '8' && ExpirationMonth.charAt(i) == '9' && ExpirationMonth.charAt(i) == '0') {
                CCExpirationMonth.clear();
                ErrorMessage.setText("Invalid Input");
                counter++;
            }
        }
        if(year > 3000 || year < 1900){
            CCExpirationYear.clear();
            ErrorMessage.setText("Invalid Input");
            counter ++;
        }
        for (int i = 0; i < ExpirationYear.length(); i++) {
            if (ExpirationYear.charAt(i) != '1' && ExpirationYear.charAt(i) != '2' && ExpirationYear.charAt(i) != '3' && ExpirationYear.charAt(i) != '4' && ExpirationYear.charAt(i) != '5' &&
                    ExpirationYear.charAt(i) != '6' && ExpirationYear.charAt(i) != '7' && ExpirationYear.charAt(i) != '8' && ExpirationYear.charAt(i) != '9' && ExpirationYear.charAt(i) != '0') {
                CCExpirationYear.clear();
                ErrorMessage.setText("Invalid Input");
                counter ++;
            }
        }

        if(!Objects.equals(Car, "Mercedes") && !Objects.equals(Car, "Lamborghini") && !Objects.equals(Car, "Aston Martin") && !Objects.equals(Car, "BMW") && !Objects.equals(Car, "Maserati") &&
                !Objects.equals(Car, "Rivian") && !Objects.equals(Car, "Tesla") && !Objects.equals(Car, "Hummer") && !Objects.equals(Car, "Rolls Royce") && !Objects.equals(Car, "Lincoln") &&
                !Objects.equals(Car, "Genesis") && !Objects.equals(Car, "Ferrari") && !Objects.equals(Car, "Lucid") && !Objects.equals(Car, "Cadillac") && !Objects.equals(Car, "Mclaren") &&
                !Objects.equals(Car, "Maser")){
            CarName.clear();
            ErrorMessage.setText("Invalid Input");
            counter ++;
        }

        // Change price based on the car selected
        switch (Car) {
            case "Lamborghini" -> Price += "$400,000";
            case "Mercedes" -> Price += "$400,000";
            case "Rolls Royce" -> Price += "$500,000";
            case "Genesis" -> Price += "$300,000";
            case "Ferrari" -> Price += "$300,000";
            case "Mclaren" -> Price += "$365,000";
            case "BMW" -> Price += "$250,000";
            case "Aston Martin" -> Price += "$220,000";
            case "Maserati" -> Price += "$200,000";
            case "Hummer" -> Price += "$180,000";
            case "Lucid" -> Price += "$150,000";
            case "Lincoln" -> Price += "$120,000";
            case "Tesla" -> Price += "$50,000";
            case "Cadillac" -> Price += "$100,000";
            case "Maser" -> Price += "$110,000";
            case "Rivian" -> Price += "$130,000";
        }

        // if counter remained 0 print out new reciept scene
        if(counter == 0){
            FXMLLoader loader = new FXMLLoader((getClass().getResource("Reciept.fxml")));
            Root = loader.load();
            displayReceipt displayReceipt = loader.getController();
            displayReceipt.ReceiptFirstName.setText(FName);
            displayReceipt.ReceiptLastName.setText(LName);
            displayReceipt.ReceiptCCNumber.setText(CCard);
            displayReceipt.ReceiptCarBrand.setText(Car);
            displayReceipt.ReceiptCarPrice.setText(Price);
            stage = (Stage)((Node)event.getSource()).getScene().getWindow();
            scene = new Scene(Root);
            stage.setScene(scene);
            stage.show();
        }

    }
    public void Price(){
        Button[] TotalButtons = {btnWhiteLamborghini, btnWhiteFerrari, btnWhiteHummerSUV, btnWhiteHummerPick, btnWhiteGenesis, btnWhiteLucid, btnWhiteFerrariCONV, btnWhiteMaser,
                btnRedLucid, btnRedFerrari, btnRedRivian, btnRedMercedes, btnRedCadillac, btnRedAston, btnRedMclaren, btnRedMaserati, btnGoldRollsRoyce, btnGoldBMW,
                btnBlackLincoln, btnBlackLamborghiniCONV, btnBlackLamborghini, btnBlackFerrari, btnBlackMclaren, btnBlackMaserati, btnBlackAston, btnOrangeMclaren, btnOrangeHummer,
                btnGreenMclaren, btnGreenLamborghini, btnGreenAston, btnGreyHummer, btnGreyLincoln, btnGreyTesla, btnYellowMclaren, btnYellowLamborghini, btnYellowFerrari,
                btnBlueMaserati, btnBlueHummer, btnBlueLamborghini, btnBlueAston, btnBlueFerrari, btnBlueRivian, btnBlueLucid, btnBlueMclaren, btnBlueCadillac};

        if (D50To190K.isSelected()) {
            for (Button totalButton : TotalButtons) {
                if (totalButton != btnGreyTesla && totalButton != btnGreyLincoln && totalButton != btnBlackLincoln && totalButton != btnBlueLucid && totalButton != btnRedLucid &&
                        totalButton != btnWhiteLucid && totalButton != btnBlueHummer && totalButton != btnGreyHummer && totalButton != btnOrangeHummer && totalButton != btnWhiteHummerSUV &&
                        totalButton != btnWhiteHummerPick) {
                    totalButton.setVisible(false);
                }
            }
        }
        if (D200KTo290K.isSelected()) {
            for (Button totalButton : TotalButtons) {
                if (totalButton != btnBlackMaserati && totalButton != btnBlueMaserati && totalButton != btnRedMaserati && totalButton != btnBlackAston && totalButton != btnBlueAston &&
                        totalButton != btnRedAston && totalButton != btnGreenAston && totalButton != btnGoldBMW) {
                    totalButton.setVisible(false);
                }
            }
        }
        if (D300KTo390K.isSelected()) {
            for (Button totalButton : TotalButtons) {
                if (totalButton != btnWhiteGenesis && totalButton != btnBlackFerrari && totalButton != btnBlueFerrari && totalButton != btnWhiteFerrari && totalButton != btnRedFerrari &&
                        totalButton != btnYellowFerrari && totalButton != btnWhiteFerrariCONV && totalButton != btnBlackMclaren && totalButton != btnBlueMclaren && totalButton != btnRedMclaren &&
                        totalButton != btnGreenMclaren && totalButton != btnYellowMclaren && totalButton != btnOrangeMclaren) {
                    totalButton.setVisible(false);
                }
            }
        }
        if (D400KTo500K.isSelected()) {
            for (Button totalButton : TotalButtons) {
                if (totalButton != btnBlackLamborghini && totalButton != btnBlackLamborghiniCONV && totalButton != btnWhiteLamborghini && totalButton != btnGreenLamborghini && totalButton != btnYellowLamborghini &&
                        totalButton != btnBlueLamborghini && totalButton != btnRedMercedes && totalButton != btnGoldRollsRoyce) {
                    totalButton.setVisible(false);
                }
            }
        }
    }
    public void PowerTrain(){
        Button[] TotalButtons = {btnWhiteLamborghini, btnWhiteFerrari, btnWhiteHummerSUV, btnWhiteHummerPick, btnWhiteGenesis, btnWhiteLucid, btnWhiteFerrariCONV, btnWhiteMaser,
                btnRedLucid, btnRedFerrari, btnRedRivian, btnRedMercedes, btnRedCadillac, btnRedAston, btnRedMclaren, btnRedMaserati, btnGoldRollsRoyce, btnGoldBMW,
                btnBlackLincoln, btnBlackLamborghiniCONV, btnBlackLamborghini, btnBlackFerrari, btnBlackMclaren, btnBlackMaserati, btnBlackAston, btnOrangeMclaren, btnOrangeHummer,
                btnGreenMclaren, btnGreenLamborghini, btnGreenAston, btnGreyHummer, btnGreyLincoln, btnGreyTesla, btnYellowMclaren, btnYellowLamborghini, btnYellowFerrari,
                btnBlueMaserati, btnBlueHummer, btnBlueLamborghini, btnBlueAston, btnBlueFerrari, btnBlueRivian, btnBlueLucid, btnBlueMclaren, btnBlueCadillac};

        if(Electric.isSelected()){
            for (Button totalButton : TotalButtons) {
                if (totalButton != btnOrangeHummer && totalButton != btnGreyHummer && totalButton != btnBlueHummer && totalButton != btnRedLucid && totalButton != btnBlueCadillac &&
                        totalButton != btnRedRivian && totalButton != btnWhiteHummerPick && totalButton != btnWhiteHummerSUV && totalButton != btnRedMercedes && totalButton != btnRedCadillac
                && totalButton != btnGoldRollsRoyce && totalButton != btnBlueRivian && totalButton != btnGoldBMW && totalButton != btnWhiteGenesis && totalButton != btnWhiteLucid && totalButton != btnBlueLucid) {
                    totalButton.setVisible(false);
                }
            }
        }
        if(Gas.isSelected()){
            for (Button totalButton : TotalButtons) {
                if (totalButton != btnWhiteLamborghini && totalButton != btnWhiteFerrari && totalButton != btnWhiteFerrariCONV && totalButton != btnWhiteMaser && totalButton != btnRedFerrari &&
                        totalButton != btnRedAston && totalButton != btnRedMclaren && totalButton != btnRedMaserati && totalButton != btnBlackLincoln && totalButton != btnBlackLamborghiniCONV
                        && totalButton != btnBlackLamborghini && totalButton != btnBlackFerrari && totalButton != btnBlackMclaren && totalButton != btnBlackMaserati && totalButton != btnBlackAston
                        && totalButton != btnOrangeMclaren && totalButton != btnGreenMclaren && totalButton != btnGreenAston && totalButton != btnGreenLamborghini && totalButton != btnGreyLincoln &&
                        totalButton != btnGreyTesla && totalButton != btnYellowFerrari && totalButton != btnYellowLamborghini && totalButton != btnYellowMclaren && totalButton != btnBlueMaserati &&
                        totalButton != btnBlueLamborghini && totalButton != btnBlueAston && totalButton != btnBlueFerrari && totalButton != btnBlueLucid && totalButton != btnBlueMclaren) {
                    totalButton.setVisible(false);
                }
            }
        }
    }
    public void CarTypes() {
        Button[] TotalButtons = {btnWhiteLamborghini, btnWhiteFerrari, btnWhiteHummerSUV, btnWhiteHummerPick, btnWhiteGenesis, btnWhiteLucid, btnWhiteFerrariCONV, btnWhiteMaser,
                btnRedLucid, btnRedFerrari, btnRedRivian, btnRedMercedes, btnRedCadillac, btnRedAston, btnRedMclaren, btnRedMaserati, btnGoldRollsRoyce, btnGoldBMW,
                btnBlackLincoln, btnBlackLamborghiniCONV, btnBlackLamborghini, btnBlackFerrari, btnBlackMclaren, btnBlackMaserati, btnBlackAston, btnOrangeMclaren, btnOrangeHummer,
                btnGreenMclaren, btnGreenLamborghini, btnGreenAston, btnGreyHummer, btnGreyLincoln, btnGreyTesla, btnYellowMclaren, btnYellowLamborghini, btnYellowFerrari,
                btnBlueMaserati, btnBlueHummer, btnBlueLamborghini, btnBlueAston, btnBlueFerrari, btnBlueRivian, btnBlueLucid, btnBlueMclaren, btnBlueCadillac};
        if (Convertible.isSelected()) {
            for (Button totalButton : TotalButtons) {
                if (totalButton != btnBlackLamborghiniCONV && totalButton != btnBlueLamborghini && totalButton != btnBlueFerrari && totalButton != btnBlackFerrari && totalButton != btnRedAston &&
                        totalButton != btnWhiteGenesis && totalButton != btnWhiteMaser && totalButton != btnWhiteFerrariCONV && totalButton != btnOrangeMclaren && totalButton != btnBlackAston) {
                    totalButton.setVisible(false);
                }
            }
        }
        if (Pickup.isSelected()) {
            for (Button totalButton : TotalButtons) {
                if (totalButton != btnOrangeHummer && totalButton != btnGreyHummer && totalButton != btnWhiteHummerPick) {
                    totalButton.setVisible(false);
                }
            }
        }
        if (SUV.isSelected()) {
            for (Button totalButton : TotalButtons){
                if (totalButton != btnBlueHummer && totalButton != btnBlackLincoln && totalButton != btnBlueCadillac && totalButton != btnRedRivian && totalButton != btnWhiteHummerSUV &&
                        totalButton != btnRedCadillac && totalButton != btnBlueRivian && totalButton != btnGreyLincoln) {
                    totalButton.setVisible(false);
                }
            }
    }
        if (Normal.isSelected()) {
            for (Button totalButton : TotalButtons) {
                if (totalButton != btnWhiteLamborghini && totalButton != btnWhiteFerrari && totalButton != btnWhiteLucid && totalButton != btnRedLucid && totalButton != btnRedFerrari &&
                        totalButton != btnRedMercedes && totalButton != btnRedMclaren && totalButton != btnRedMaserati && totalButton != btnGoldBMW && totalButton != btnGoldRollsRoyce &&
                        totalButton != btnBlackLamborghini && totalButton != btnBlackMclaren && totalButton != btnBlackMaserati && totalButton != btnGreenMclaren && totalButton != btnGreenAston
                && totalButton != btnGreenLamborghini && totalButton != btnGreyTesla && totalButton != btnYellowFerrari && totalButton != btnYellowLamborghini && totalButton != btnYellowMclaren &&
                        totalButton != btnBlueMaserati && totalButton != btnBlueAston && totalButton != btnBlueLucid && totalButton != btnBlueMclaren) {
                    totalButton.setVisible(false);
                }
            }
        }
    }
    public void BlueColour(){
        Button[] TotalButtons = {btnWhiteLamborghini, btnWhiteFerrari, btnWhiteHummerSUV, btnWhiteHummerPick, btnWhiteGenesis, btnWhiteLucid, btnWhiteFerrariCONV, btnWhiteMaser,
                btnRedLucid, btnRedFerrari, btnRedRivian, btnRedMercedes, btnRedCadillac, btnRedAston, btnRedMclaren, btnRedMaserati, btnGoldRollsRoyce, btnGoldBMW,
                btnBlackLincoln, btnBlackLamborghiniCONV, btnBlackLamborghini, btnBlackFerrari, btnBlackMclaren, btnBlackMaserati, btnBlackAston, btnOrangeMclaren, btnOrangeHummer,
                btnGreenMclaren, btnGreenLamborghini, btnGreenAston, btnGreyHummer, btnGreyLincoln, btnGreyTesla, btnYellowMclaren, btnYellowLamborghini, btnYellowFerrari,
                btnBlueMaserati, btnBlueHummer, btnBlueLamborghini, btnBlueAston, btnBlueFerrari, btnBlueRivian, btnBlueLucid, btnBlueMclaren, btnBlueCadillac};

        for (Button totalButton : TotalButtons) {
            if (totalButton != btnBlueAston && totalButton != btnBlueFerrari && totalButton != btnBlueLamborghini && totalButton != btnBlueLucid &&
                    totalButton != btnBlueRivian && totalButton != btnBlueMaserati && totalButton != btnBlueMclaren && totalButton != btnBlueCadillac
                    && totalButton != btnBlueHummer) {
                totalButton.setVisible(false);
            }
        }
    }
    public void BlackColour(){
        Button[] TotalButtons = {btnWhiteLamborghini, btnWhiteFerrari, btnWhiteHummerSUV, btnWhiteHummerPick, btnWhiteGenesis, btnWhiteLucid, btnWhiteFerrariCONV, btnWhiteMaser,
                btnRedLucid, btnRedFerrari, btnRedRivian, btnRedMercedes, btnRedCadillac, btnRedAston, btnRedMclaren, btnRedMaserati, btnGoldRollsRoyce, btnGoldBMW,
                btnBlackLincoln, btnBlackLamborghiniCONV, btnBlackLamborghini, btnBlackFerrari, btnBlackMclaren, btnBlackMaserati, btnBlackAston, btnOrangeMclaren, btnOrangeHummer,
                btnGreenMclaren, btnGreenLamborghini, btnGreenAston, btnGreyHummer, btnGreyLincoln, btnGreyTesla, btnYellowMclaren, btnYellowLamborghini, btnYellowFerrari,
                btnBlueMaserati, btnBlueHummer, btnBlueLamborghini, btnBlueAston, btnBlueFerrari, btnBlueRivian, btnBlueLucid, btnBlueMclaren, btnBlueCadillac};

        for (Button totalButton : TotalButtons) {
            if (totalButton != btnBlackAston && totalButton != btnBlackFerrari && totalButton != btnBlackLincoln && totalButton != btnBlackLamborghini &&
                    totalButton != btnBlackMaserati && totalButton != btnBlackLamborghiniCONV && totalButton != btnBlackMclaren) {
                totalButton.setVisible(false);
            }
        }
    }
    public void RedColour(){
        Button[] TotalButtons = {btnWhiteLamborghini, btnWhiteFerrari, btnWhiteHummerSUV, btnWhiteHummerPick, btnWhiteGenesis, btnWhiteLucid, btnWhiteFerrariCONV, btnWhiteMaser,
                btnRedLucid, btnRedFerrari, btnRedRivian, btnRedMercedes, btnRedCadillac, btnRedAston, btnRedMclaren, btnRedMaserati, btnGoldRollsRoyce, btnGoldBMW,
                btnBlackLincoln, btnBlackLamborghiniCONV, btnBlackLamborghini, btnBlackFerrari, btnBlackMclaren, btnBlackMaserati, btnBlackAston, btnOrangeMclaren, btnOrangeHummer,
                btnGreenMclaren, btnGreenLamborghini, btnGreenAston, btnGreyHummer, btnGreyLincoln, btnGreyTesla, btnYellowMclaren, btnYellowLamborghini, btnYellowFerrari,
                btnBlueMaserati, btnBlueHummer, btnBlueLamborghini, btnBlueAston, btnBlueFerrari, btnBlueRivian, btnBlueLucid, btnBlueMclaren, btnBlueCadillac};

        for (Button totalButton : TotalButtons) {
            if (totalButton != btnRedAston && totalButton != btnRedCadillac && totalButton != btnRedFerrari && totalButton != btnRedLucid &&
                    totalButton != btnRedMaserati && totalButton != btnRedMercedes && totalButton != btnRedRivian && totalButton != btnRedMclaren) {
                totalButton.setVisible(false);
            }
        }
    }
    public void YellowColour(){
        Button[] TotalButtons = {btnWhiteLamborghini, btnWhiteFerrari, btnWhiteHummerSUV, btnWhiteHummerPick, btnWhiteGenesis, btnWhiteLucid, btnWhiteFerrariCONV, btnWhiteMaser,
                btnRedLucid, btnRedFerrari, btnRedRivian, btnRedMercedes, btnRedCadillac, btnRedAston, btnRedMclaren, btnRedMaserati, btnGoldRollsRoyce, btnGoldBMW,
                btnBlackLincoln, btnBlackLamborghiniCONV, btnBlackLamborghini, btnBlackFerrari, btnBlackMclaren, btnBlackMaserati, btnBlackAston, btnOrangeMclaren, btnOrangeHummer,
                btnGreenMclaren, btnGreenLamborghini, btnGreenAston, btnGreyHummer, btnGreyLincoln, btnGreyTesla, btnYellowMclaren, btnYellowLamborghini, btnYellowFerrari,
                btnBlueMaserati, btnBlueHummer, btnBlueLamborghini, btnBlueAston, btnBlueFerrari, btnBlueRivian, btnBlueLucid, btnBlueMclaren, btnBlueCadillac};

        for (Button totalButton : TotalButtons) {
            if (totalButton != btnYellowFerrari && totalButton != btnYellowLamborghini && totalButton != btnYellowMclaren) {
                totalButton.setVisible(false);
            }
        }
    }
    public void GreenColour(){
        Button[] TotalButtons = {btnWhiteLamborghini, btnWhiteFerrari, btnWhiteHummerSUV, btnWhiteHummerPick, btnWhiteGenesis, btnWhiteLucid, btnWhiteFerrariCONV, btnWhiteMaser,
                btnRedLucid, btnRedFerrari, btnRedRivian, btnRedMercedes, btnRedCadillac, btnRedAston, btnRedMclaren, btnRedMaserati, btnGoldRollsRoyce, btnGoldBMW,
                btnBlackLincoln, btnBlackLamborghiniCONV, btnBlackLamborghini, btnBlackFerrari, btnBlackMclaren, btnBlackMaserati, btnBlackAston, btnOrangeMclaren, btnOrangeHummer,
                btnGreenMclaren, btnGreenLamborghini, btnGreenAston, btnGreyHummer, btnGreyLincoln, btnGreyTesla, btnYellowMclaren, btnYellowLamborghini, btnYellowFerrari,
                btnBlueMaserati, btnBlueHummer, btnBlueLamborghini, btnBlueAston, btnBlueFerrari, btnBlueRivian, btnBlueLucid, btnBlueMclaren, btnBlueCadillac};

        for (Button totalButton : TotalButtons) {
            if (totalButton != btnGreenAston && totalButton != btnGreenLamborghini && totalButton != btnGreenMclaren) {
                totalButton.setVisible(false);
            }
        }
    }
    public void OrangeColour(){
        Button[] TotalButtons = {btnWhiteLamborghini, btnWhiteFerrari, btnWhiteHummerSUV, btnWhiteHummerPick, btnWhiteGenesis, btnWhiteLucid, btnWhiteFerrariCONV, btnWhiteMaser,
                btnRedLucid, btnRedFerrari, btnRedRivian, btnRedMercedes, btnRedCadillac, btnRedAston, btnRedMclaren, btnRedMaserati, btnGoldRollsRoyce, btnGoldBMW,
                btnBlackLincoln, btnBlackLamborghiniCONV, btnBlackLamborghini, btnBlackFerrari, btnBlackMclaren, btnBlackMaserati, btnBlackAston, btnOrangeMclaren, btnOrangeHummer,
                btnGreenMclaren, btnGreenLamborghini, btnGreenAston, btnGreyHummer, btnGreyLincoln, btnGreyTesla, btnYellowMclaren, btnYellowLamborghini, btnYellowFerrari,
                btnBlueMaserati, btnBlueHummer, btnBlueLamborghini, btnBlueAston, btnBlueFerrari, btnBlueRivian, btnBlueLucid, btnBlueMclaren, btnBlueCadillac};

        for (Button totalButton : TotalButtons) {
            if (totalButton != btnOrangeHummer && totalButton != btnOrangeMclaren) {
                totalButton.setVisible(false);
            }
        }
    }
    public void GoldColour(){
        Button[] TotalButtons = {btnWhiteLamborghini, btnWhiteFerrari, btnWhiteHummerSUV, btnWhiteHummerPick, btnWhiteGenesis, btnWhiteLucid, btnWhiteFerrariCONV, btnWhiteMaser,
                btnRedLucid, btnRedFerrari, btnRedRivian, btnRedMercedes, btnRedCadillac, btnRedAston, btnRedMclaren, btnRedMaserati, btnGoldRollsRoyce, btnGoldBMW,
                btnBlackLincoln, btnBlackLamborghiniCONV, btnBlackLamborghini, btnBlackFerrari, btnBlackMclaren, btnBlackMaserati, btnBlackAston, btnOrangeMclaren, btnOrangeHummer,
                btnGreenMclaren, btnGreenLamborghini, btnGreenAston, btnGreyHummer, btnGreyLincoln, btnGreyTesla, btnYellowMclaren, btnYellowLamborghini, btnYellowFerrari,
                btnBlueMaserati, btnBlueHummer, btnBlueLamborghini, btnBlueAston, btnBlueFerrari, btnBlueRivian, btnBlueLucid, btnBlueMclaren, btnBlueCadillac};

        for (Button totalButton : TotalButtons) {
            if (totalButton != btnGoldBMW && totalButton != btnGoldRollsRoyce) {
                totalButton.setVisible(false);
            }
        }
    }
    public void WhiteColour(){
        Button[] TotalButtons = {btnWhiteLamborghini, btnWhiteFerrari, btnWhiteHummerSUV, btnWhiteHummerPick, btnWhiteGenesis, btnWhiteLucid, btnWhiteFerrariCONV, btnWhiteMaser,
                btnRedLucid, btnRedFerrari, btnRedRivian, btnRedMercedes, btnRedCadillac, btnRedAston, btnRedMclaren, btnRedMaserati, btnGoldRollsRoyce, btnGoldBMW,
                btnBlackLincoln, btnBlackLamborghiniCONV, btnBlackLamborghini, btnBlackFerrari, btnBlackMclaren, btnBlackMaserati, btnBlackAston, btnOrangeMclaren, btnOrangeHummer,
                btnGreenMclaren, btnGreenLamborghini, btnGreenAston, btnGreyHummer, btnGreyLincoln, btnGreyTesla, btnYellowMclaren, btnYellowLamborghini, btnYellowFerrari,
                btnBlueMaserati, btnBlueHummer, btnBlueLamborghini, btnBlueAston, btnBlueFerrari, btnBlueRivian, btnBlueLucid, btnBlueMclaren, btnBlueCadillac};

        for (Button totalButton : TotalButtons) {
            if (totalButton != btnWhiteFerrari && totalButton != btnWhiteFerrariCONV && totalButton != btnWhiteGenesis && totalButton != btnWhiteLamborghini &&
                    totalButton != btnWhiteHummerPick && totalButton != btnWhiteHummerSUV && totalButton != btnWhiteLucid && totalButton != btnWhiteMaser) {
                totalButton.setVisible(false);
            }
        }
    }
    public void resetGallery(){
        Button[] mercedes = {btnRedMercedes};
        Button[] aston = {btnGreenAston, btnBlueAston, btnRedAston, btnBlackAston};
        Button[] ferrari = {btnBlackFerrari, btnBlueFerrari, btnWhiteFerrari, btnRedFerrari, btnYellowFerrari, btnWhiteFerrariCONV, btnWhiteFerrariCONV};
        Button[] mclaren = {btnYellowMclaren, btnGreenMclaren, btnOrangeMclaren, btnBlackMclaren, btnRedMclaren, btnBlueMclaren};
        Button[] tesla = {btnGreyTesla};
        Button[] hummer = {btnBlueHummer, btnGreyHummer, btnOrangeHummer, btnWhiteHummerPick, btnWhiteHummerSUV};
        Button[] lincoln = {btnBlackLincoln, btnGreyLincoln};
        Button[] cadillac = {btnBlueCadillac, btnRedCadillac};
        Button[] rivian = {btnBlueRivian, btnRedRivian};
        Button[] lucid = {btnBlueLucid, btnRedLucid, btnWhiteLucid};
        Button[] bmw = {btnGoldBMW};
        Button[] rollsRoyce = {btnGoldRollsRoyce};
        Button[] maserati = {btnBlackMaserati, btnBlueMaserati, btnRedMaserati};
        Button[] lamborghini = {btnBlackLamborghini, btnWhiteLamborghini, btnBlackLamborghiniCONV, btnGreenLamborghini, btnYellowLamborghini, btnBlueLamborghini};
        Button[] genesis = {btnWhiteGenesis};
        Button[] maser = {btnWhiteMaser};

        for (Button button : mercedes) {
            button.setVisible(true);
        }
        for (Button button : aston) {
            button.setVisible(true);
        }
        for (Button button : ferrari) {
            button.setVisible(true);
        }
        for (Button button : mclaren) {
            button.setVisible(true);
        }
        for (Button button : tesla) {
            button.setVisible(true);
        }
        for (Button button : hummer) {
            button.setVisible(true);
        }
        for (Button button : lincoln) {
            button.setVisible(true);
        }
        for (Button button : cadillac) {
            button.setVisible(true);
        }
        for (Button button : rivian) {
            button.setVisible(true);
        }
        for (Button button : lucid) {
            button.setVisible(true);
        }
        for (Button button : bmw) {
            button.setVisible(true);
        }
        for (Button button : rollsRoyce) {
            button.setVisible(true);
        }
        for (Button button : maserati) {
            button.setVisible(true);
        }
        for (Button button : lamborghini) {
            button.setVisible(true);
        }
        for (Button button : genesis) {
            button.setVisible(true);
        }
        for (Button button : maser) {
            button.setVisible(true);
        }
    }
    public void getCars(){
        Button[] mercedes = {btnRedMercedes};
        Button[] aston = {btnGreenAston, btnBlueAston, btnRedAston, btnBlackAston};
        Button[] ferrari = {btnBlackFerrari, btnBlueFerrari, btnWhiteFerrari, btnRedFerrari, btnYellowFerrari, btnWhiteFerrariCONV, btnWhiteFerrariCONV};
        Button[] mclaren = {btnYellowMclaren, btnGreenMclaren, btnOrangeMclaren, btnBlackMclaren, btnRedMclaren, btnBlueMclaren};
        Button[] tesla = {btnGreyTesla};
        Button[] hummer = {btnBlueHummer, btnGreyHummer, btnOrangeHummer, btnWhiteHummerPick, btnWhiteHummerSUV};
        Button[] lincoln = {btnBlackLincoln, btnGreyLincoln};
        Button[] cadillac = {btnBlueCadillac, btnRedCadillac};
        Button[] rivian = {btnBlueRivian, btnRedRivian};
        Button[] lucid = {btnBlueLucid, btnRedLucid, btnWhiteLucid};
        Button[] bmw = {btnGoldBMW};
        Button[] rollsRoyce = {btnGoldRollsRoyce};
        Button[] maserati = {btnBlackMaserati, btnBlueMaserati, btnRedMaserati};
        Button[] lamborghini = {btnBlackLamborghini, btnWhiteLamborghini, btnBlackLamborghiniCONV, btnGreenLamborghini, btnYellowLamborghini, btnBlueLamborghini};
        Button[] genesis = {btnWhiteGenesis};
        Button[] maser = {btnWhiteMaser};

        for (Button button : mercedes) {
            button.setVisible(false);
        }
        for (Button button : aston) {
            button.setVisible(false);
        }
        for (Button button : ferrari) {
            button.setVisible(false);
        }
        for (Button button : mclaren) {
            button.setVisible(false);
        }
        for (Button button : tesla) {
            button.setVisible(false);
        }
        for (Button button : hummer) {
            button.setVisible(false);
        }
        for (Button button : lincoln) {
            button.setVisible(false);
        }
        for (Button button : cadillac) {
            button.setVisible(false);
        }
        for (Button button : rivian) {
            button.setVisible(false);
        }
        for (Button button : lucid) {
            button.setVisible(false);
        }
        for (Button button : bmw) {
            button.setVisible(false);
        }
        for (Button button : rollsRoyce) {
            button.setVisible(false);
        }
        for (Button button : maserati) {
            button.setVisible(false);
        }
        for (Button button : lamborghini) {
            button.setVisible(false);
        }
        for (Button button : genesis) {
            button.setVisible(false);
        }
        for (Button button : maser) {
            button.setVisible(false);
        }


        if(Mercedes.isSelected()){
            for (Button button : mercedes) {
                button.setVisible(true);
            }
        } else {
            for (Button button : mercedes) {
                button.setVisible(false);
            }
        }
        if(Aston.isSelected()){
            for (Button button : aston) {
                button.setVisible(true);
            }
        } else {
            for (Button button : aston) {
                button.setVisible(false);
            }
        }
        if(Ferrari.isSelected()){
            for (Button button : ferrari) {
                button.setVisible(true);
            }
        } else {
            for (Button button : ferrari) {
                button.setVisible(false);
            }
        }
        if(Lamborghini.isSelected()){
            for (Button button : lamborghini) {
                button.setVisible(true);
            }
        } else {
            for (Button button : lamborghini) {
                button.setVisible(false);
            }
        }
        if(Hummer.isSelected()){
            for (Button button : hummer) {
                button.setVisible(true);
            }
        } else {
            for (Button button : hummer) {
                button.setVisible(false);
            }
        }
        if(BMW.isSelected()){
            for (Button button : bmw) {
                button.setVisible(true);
            }
        } else {
            for (Button button : bmw) {
                button.setVisible(false);
            }
        }
        if(RollsRoyce.isSelected()){
            for (Button button : rollsRoyce) {
                button.setVisible(true);
            }
        } else {
            for (Button button : rollsRoyce) {
                button.setVisible(false);
            }
        }
        if(Tesla.isSelected()){
            for (Button button : tesla) {
                button.setVisible(true);
            }
        } else {
            for (Button button : tesla) {
                button.setVisible(false);
            }
        }
        if(Lincoln.isSelected()){
            for (Button button : lincoln) {
                button.setVisible(true);
            }
        } else {
            for (Button button : lincoln) {
                button.setVisible(false);
            }
        }
        if(Lucid.isSelected()){
            for (Button button : lucid) {
                button.setVisible(true);
            }
        } else {
            for (Button button : lucid) {
                button.setVisible(false);
            }
        }
        if(Mclaren.isSelected()){
            for (Button button : mclaren) {
                button.setVisible(true);
            }
        } else {
            for (Button button : mclaren) {
                button.setVisible(false);
            }
        }
        if(Rivian.isSelected()){
            for (Button button : rivian) {
                button.setVisible(true);
            }
        } else {
            for (Button button : rivian) {
                button.setVisible(false);
            }
        }
        if(Maser.isSelected()){
            for (Button button : maser) {
                button.setVisible(true);
            }
        } else {
            for (Button button : maser) {
                button.setVisible(false);
            }
        }
        if(Cadillac.isSelected()){
            for (Button button : cadillac) {
                button.setVisible(true);
            }
        } else {
            for (Button button : cadillac) {
                button.setVisible(false);
            }
        }
        if(Maserati.isSelected()){
            for (Button button : maserati) {
                button.setVisible(true);
            }
        } else if(!Maserati.isSelected()) {
            for (Button button : maserati) {
                button.setVisible(false);
            }
        }
        if(Genesis.isSelected()){
            for (Button button : genesis) {
                button.setVisible(true);
            }
        } else {
            for (Button button : genesis) {
                button.setVisible(false);
            }
        }

    }

    public void switchToScene1(ActionEvent event) throws IOException {
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("hello-view.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void WhiteLAMBOScene(ActionEvent event) throws IOException {
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("whiteLambo.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void YellowMclarenScene(ActionEvent event) throws IOException {
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("YellowMclaren.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void WhiteFerrariScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("WhiteFerrari.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void RedLucidScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("RedLucid.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void OrangeHummerScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("OrangeHummer.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void GreyHummerScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("GreyHummer.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void BlueMaseratiScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("BlueMaserati.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void BlueHummerScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("BlueHummer.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void BlackLincolnScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("BlackLincoln.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void BlackLamboConvScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("BlackLamborghini(C).fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void BlueCadillacScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("BlueCadillac.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void BlueLamborghiniScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("BlueLamborghini.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void TeslaScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("Tesla.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void GreenMclarenScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("GreenMclaren.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void RedFerrariScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("RedFerrari.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void RedRivianScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("RedRivian.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void WhiteHummerScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("WhiteHummer.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void YellowLamborghiniScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("YellowLamborghini.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void YellowFerrariScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("YellowFerrari.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void WhiteHummerPScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("WhiteHummerPICK.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void RedMercedesScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("RedMercedes.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void RedCadillacScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("RedCadillac.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void GreenLamborghiniScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("GreenLamborghini.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void GoldRollsRoyceScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("GoldRollsRoyce.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void BlueFerrariScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("BlueFerrari.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void BlueAstonScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("BlueAston.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void BlackLamborghiniScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("BlackLamborghini.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void BlackFerrariScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("BlackFerrari.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void BlackMclarenScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("BlackMclaren.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void BlueRivianScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("BlueRivian.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void GoldBMWScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("GoldBMW.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void GreenAstonScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("GreenAston.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void RedAstonScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("RedAston.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void RedMclarenScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("RedMclaren.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void WhiteGenesisScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("WhiteGenesis.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void WhiteMaserScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("WhiteMaser.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void WhiteLucidScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("WhiteLucid.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void WhiteFerrariCScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("WhiteFerrari(C).fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void RedMaseratiScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("RedMaserati.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void OrangeMclarenScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("OrangeMclaren.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void GreyLincolnScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("GreyLincoln.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void BlueMclarenScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("BlueMaclaren.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void BlueLucidScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("BlueLucid.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void BlackMaseratiScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("BlackMaserati.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }
    public void BlackAstonScene(ActionEvent event) throws IOException{
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("BlackAston.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }

    public void Login(ActionEvent event) throws IOException {
        mainScene = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("Login-Purchase.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(mainScene);
        stage.setScene(scene);
        stage.show();
    }

}

