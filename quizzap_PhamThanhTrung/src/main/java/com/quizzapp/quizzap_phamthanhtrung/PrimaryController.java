package com.quizzapp.quizzap_phamthanhtrung;

import com.ptt.utils.MyAlertSingleton;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import com.ptt.utils.themes.ThemeTypes;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;

public class PrimaryController implements Initializable{
    @FXML private ComboBox<ThemeTypes> cbThemes;
    
      @Override
    public void initialize(URL url, ResourceBundle rb) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public void practice(ActionEvent e){
        MyAlertSingleton.getInstance().showMsG("[practice] Comming soon...");
    }
   public void exam(ActionEvent e){
         MyAlertSingleton.getInstance().showMsG("[exam] Comming soon...");
    } 

  
}