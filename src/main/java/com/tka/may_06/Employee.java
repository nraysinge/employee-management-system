package com.tka.may_06;

public class Employee {

	private int eid;
	private String name;
	private int age;
	private String role;
	private double salary;

	public Employee() {
		super();
	}

	public Employee(int eid, String name, int age, String role, double salary) {
		super();
		this.eid = eid;
		this.name = name;
		this.age = age;
		this.role = role;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", name=" + name + ", age=" + age + ", role=" + role + ", salary=" + salary
				+ "]";
	}

	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

}
