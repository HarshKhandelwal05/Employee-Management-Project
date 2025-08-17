package org.codingwallah.em_project;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data // for getter and setter
@Entity // to show this is entity and make its object in IOC
@Table(name = "emp_db") // give the table name
public class EmployeeEntity {

    @Id // for primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // to automatic generate id now we can't give id manually
    private Long id;

    private String name;
    private String phone;
    private String email;
}
