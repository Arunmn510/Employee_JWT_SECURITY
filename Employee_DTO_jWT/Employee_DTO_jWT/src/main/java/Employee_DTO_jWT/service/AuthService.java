package Employee_DTO_jWT.service;

import Employee_DTO_jWT.commonSecurity.JwtUtil.JwtUtil;
import Employee_DTO_jWT.dto.request.LoginRequest;
import Employee_DTO_jWT.dto.request.RegisterRequest;
import Employee_DTO_jWT.dto.response.LoginResponse;
import Employee_DTO_jWT.entity.Employee;
import Employee_DTO_jWT.repository.EmployeeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final EmployeeRepository repository;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    @Autowired
    public AuthService(
            EmployeeRepository repository,
            PasswordEncoder encoder,
            JwtUtil jwtUtil) {

        this.repository = repository;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }

    public String register(RegisterRequest req) {

        Employee emp = new Employee();

        emp.setName(req.getName());
        emp.setEmail(req.getEmail());
        emp.setPassword(encoder.encode(req.getPassword()));

        repository.save(emp);

        return "REGISTERED";
    }

    public LoginResponse login(LoginRequest req) {

        Employee emp = repository
                .findByEmail(req.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("USER NOT FOUND"));

        if (encoder.matches(
                req.getPassword(),
                emp.getPassword())) {

            String token = jwtUtil.generateToken(emp.getEmail());

            return new LoginResponse(token);
        }

        throw new RuntimeException(
                "INVALID PASSWORD");
    }
}