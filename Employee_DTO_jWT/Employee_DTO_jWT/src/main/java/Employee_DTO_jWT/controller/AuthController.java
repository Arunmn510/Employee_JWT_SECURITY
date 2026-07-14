package Employee_DTO_jWT.controller;

import Employee_DTO_jWT.dto.request.LoginRequest;
import Employee_DTO_jWT.dto.request.RegisterRequest;
import Employee_DTO_jWT.dto.response.LoginResponse;
import Employee_DTO_jWT.service.AuthService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service){
        this.service = service;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest req){

        return service.register(req);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest req){

        return service.login(req);

    }

}
