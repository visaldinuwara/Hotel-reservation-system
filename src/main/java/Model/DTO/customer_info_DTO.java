package Model.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class customer_info_DTO {
    private String Customer_Id;
    private String Customer_Name;
    private String Phone_Number;
    private String City;
    private String Adress;
}
