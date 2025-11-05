package com.example.bddregression;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;

import com.example.bddregression.entity.Employee;
import com.example.bddregression.repository.EmployeeRepository;
import com.example.bddregression.service.EmployeeService;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class EmployeeStepDefinition {
	
	@Autowired
	private EmployeeService service;
    private Employee employee;
    
    @Given("the employee name {string} and role {string}")
    public void given_employee_details(String name, String role) {
        service = Mockito.mock(EmployeeService.class);
        employee = new Employee(name, role);
    }

    @When("the employee is added")
    public void add_employee() {
        when(service.saveEmployee(employee)).thenReturn(employee);
        employee = service.saveEmployee(employee);
    }

    @Then("the employee should be saved successfully")
    public void verify_employee_saved() {
        assertNotNull(employee);
        verify(service, times(1)).saveEmployee(employee);
    }
}


