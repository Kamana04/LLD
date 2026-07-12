package MeetingRoomReservation.service;

import MeetingRoomReservation.domain.Employee;
import MeetingRoomReservation.repository.EmployeeRepository;

import java.util.Optional;

public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public void addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee can not be null");
        }
        employeeRepository.save(employee);

    }

    @Override
    public Employee getEmployee(String employeeId) {
        if (employeeId == null || employeeId.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee id can not be null or empty");
        }
        return employeeRepository.findById(employeeId).orElse(null);
    }
}
