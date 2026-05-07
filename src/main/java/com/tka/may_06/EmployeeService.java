package com.tka.may_06;

import java.util.List;

public class EmployeeService {

	EmployeeDao dao;

	public EmployeeService() {
		dao = new EmployeeDao();
	}

	public boolean createEmployee(Employee emp) {
		int rows = dao.insertEmployee(emp);
		if (rows > 0)
			return true;
		return false;
	}

	public boolean readEmployee() {
		List<Employee> rows = dao.readEmployee();
		if (rows != null && rows.size() > 0)
			return true;
		return false;
	}

	public boolean updateEmployee(int id, Object newValue, int choice) {
		if (id <= 0 || newValue == null) {
			return false;
		}
		int rowsAffected = dao.updateEmployee(id, newValue, choice);
		return rowsAffected > 0;
	}

	public boolean deleteEmployee(Employee emp) {
		if (emp == null || emp.getEid() <= 0) {
			return false;
		}
		int rowsAffected = dao.deleteEmployee(emp);
		return rowsAffected > 0;
	}
}
