package com.workshop.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.workshop.entity.Employee;
import com.workshop.entity.Facilitator;
import com.workshop.entity.Participation;
import com.workshop.entity.Workshop;

public class WorkshopImpl implements WorkshopDAO {

	@Override
	public Workshop getWorkshopReport(int workshopId, Connection connection) {
		 Workshop workshop = null;

	        try {
	            // Get workshop details
	            PreparedStatement ps = connection.prepareStatement(
	                    "SELECT * FROM workshop WHERE id = ?");
	            ps.setLong(1, workshopId);
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                workshop = new Workshop();
	                workshop.setId(rs.getLong("id"));
	                workshop.setTitle(rs.getString("title"));
	                workshop.setTopic(rs.getString("topic"));
	                workshop.setDate(rs.getDate("date").toLocalDate());
	                workshop.setDuration(rs.getInt("duration"));
	                workshop.setMode(rs.getString("mode"));
	                workshop.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime().toLocalDate());

	            }

	            if (workshop == null) {
	                return null;
	            }

	           
	            PreparedStatement psFac = connection.prepareStatement(
	                    "SELECT f.* FROM facilitator f " +
	                    "INNER JOIN workshop_facilitator wf ON f.id = wf.facilitator_id " +
	                    "WHERE wf.workshop_id = ?");
	            psFac.setLong(1, workshopId);
	            ResultSet rsFac = psFac.executeQuery();
	            List<Facilitator> facilitators = new ArrayList<>();
	            while (rsFac.next()) {
	                Facilitator f = new Facilitator();
	                f.setId(rsFac.getLong("id"));
	                f.setName(rsFac.getString("name"));
	                f.setExpertise(rsFac.getString("expertise"));
	                f.setContactInfo(rsFac.getString("contact_info"));
	                f.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime().toLocalDate());

	                facilitators.add(f);
	            }

	            //Get participants
	            PreparedStatement psPart = connection.prepareStatement(
	                    "SELECT e.first_name, e.last_name, p.attendance_status, " +
	                    "p.feedback_score, p.feedback_comments " +
	                    "FROM participation p " +
	                    "INNER JOIN employee e ON e.id = p.employee_id " +
	                    "WHERE p.workshop_id = ?");
	            psPart.setLong(1, workshopId);
	            ResultSet rsPart = psPart.executeQuery();
	            List<Participation> participants = new ArrayList<>();
	            while (rsPart.next()) {
	                Employee emp = new Employee();
	                emp.setFirstName(rsPart.getString("first_name"));
	                emp.setLastName(rsPart.getString("last_name"));

	                Participation part = new Participation();
	                part.setEmployee(emp);
	                part.setAttendanceStatus(rsPart.getString("attendance_status"));
	                part.setFeedbackScore(rsPart.getInt("feedback_score"));
	                part.setFeedbackComments(rsPart.getString("feedback_comments"));

	                participants.add(part);
	            }
	            workshop.setFacilitators(facilitators);
	            workshop.setParticipants(participants);

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }

	        return workshop;
	}

}
