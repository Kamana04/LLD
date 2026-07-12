package MeetingRoomReservation.repository;

import MeetingRoomReservation.domain.Employee;

import java.util.Optional;

public interface EmployeeRepository {
    Employee save(Employee employee);
    Optional<Employee> findById(String employeeId);
}
