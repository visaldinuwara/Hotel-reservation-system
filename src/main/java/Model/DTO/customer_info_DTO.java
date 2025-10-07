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
    private String Customer_id;
    private String Customer_name;
    private String Phone_Number;
    private String City;
    private String Adress;
}
