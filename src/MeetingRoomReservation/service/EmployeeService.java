package MeetingRoomReservation.service;

import MeetingRoomReservation.domain.Employee;

import java.util.Optional;

public interface EmployeeService {

    void addEmployee(Employee employee);

    Employee getEmployee(String employeeId);
}
