package Model.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class room_info_DTO {
    private String roomId;
    private String type;
    private String description;
    private double roomPrice;


}
