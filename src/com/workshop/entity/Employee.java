package com.workshop.entity;

import java.time.LocalDate;

public class Employee {
	private Long id;
    private String firstName;    
    private String lastName;
    private LocalDate dob;
    private Department department;
    private LocalDate createdAt = LocalDate.now();
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public LocalDate getDob() {
		return dob;
	}
	public void setDob(LocalDate dob) {
		this.dob = dob;
	}
	public Department getDepartment() {
		return department;
	}
	public void setDepartment(Department department) {
		this.department = department;
	}
	public LocalDate getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}
	public Employee(Long id, String firstName, String lastName, LocalDate dob, Department department,
			LocalDate createdAt) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.dob = dob;
		this.department = department;
		this.createdAt = createdAt;
	}
	public Employee() {
		// TODO Auto-generated constructor stub
	}
}
