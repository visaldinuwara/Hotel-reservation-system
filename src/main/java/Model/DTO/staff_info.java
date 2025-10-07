package Model.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class staff_info {
    private String staff_id;
    private String staff_name;
    private String role;
    private String email;
    private String phone_number;
    private String salary;

}
