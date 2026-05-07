package com.tka.may_06;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDao {

	Connection cn;
	PreparedStatement pst;
	Statement st;
	ResultSet rs;
	String query;

	public int insertEmployee(Employee emp) {
		cn = MyDbConfg.getConnection();
		query = "insert into employee2 values(?,?,?,?,?)";
		try {
			pst = cn.prepareStatement(query);

			pst.setInt(1, emp.getEid());
			pst.setString(2, emp.getName());
			pst.setInt(3, emp.getAge());
			pst.setString(4, emp.getRole());
			pst.setDouble(5, emp.getSalary());

			int rows = pst.executeUpdate();
			return rows;

		} catch (Exception e) {
			System.out.println(e);
		}
		return 0;
	}

	public List<Employee> readEmployee() {
		List<Employee> list = new ArrayList<>();
		query = "select * from employee2";
		try {
			cn = MyDbConfg.getConnection();
			st = cn.createStatement();
			rs = st.executeQuery(query);
			while (rs.next()) {
				Employee emp = new Employee(rs.getInt("Eid"), rs.getString("Name"), rs.getInt("age"),
						rs.getString("Role"), rs.getDouble("Salary"));
				list.add(emp);
			}

		} catch (Exception e) {
			System.out.println(e);
		}
		return list;
	}

	public int updateEmployee(int id, Object newValue, int choice) {
		String columnName = "";
		switch (choice) {
		case 1:
			columnName = "name";
			break;
		case 2:
			columnName = "age";
			break;
		case 3:
			columnName = "role";
			break;
		case 4:
			columnName = "salary";
			break;
		default:
			return 0;
		}
		query = "update employee2 set  " + columnName + "=? where eid=?";
		int rowsAffected = 0;
		try {
			cn = MyDbConfg.getConnection();
			pst = cn.prepareStatement(query);

			pst.setObject(1, newValue);
			pst.setInt(2, id);

			rowsAffected = pst.executeUpdate();
			System.out.println("Updated");

		} catch (Exception e) {
			System.out.println(e);
		}
		return rowsAffected;
	}

	public int deleteEmployee(Employee emp) {
		int rowAffected = 0;
		query = "delete from employee2 where eid=?";
		try {
			cn = MyDbConfg.getConnection();
			pst = cn.prepareStatement(query);
			pst.setInt(1, emp.getEid());
			rowAffected = pst.executeUpdate();
		} catch (Exception e) {
			System.out.println(e);
		}
		return rowAffected;
	}

}

/*
 * public int updateEmployee(Employee emp) { query =
 * "update employee2 set salary=? where eid=?";
 * 
 * try { cn = MyDbConfg.getConnection(); pst = cn.prepareStatement(query);
 * 
 * pst.setDouble(1, emp.getSalary()); pst.setInt(2, emp.getEid());
 * 
 * pst.executeUpdate(); System.out.println("Updated");
 * 
 * } catch (Exception e) { System.out.println(e); } return 0; }
 */
