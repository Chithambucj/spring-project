Feature: Employee Management

  Scenario: Add a new employee
    Given the employee name "Alice" and role "Developer"
    When the employee is added
    Then the employee should be saved successfully
    
