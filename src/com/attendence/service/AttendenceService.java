package com.attendence.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.attendence.model.Employee;

public class AttendenceService {

	private List<Employee> employeeList = new ArrayList<>();
	private Set<Integer> attendanceSet = new HashSet<>();

	// Add employee
	public void addEmployee(Employee employee) {
		employeeList.add(employee);
		System.out.println("Employee added successfully!");
	}

	// Mark attendance
	public void markAttendance(int employeeId) {
		boolean employeeExists = false;

		for (Employee employee : employeeList) {
			if (employee.getEmployeeId() == employeeId) {
				employeeExists = true;
				break;
			}
		}
		if (employeeExists) {
			if (attendanceSet.add(employeeId)) {
				System.out.println("Attendance marked successfully!");
			} else {
				System.out.println("Employee not found!");
			}
		}
	}

	// Display present employees
	public void displayAttendance() {

		System.out.println("\n===== PRESENT EMPLOYEES =====");

		for (Employee employee : employeeList) {

			if (attendanceSet.contains(employee.getEmployeeId())) {
				System.out.println(employee);
			}
		}
	}

	// Search employee
	public void searchEmployee(int employeeId) {
		for (Employee employee : employeeList) {
			if (employee.getEmployeeId() == employeeId) {
				System.out.println("Employee Found: " + employee);
				return;
			}
		}
		System.out.println("Employee not found!");
	}

	// Remove attendance
	public void removeAttendance(int employeeId) {
		if (attendanceSet.remove(employeeId)) {
			System.out.println("Attendance removed successfully!");
		} else {
			System.out.println("Attendance record not found!");
		}
	}
}
