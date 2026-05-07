package com.tka.may_06;

import java.util.Scanner;

public class EmployeeController {

	EmployeeService service;

	public EmployeeController() {
		service = new EmployeeService();
	}

	// CRUD Operation
	String createEmployee(Employee emp) { // insert query
		boolean isInserted = service.createEmployee(emp);
		if (isInserted) {
			return "Emp is Register Successful";
		}
		return "Register failed";
	}

	String readEmployee() { // read query
		boolean isDataPresent = service.readEmployee();
		if (isDataPresent) {
			return "Emp Detials Found";
		}
		return "Emp Details Not Found";
	}

	String updateEmployee(int id, Object newValue, int choice) { // Update query
		boolean isUpdate = service.updateEmployee(id, newValue, choice);
		if (isUpdate) {
			return "Emp Update Successful";
		}
		return "Emp Update failed";
	}

	String deleteEmployee(Employee emp) { // delete query
		boolean isDelete = service.deleteEmployee(emp);
		if (isDelete) {
			return "Emp delete Successful";
		}
		return "Emp delete failed! Emp not found in list";
	}

	public Employee getRegistrerPage() {
		System.out.println("Register Employee Page is opened...");
		System.out.println("Enter the details");
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Eid :- ");
		int id = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter Name :- ");
		String name = sc.nextLine();

		System.out.print("Enter age :- ");
		int ag = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter Role ");
		String rol = sc.next();

		System.out.print("Enter Salary :- ");
		double sal = sc.nextDouble();

		Employee emp = new Employee();

		emp.setEid(id);
		emp.setName(name);
		emp.setAge(ag);
		emp.setRole(rol);
		emp.setSalary(sal);

		return emp;
	}

}
