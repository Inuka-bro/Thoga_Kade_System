package controller;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.entity.Student;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class RegistationFormController implements Initializable{

    Stage stage=new Stage();
    public Button btnViewDetails;
    ObservableList<String> courseList= FXCollections.observableArrayList(
                "Maths",
                "IT",
                "English"
    );
    ArrayList<Student> studentArrayList=new ArrayList<>();




    @FXML
    private RadioButton btnFemale;

    @FXML
    private RadioButton btnMale;

    @FXML
    private Button btnReset;

    @FXML
    private Button btnSubmit;

    @FXML
    public ComboBox<String> cmbCourse;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtFullname;


    @FXML
    void btnResetAction(ActionEvent event) {
        txtFullname.setText("");
        txtEmail.setText("");

    }

    @FXML
    void btnSubmitAction(ActionEvent event) {
        String name=txtFullname.getText();
        String email=txtEmail.getText();
        String gender=genderValidation();
        String course= cmbCourse.getValue();

        Student student=new Student(name,email,gender,course);

        studentArrayList.add(student);
        System.out.println(student);
    }
    String genderValidation(){
        if(btnMale.isSelected()){
            return "Male";
        }
        return "Female";
    }


    ToggleGroup toggleGroup=new ToggleGroup();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        btnFemale.setToggleGroup(toggleGroup);
        btnMale.setToggleGroup(toggleGroup);
        cmbCourse.setItems(courseList);
    }


    public void btnViewDetailsAction(ActionEvent actionEvent) {
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/tableView_form.fxml"))));
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
