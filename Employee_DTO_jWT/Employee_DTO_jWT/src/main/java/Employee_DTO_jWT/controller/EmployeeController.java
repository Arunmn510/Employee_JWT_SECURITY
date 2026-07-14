package Employee_DTO_jWT.controller;

import Employee_DTO_jWT.dto.request.CreateEmployeeRequest;
import Employee_DTO_jWT.dto.response.EmployeeResponse;
import Employee_DTO_jWT.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employeesLogin")
public class EmployeeController {

    @Autowired
    EmployeeService service;

    @PostMapping("/employees")
    public EmployeeResponse save(@RequestBody CreateEmployeeRequest request){
        return service.save(request);
    }

    @GetMapping("/getemployees")
    public String getEmployees(){
        return "hi";

    }


}