package Employee_DTO_jWT.dto.request;

import lombok.Data;

@Data
public class LoginRequest {

    private String email;
    private String password;
}
