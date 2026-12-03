package com.basics.intermediate;

import com.store.DBStore;
import com.store.Department;
import com.store.Employee;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class BasicMapUse {
    public static void main(String[] args) {
        List<Department> departments = DBStore.getDepartments();
        List<Employee> employees = DBStore.getEmployees();
        // Only, if we want the get the department names
        departments.stream() // Stream initialization
                /*
                *  Apply each element of the stream and returns new stream with mapped data
                * */
                .map(Department::departmentName) // Intermediate operation
                .forEach(System.out::println); // Terminate operation
/* Use of mapMulti
* you can emit 0 elements (filtering), 1 element (mapping), or multiple elements (flattening)
* in a single pass without creating intermediate Stream objects
* */
        employees.stream()
                .<String>mapMulti((emp,consumer)->{
                    if(emp.salary() >= 3000.0d){
                        consumer.accept(emp.name()+": (HIGH EARNER)");
                    }
                })
                .forEach(System.out::println); // Terminate operation

        // use of flatMap
        Map<Long, List<Employee>> mapCollect = employees.stream().collect(Collectors.groupingBy(Employee::departmentId));
        mapCollect.values().stream()
                .flatMap(List::stream)// here we are flat doing
                .map(Employee::name)
                .forEach(System.out::println);

        System.out.println(mapCollect);
    }
}
