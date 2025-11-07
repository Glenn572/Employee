package com.example.employee.infra.adapters.in;


import com.example.employee.domain.model.Employee;
import com.example.employee.domain.service.EmployeeService;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService= employeeService;
    }

    @PostMapping
    public void saveEmployee(@RequestBody Employee employee){
        this.employeeService.publishEmployee(employee);
    }

    @GetMapping("/{name}")
    public Employee findEmployeeByName(@PathVariable String name){
        return employeeService.findByEmployeeName(name);
    }

    @GetMapping("/exams")
    public List<Employee> findEmployeeByExamName(@RequestParam(name = "exam") String name){
        return employeeService.findByExamName(name);
    }

    @GetMapping("/rate")
//    @RateLimiter(name = "testApi",fallbackMethod = "rateLimitingFallback")
    public String rateLimiting(){
        return "Working well";
    }

    public String rateLimitingFallback(Throwable throwable){
        return "Max 5 requests per second";
    }


}
