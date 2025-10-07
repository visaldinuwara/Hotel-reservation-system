package Controller;
import Model.DTO.room_info_DTO;
import javafx.beans.Observable;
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

public class roomInfoController implements Initializable {
    public Button btnReload;
    public TextField txtRoomId;
    public TextField txtRoomType;
    public TextField txtRoomDescription;
    public TextField txtRoomPrice;
    public Button btnAdd;
    public Button btnCancel;
    public Button btnSelect;
    @FXML
    private TableColumn<?, ?> colmRoomDescription;

    @FXML
    private TableColumn<?, ?> colmRoomId;

    @FXML
    private TableColumn<?, ?> colmRoomPrice;

    @FXML
    private TableColumn<?, ?> colmRoomType;

    @FXML
    private TableView<room_info_DTO> tblForInfo;

    ObservableList<room_info_DTO>objArray= FXCollections.observableArrayList(
        new room_info_DTO("R001", "Single", "RoomAssistance",1200.0),
        new room_info_DTO("R002", "Single", "RoomAssistance",1200.0),
        new room_info_DTO("R003", "Single", "RoomAssistance",1200.0)
        );


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colmRoomId.setCellValueFactory(new PropertyValueFactory<>("roomId"));
        colmRoomType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colmRoomDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        colmRoomPrice.setCellValueFactory(new PropertyValueFactory<>("roomPrice"));
        tblForInfo.setItems(objArray);

        tblForInfo.getSelectionModel().selectedItemProperty().addListener((observableValue, roomInfoDto, t1) -> {

            if (t1 != null) {
                txtRoomId.setText(t1.getRoomId());
                txtRoomDescription.setText(t1.getDescription());
                txtRoomType.setText(t1.getType());
                txtRoomPrice.setText(String.valueOf(t1.getRoomPrice()));


            }
        });


}

    public void btnAdd(ActionEvent actionEvent) {
        String roomId=txtRoomId.getText();
        String type=txtRoomType.getText();
        String descrip=txtRoomDescription.getText();
        double roomPrize= Double.parseDouble(txtRoomPrice.getText());
        objArray.add(new room_info_DTO(roomId,type,descrip,roomPrize));
    }

    public void btnRemove(ActionEvent actionEvent) {
        room_info_DTO selectRoomInfoData=tblForInfo.getSelectionModel().getSelectedItem();
        objArray.remove(selectRoomInfoData);
        tblForInfo.setItems(objArray);
        tblForInfo.refresh();
    }
}
