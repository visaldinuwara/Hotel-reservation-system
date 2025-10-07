package Controller;

import Model.DTO.staff_info;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class staffInfoController implements Initializable {

    public Button btnRemoveStaff;
    @FXML
    private Button btnAddStaff;

    @FXML
    private Button btnCancelStaff;

    @FXML
    private Button btnSelectStaff;

    @FXML
    private TableColumn<?, ?> colEmail;

    @FXML
    private TableColumn<?, ?> colPhoneNumber;

    @FXML
    private TableColumn<?, ?> colRole;

    @FXML
    private TableColumn<?, ?> colSalary;

    @FXML
    private TableColumn<?, ?> colStaffId;

    @FXML
    private TableColumn<?, ?> colStaffName;

    @FXML
    private TableView<staff_info> tblStaffInfo;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtPhoneNumber;

    @FXML
    private TextField txtRole;

    @FXML
    private TextField txtSalary;

    @FXML
    private TextField txtStaffId;

    @FXML
    private TextField txtStaffName;

    ObservableList<staff_info> staffArray= FXCollections.observableArrayList(
           new staff_info("S001", "aa", "RoomAssistance", "aa@example.com", "0771234567", "1200.0"),
           new staff_info("S002", "bb", "RoomAssistance", "bb@example.com", "0772345678", "1200.0"),
           new staff_info("S003", "cc", "RoomAssistance", "cc@example.com", "0773456789", "1200.0")
    );



    public void btnAddStaff(ActionEvent actionEvent) {
        String staffId=txtStaffId.getText();
        String staffName=txtStaffName.getText();
        String staffRole=txtRole.getText();
        String staffEmail=txtEmail.getText();
        String staffPhone=txtPhoneNumber.getText();
        String staffSalary=txtSalary.getText();
        staffArray.add(new staff_info(staffId,staffName,staffRole,staffEmail,staffPhone,staffSalary));
    }

    public void btnRemoveStaff(ActionEvent actionEvent) {
        staff_info selectStaffInfoData=tblStaffInfo.getSelectionModel().getSelectedItem();
        staffArray.remove(selectStaffInfoData);
        tblStaffInfo.setItems(staffArray);
        tblStaffInfo.refresh();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colStaffId.setCellValueFactory(new PropertyValueFactory<>("staff_id"));
        colStaffName.setCellValueFactory(new PropertyValueFactory<>("staff_name"));
        colRole.setCellValueFactory(new PropertyValueFactory<>("role"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhoneNumber.setCellValueFactory(new PropertyValueFactory<>("phone_number"));
        colSalary.setCellValueFactory(new PropertyValueFactory<>("salary"));
        tblStaffInfo.setItems(staffArray);
    }
}
