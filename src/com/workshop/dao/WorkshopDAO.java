package com.workshop.dao;

import java.sql.Connection;

import com.workshop.entity.Workshop;

public interface WorkshopDAO {
	public Workshop getWorkshopReport(int workshopId, Connection connection);
}
