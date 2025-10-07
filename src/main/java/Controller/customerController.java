package Controller;

import Model.DTO.room_info_DTO;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import Model.DTO.customer_info_DTO;
import java.net.URL;
import java.util.ResourceBundle;


public class customerController implements Initializable {
    public TableView tblCustomerInfo;
    public TableColumn colCustomerId;
    public TableColumn colCustomerName;
    public TableColumn colCustomerPhone;
    public TableColumn colCustomerAddress;
    public TextField txtCustomerId;
    public TextField txtCustomerName;
    public TextField txtCustomerPhone;
    public TextField txtCustomerAddress;
    public TextField txtCustomerCity;
    public TableColumn colCustomerCity;
    public Button btnAddCustomer;
    public Button btnDeleteCustomer;

    ObservableList<customer_info_DTO> customerList= FXCollections.observableArrayList(
            new customer_info_DTO("C001", "Saman", "0777777777","No10,Galle","Galle"),
            new customer_info_DTO("C002", "Kamal", "0888888888","No11,Bandaravela","Bandaravela"),
            new customer_info_DTO("C003", "Ranga", "0999999999","No12,Mathara","Mathara")
    );
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colCustomerId.setCellValueFactory((new PropertyValueFactory<>("Customer_Id")));
        colCustomerName.setCellValueFactory(new PropertyValueFactory<>("Customer_Name"));
        colCustomerPhone.setCellValueFactory(new PropertyValueFactory<>("Phone_Number"));
        colCustomerCity.setCellValueFactory(new PropertyValueFactory<>("City"));
        colCustomerAddress.setCellValueFactory(new PropertyValueFactory<>("Adress"));
        tblCustomerInfo.setItems(customerList);

      }

    public void btnAddCustomer(ActionEvent actionEvent) {
        String cusId=txtCustomerId.getText();
        String cusName=txtCustomerName.getText();
        String pNo=txtCustomerPhone.getText();
        String city= txtCustomerCity.getText();
        String adress=txtCustomerAddress.getText();
        customerList.add(new customer_info_DTO(cusId,cusName,pNo,city,adress));
    }



    public void btnCancelCustomer(ActionEvent actionEvent) {
    }


    public void btnDeleteCustomer(ActionEvent actionEvent) {
        customer_info_DTO selectCustomerInfoData= (customer_info_DTO) tblCustomerInfo.getSelectionModel().getSelectedItem();
        customerList.remove(selectCustomerInfoData);
        tblCustomerInfo.setItems(customerList);
        tblCustomerInfo.refresh();
    }
}
