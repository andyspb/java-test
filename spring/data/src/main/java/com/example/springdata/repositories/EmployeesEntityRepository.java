package com.example.springdata.repositories;

import com.example.springdata.model.Employees;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeesEntityRepository extends ParentEntityRepository <Employees> {
}
