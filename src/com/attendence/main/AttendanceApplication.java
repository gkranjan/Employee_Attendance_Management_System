package com.attendence.main;

import java.util.Scanner;

import com.attendence.model.Employee;
import com.attendence.service.AttendenceService;

public class AttendanceApplication {

	static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		AttendenceService service = new AttendenceService();

		while (true) {
			System.out.println("\n===== EMPLOYEE ATTENDANCE SYSTEM =====");
			System.out.println("1. Add Employee");
			System.out.println("2. Mark Attendance");
			System.out.println("3. Display Attendance");
			System.out.println("4. Search Employee");
			System.out.println("5. Remove Attendance");
			System.out.println("6. Exit");

			System.out.print("Enter your choice: ");
			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				System.out.println("Enter Employee ID: ");
				int id = sc.nextInt();

				sc.nextLine();

				System.out.println("Enter Employee Name: ");
				String name = sc.nextLine();

				System.out.println("Enter Department: ");
				String department = sc.nextLine();

				Employee employee = new Employee(id, name, department);
				service.addEmployee(employee);
				break;

			case 2:
				System.out.println("Enter Employee ID: ");
				int attendanceId = sc.nextInt();
				service.markAttendance(attendanceId);
				break;

			case 3:
				service.displayAttendance();
				break;
			case 4:
				System.out.println("Enter Employee ID: ");
				int searchId = sc.nextInt();
				service.searchEmployee(searchId);
				break;
			case 5:
				System.out.println("Enter Employee ID: ");
				int removeId = sc.nextInt();

				service.removeAttendance(removeId);
				break;

			case 6:
				System.out.println("Application Closed!");
				sc.close();
				return;
			default:
				System.out.println("Invalid Choice!");

			}
		}
	}

}
