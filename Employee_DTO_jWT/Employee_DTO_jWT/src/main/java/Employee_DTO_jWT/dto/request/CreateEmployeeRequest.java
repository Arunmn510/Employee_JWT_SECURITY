package Employee_DTO_jWT.dto.request;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateEmployeeRequest {

    private String name;

    private String email;

    private String password;

}