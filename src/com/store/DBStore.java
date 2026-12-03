package com.store;

import java.time.LocalDate;
import java.util.List;

public class DBStore {

    public static List<Department> getDepartments() {
        return List.of(
                new Department(10L, "ACCOUNTING"),
                new Department(20L, "RESEARCH"),
                new Department(30L, "SALES"),
                new Department(40L, "OPERATIONS")
        );
    }

    public static List<Employee> getEmployees() {
        return List.of(
                // Top-level executive (0L represents no manager / NULL in Oracle EMP)
                new Employee("KING",   7839L, 5000.0, 10L, 0L,    LocalDate.of(1981, 11, 17)),

                // Managers
                new Employee("JONES",  7566L, 2975.0, 20L, 7839L, LocalDate.of(1981, 4, 2)),
                new Employee("BLAKE",  7698L, 2850.0, 30L, 7839L, LocalDate.of(1981, 5, 1)),
                new Employee("CLARK",  7782L, 2450.0, 10L, 7839L, LocalDate.of(1981, 6, 9)),

                // Analysts
                new Employee("SCOTT",  7788L, 3000.0, 20L, 7566L, LocalDate.of(1987, 4, 19)),
                new Employee("FORD",   7902L, 3000.0, 20L, 7566L, LocalDate.of(1981, 12, 3)),

                // Salesmen
                new Employee("ALLEN",  7499L, 1600.0, 30L, 7698L, LocalDate.of(1981, 2, 20)),
                new Employee("TURNER", 7844L, 1500.0, 30L, 7698L, LocalDate.of(1981, 9, 8)),
                new Employee("WARD",   7521L, 1250.0, 30L, 7698L, LocalDate.of(1981, 2, 22)),
                new Employee("MARTIN", 7654L, 1250.0, 30L, 7698L, LocalDate.of(1981, 9, 28)),

                // Clerks
                new Employee("MILLER", 7934L, 1300.0, 10L, 7782L, LocalDate.of(1982, 1, 23)),
                new Employee("ADAMS",  7876L, 1100.0, 20L, 7788L, LocalDate.of(1987, 5, 23)),
                new Employee("JAMES",  7900L, 950.0,  30L, 7698L, LocalDate.of(1981, 12, 3)),
                new Employee("SMITH",  7369L, 800.0,  20L, 7902L, LocalDate.of(1980, 12, 17))
        );
    }
}