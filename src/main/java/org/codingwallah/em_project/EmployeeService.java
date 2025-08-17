package org.codingwallah.em_project;

import java.util.List;

public interface EmployeeService {
    
    // read  //Get
    List<Employee> readEmployees();

    Employee readEmployee(Long id);
    
    // create //Post
    String createEmployee(Employee employee);

    //update //Put
    String updateEmployee(Long id , Employee employee);

    // delete
    boolean deleteEmployee(Long id);

    
}
