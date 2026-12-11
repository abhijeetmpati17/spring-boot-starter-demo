package com.example.demo.controller;

import com.example.demo.EmployeeDTO.EmployeeDTO;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/emp/v1")
public class EmployeeController {

    @GetMapping("/")
    public String getEmployee(){
        return "Employee Returned : 5";
    }

    //Path Variable Use
    @GetMapping("/get/{empId}")
    public EmployeeDTO getEmployeeById(@PathVariable(name = "empId") int employeeId){
        EmployeeDTO employeeDTO = new EmployeeDTO("Abhijeet", 25, 20000,employeeId );
        return employeeDTO;
    }

    //query Param - (Non nessesory url fields)
    @GetMapping("/query")
    public String getEmployeeSortAndArrange(@RequestParam(required = false) String sortBy, @RequestParam int pageSize){

        return "SortBy  - " + sortBy + "  pageSize  - " + pageSize;

    }
}
