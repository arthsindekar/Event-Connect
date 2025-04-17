package model.DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Event;
import model.EventOrganizer;
import model.User;
import model.Venue;

public class EventDAO {


  public List<Event> getAudienceEvents(User audience) {
    Connection conn = null;
    List<Event> events = new ArrayList<>();
    try {
      conn = DatabaseUtil.getConnection();
      CallableStatement cstmt = conn.prepareCall("{CALL display_audience_events(?)}");
      cstmt.setString(1, audience.getUsername());
      ResultSet rs = cstmt.executeQuery();
      while (rs.next()) {
        Venue venue = new Venue(-1, rs.getString("venue_name"),-1, "", null, "", -1);
        EventOrganizer eventOrganizer = new EventOrganizer(rs.getString("event_organizer"), null,
                null, null, null, null, null, rs.getString("event_organizer"), -1);
        Event event = new Event(rs.getInt("event_id"), rs.getString("event_name"), rs.getString(
                "event_description"), rs.getString("event_type"),
                rs.getTimestamp("event_start").toLocalDateTime(),
                rs.getTimestamp("event_end").toLocalDateTime(), rs.getBoolean("is_active"), venue
                , rs.getString("event_mode"), eventOrganizer, null , -1 , -1, null);
        SeatAllocationDAO seatAllocationDAO = new SeatAllocationDAO();
        event.setSeatAllocation(seatAllocationDAO.getSeatAllocation(event));
        events.add(event);
      }
    }
    catch (SQLException e) {
      throw new RuntimeException(e);
    }
    return events;
  }

  public List<Event> getPersonalizedEvents(User audience) {
    Connection conn = null;
    List<Event> events = new ArrayList<>();
    try {
      conn = DatabaseUtil.getConnection();
      CallableStatement cstmt = conn.prepareCall("{CALL display_personalized_audience_events(?)}");
      cstmt.setString(1, audience.getUsername());
      ResultSet rs = cstmt.executeQuery();
      while (rs.next()) {
        Venue venue = new Venue(-1, rs.getString("venue_name"),-1, "", null, "", -1);
        EventOrganizer eventOrganizer = new EventOrganizer(rs.getString("event_organizer"), null,
                null, null, null, null, null, rs.getString("event_organizer"), -1);
        Event event = new Event(rs.getInt("event_id"), rs.getString("event_name"), rs.getString(
                "event_description"), rs.getString("event_type"),
                rs.getTimestamp("event_start").toLocalDateTime(),
                rs.getTimestamp("event_end").toLocalDateTime(), rs.getBoolean("is_active"), venue
                , rs.getString("event_mode"), eventOrganizer, null , rs.getInt("available_tickets"),
                rs.getInt("num_performers"), null);
        SeatAllocationDAO seatAllocationDAO = new SeatAllocationDAO();
        event.setSeatAllocation(seatAllocationDAO.getSeatAllocation(event));
        events.add(event);
      }
    }
    catch (SQLException e) {
      throw new RuntimeException(e);
    }
    return events;
  }

}
