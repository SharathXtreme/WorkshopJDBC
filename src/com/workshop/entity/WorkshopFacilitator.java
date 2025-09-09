package com.workshop.entity;

public class WorkshopFacilitator {
	private Long id;
    private Workshop workshop;
    private Facilitator facilitator;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Workshop getWorkshop() {
		return workshop;
	}
	public void setWorkshop(Workshop workshop) {
		this.workshop = workshop;
	}
	public Facilitator getFacilitator() {
		return facilitator;
	}
	public void setFacilitator(Facilitator facilitator) {
		this.facilitator = facilitator;
	}
}
