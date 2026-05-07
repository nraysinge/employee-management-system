package com.tka.may_06;

import java.util.List;
import java.util.Scanner;

public class EmployeeMgtSystemAppn {

	public static void main(String[] args) {

		EmployeeController empOps = new EmployeeController();

		EmployeeDao empDao = new EmployeeDao();

		Scanner sc = new Scanner(System.in);

		// --www.empmsgtsy.com/ index page > home > login > ... > profile > logout
		System.out.println("1> Signup \n2> ViewEmp \n3> UpdateEmp \n4> Delete Emp \n5> Logout");

		// console based appn -->
		boolean running = true;
		while (running) {
			System.out.print("Enter your choice :- ");
			int ch = sc.nextInt();

			switch (ch) {
			case 1:
				Employee emp1 = empOps.getRegistrerPage();
				String msg = empOps.createEmployee(emp1);
				System.out.println(msg);
				break;

			case 2:
				List<Employee> list = empDao.readEmployee();
				for (Employee e : list) {
					System.out.println(e.getEid() + " " + e.getName() + " " + e.getSalary());
				}
				String msg2 = empOps.readEmployee();
				System.out.println(msg2);
				break;

			case 3:
				System.out.print("Enter Emp id to Update:- ");
				int ch3 = sc.nextInt();
				System.out.println("1. Name\n2. Age\n3. Role\n4. Salary");
				System.out.print("Enter the choise :- ");
				int choice = sc.nextInt();
				sc.nextLine();

				Object val = null;
				System.out.print("Enter New Value: ");
				if (choice == 1 || choice == 3)
					val = sc.nextLine();
				else if (choice == 2)
					val = sc.nextInt();
				else if (choice == 4)
					val = sc.nextDouble();

				String msg3 = empOps.updateEmployee(ch3, val, choice);
				System.out.println(msg3);
				break;

			case 4:
				System.out.print("Enter Emp id to delete emp:- ");
				int ch2 = sc.nextInt();
				Employee emp3 = new Employee();
				emp3.setEid(ch2);
				String msg4 = empOps.deleteEmployee(emp3);
				System.out.println(msg4);
				break;

			case 5:
				running = false;
				System.out.println("Thank you for visit");
				break;

			default:
				System.out.println("Invalid choice! Please try again.");
			}
		}
	}
}