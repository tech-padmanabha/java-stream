package com.store;

import java.time.LocalDate;

public record Employee(String name, long employeeId, double salary, long departmentId, long manager, LocalDate dateOfJoin) {}
