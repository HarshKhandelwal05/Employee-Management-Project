package org.codingwallah.em_project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan("org.codingwallah.em_project")  // to scan employeeEntity for making the DB table.
// @EntityScan("org.codingwallah.em_project.EmployeeEntity") 
public class EmProjectApplication {

	public static void main(String[] args) {
		// System.out.println("HEllo");
		SpringApplication.run(EmProjectApplication.class, args);
	}

}
