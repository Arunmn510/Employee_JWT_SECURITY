package Employee_DTO_jWT.service;
import Employee_DTO_jWT.dto.request.CreateEmployeeRequest;
import Employee_DTO_jWT.dto.response.EmployeeResponse;
import Employee_DTO_jWT.entity.Employee;
import Employee_DTO_jWT.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository repository;

    public EmployeeResponse save(CreateEmployeeRequest request){

         Employee employee = new Employee();

         employee.setName(request.getName());
         employee.setEmail(request.getEmail());
         employee.setPassword(request.getPassword());

         Employee savedEmployee = repository.save(employee);

         EmployeeResponse response = new EmployeeResponse();

         response.setId(savedEmployee.getId());
         response.setName(savedEmployee.getName());
         response.setEmail(savedEmployee.getEmail());

         return  response;


    }

}
