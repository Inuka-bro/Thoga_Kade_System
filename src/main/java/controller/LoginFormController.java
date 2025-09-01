package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.Objects;

public class LoginFormController extends Component {

    @FXML
    private Button btnLogin;

    @FXML
    private TextField txtPassword;

    @FXML
    private TextField txtUsername;

    Stage stage=new Stage();

    @FXML
    void btnLoginAction(ActionEvent event) {

        if(txtPassword.getText().equals("1234") && txtUsername.getText().equals("admin")){
            try {
                stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/registation_form.fxml"))));
                stage.show();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        }
        else{
            JOptionPane.showConfirmDialog(this,"Incorrect Password and Username");
        }
//        else if(txtUsername.getText()!="admin"){
//            JOptionPane.showConfirmDialog(this,"Incorrect Username");
//        }
//        else if(txtPassword.getText()!="1234"){
//            JOptionPane.showConfirmDialog(this,"Incorrect Password");
//        }



    }

}
