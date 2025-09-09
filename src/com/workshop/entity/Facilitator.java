package com.workshop.entity;

import java.time.LocalDate;

public class Facilitator {
	private Long id;

    private String name;
    private String expertise;
    private String contactInfo;
    private LocalDate createdAt = LocalDate.now();
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getExpertise() {
		return expertise;
	}
	public void setExpertise(String expertise) {
		this.expertise = expertise;
	}
	public String getContactInfo() {
		return contactInfo;
	}
	public void setContactInfo(String contactInfo) {
		this.contactInfo = contactInfo;
	}
	public LocalDate getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}
	public Facilitator(Long id, String name, String expertise, String contactInfo, LocalDate createdAt) {
		super();
		this.id = id;
		this.name = name;
		this.expertise = expertise;
		this.contactInfo = contactInfo;
		this.createdAt = createdAt;
	}
	public Facilitator() {
		// TODO Auto-generated constructor stub
	}
}
