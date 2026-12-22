package zxaryan.java.restapi;

import org.junit.jupiter.api.Test;
import java.util.*;
import java.util.stream.Collectors;


class streamAPI {

    List<Employee> employees = Arrays.asList(
            new Employee(1, "Sneha", "IT", 50000),
            new Employee(2, "Rahul", "HR", 40000),
            new Employee(3, "Amit", "IT", 70000),
            new Employee(4, "Neha", "HR", 45000),
            new Employee(5, "Priya", "Finance", 60000),
            new Employee(6, "Raj", "IT", 80000),
            new Employee(7, "Sneha", "Finance", 20000),
            new Employee(8, "Karan", "Sales", 50000),
            new Employee(9, "Anjali", "Sales", 65000),
            new Employee(10, "Vikram", "IT", 90000)
    );

    @Test
    void getEmployeeNames() {
       List<String> result = employees.stream().map(Employee::getName).collect(Collectors.toList());
        System.out.print(result);
    }

    @Test
    void filterEmployeesBySalary() {
        // Your Stream API code
        List<Employee> result = employees.stream().filter( e->e.getSalary()>50000).collect(Collectors.toList());
        System.out.print(result);

    }

    @Test
    void firstEmployeeByFilter() {
        // Your Stream API code
       Optional<Employee> result =  employees.stream().filter( e->e.getSalary()>50000).findFirst();
        System.out.print(result);

    }

    @Test
    void twoHighestEmployee() {
        // Your Stream API code
        List<Employee> result = employees.stream().sorted(Comparator.comparingInt(el->-1*el.getSalary())).limit(2).toList();
        System.out.print(result);

    }

    @Test
    void sortEmployeesBySalaryAndName() {
        List<Employee> res = employees.stream().sorted((emp1,emp2)->{
            if (emp1.getSalary()>emp2.getSalary()) {
                return 1;
            }
            else if (emp1.getSalary()<emp2.getSalary()) {
                return -1;
            } else {
                return emp1.getName().compareTo(emp2.getName());
            }
        }).collect(Collectors.toList());
        System.out.print(res);
    }

    @Test
    void findHighestPaidEmployee() {
        // Your Stream API code
    }

    @Test
    void findSecondHighestSalary() {
        Integer result= employees.stream().map(Employee::getSalary).distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElseThrow();
        System.out.print(result);
    }

    @Test
    void groupEmployeesByDepartment() {
        // Your Stream API code
    }

    @Test
    void countEmployeesByDepartment() {
        // Your Stream API code
    }

    @Test
    void averageSalaryByDepartment() {
        // Your Stream API code
    }

    @Test
    void totalSalaryByDepartment() {
        // Your Stream API code
    }
}