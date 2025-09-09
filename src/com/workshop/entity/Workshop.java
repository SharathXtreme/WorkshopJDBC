package com.workshop.entity;

import java.time.LocalDate;
import java.util.List;

public class Workshop {
	private Long id;
    private String title;
    private String topic;
    private LocalDate date;
    private Integer duration; 
    private String mode;      
    private LocalDate createdAt = LocalDate.now();
    private List<Facilitator> facilitators;
    private List<Participation> participants;
	public Workshop(Long id, String title, String topic, LocalDate date, Integer duration, String mode,
			LocalDate createdAt, List<Facilitator> facilitators, List<Participation> participants) {
		super();
		this.id = id;
		this.title = title;
		this.topic = topic;
		this.date = date;
		this.duration = duration;
		this.mode = mode;
		this.createdAt = createdAt;
		this.facilitators = facilitators;
		this.participants = participants;
	}
	public Workshop() {
		// TODO Auto-generated constructor stub
	}
	public List<Facilitator> getFacilitators() {
		return facilitators;
	}
	public void setFacilitators(List<Facilitator> facilitators) {
		this.facilitators = facilitators;
	}
	public List<Participation> getParticipants() {
		return participants;
	}
	public void setParticipants(List<Participation> participants) {
		this.participants = participants;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getTopic() {
		return topic;
	}
	public void setTopic(String topic) {
		this.topic = topic;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public Integer getDuration() {
		return duration;
	}
	public void setDuration(Integer duration) {
		this.duration = duration;
	}
	public String getMode() {
		return mode;
	}
	public void setMode(String mode) {
		this.mode = mode;
	}
	public LocalDate getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}
	
}
