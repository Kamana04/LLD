package test;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeMain {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("John", 1, 50000));
        employees.add(new Employee("Jane", 2, 60000));
        employees.add(new Employee("Jack", 3, 70000));

        //Filtering employees above a certain salary using Java Streams
        double thresholdSalary = 60000;
        List<Employee> employeeList = employees.stream().filter(employee -> employee.getSalary()
                > thresholdSalary).collect(Collectors.toUnmodifiableList());

        employeeList.forEach(System.out::println);

        //Finding average salary using Streams

        double averageSalary = employees.stream().mapToDouble(Employee::getSalary).average().orElse(0.0);
        System.out.println("Average salary: " + averageSalary);
    }
}
