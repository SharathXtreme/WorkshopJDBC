package com.workshop.entity;

import java.time.LocalDate;

public class Department {
	private int id;
	private String name;
	private LocalDate createdAt = LocalDate.now();
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public LocalDate getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}
	public Department(int id, String name, LocalDate createdAt) {
		super();
		this.id = id;
		this.name = name;
		this.createdAt = createdAt;
	}
}
