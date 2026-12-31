package com.example.springdata.repositories;

import java.util.List;

public interface CustomizedEmployees<T> {

    void delete(T entity);

    List<T> getEmployeesMaxSalary();

}
