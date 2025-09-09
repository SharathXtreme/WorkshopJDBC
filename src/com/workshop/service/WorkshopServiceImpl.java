package com.workshop.service;

import java.sql.Connection;

import com.workshop.dao.WorkshopDAO;
import com.workshop.dao.WorkshopImpl;
import com.workshop.entity.Workshop;
import com.workshop.dbconnection.*;

public class WorkshopServiceImpl implements WorkshopService {

    private WorkshopDAO workshopDAO;

    public WorkshopServiceImpl() {
        this.workshopDAO = new WorkshopImpl();
    }

    @Override
    public Workshop getWorkshopReport(int workshopId) {
        Workshop workshop = null;
        try (Connection connection = DbConnection.getConnection()) {
            workshop = workshopDAO.getWorkshopReport(workshopId, connection);

            if (workshop != null) {
          
                System.out.println("Workshop Report:");
                System.out.println("ID: " + workshop.getId());
                System.out.println("Title: " + workshop.getTitle());
                System.out.println("Topic: " + workshop.getTopic());
                System.out.println("Date: " + workshop.getDate());
                System.out.println("Duration: " + workshop.getDuration());
                System.out.println("Mode: " + workshop.getMode());
                System.out.println("Facilitators:");
                workshop.getFacilitators().forEach(f ->
                        System.out.println(" - " + f.getName() + " (" + f.getExpertise() + ")")
                );
                System.out.println("Participants:");
                workshop.getParticipants().forEach(p ->
                        System.out.println(" - " + p.getEmployee().getFirstName() + " " +
                                           p.getEmployee().getLastName() +
                                           " | Attendance: " + p.getAttendanceStatus() +
                                           " | Feedback: " + p.getFeedbackScore())
                );
            } else {
                System.out.println("No workshop found with ID " + workshopId);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return workshop;
    }
}
