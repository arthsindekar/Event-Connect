package model.DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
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

import model.Event;


/**
 * Event DAO to call procedure in database to create event.
 */
public class EventDAO extends AbstractDao<Event> implements IDAO<Event> {

  @Override
  public void save(Event event) throws SQLException {
    String eventName = event.getEventName();
    String eventDescription = event.getEventDescription();
    String eventType = event.getEventType();
    LocalDateTime eventStart = event.getEventStart();
    LocalDateTime eventEnd = event.getEventEnd();
    int venueId = event.getVenue().getId();
    boolean is_active = event.isActive();
    int active;
    if (is_active) {
      active = 1;
    }
    else {
      active = 0;
    }

    String eventMode = event.getMode();
    int numPerformers = event.getNumPerformers();
    int totalTickets = event.getTotalTickets();
    String eventOrganizerId =  event.getEventOrganizer().getUsername();
    String sql = "{CALL insert_event_data(?,?,?,?,?,?,?,?,?,?,?)}";

    try(Connection conn = DatabaseUtil.getConnection();) {
      CallableStatement stmt = conn.prepareCall(sql);
      stmt.setString(1, eventName);
      stmt.setString(2, eventDescription);
      stmt.setString(3, eventType);
      stmt.setString(4, String.valueOf(eventStart));
      stmt.setString(5, String.valueOf(eventEnd));
      stmt.setInt(6, venueId);
      stmt.setInt(7, active);
      stmt.setString(8, eventMode);
      stmt.setInt(9, numPerformers);
      stmt.setInt(10, totalTickets);
      stmt.setString(11, eventOrganizerId);
      stmt.execute();
    }
    catch (SQLException e) {
      throw new SQLException(e.getMessage());
    }
  }

  @Override
  public void update(Event event) throws Exception {
    int eventId = event.getEventID();
    String eventName = event.getEventName();
    String eventDescription = event.getEventDescription();
    String eventType = event.getEventType();
    LocalDateTime eventStart = event.getEventStart();
    LocalDateTime eventEnd = event.getEventEnd();

    boolean is_active = event.isActive();
    int active = 0;
    if (is_active) {
      active = 1;
    }
    try(Connection conn = DatabaseUtil.getConnection();) {
      CallableStatement stmt = conn.prepareCall("{CALL update_event_flexible(?,?,?,?,?,?,?)}");
      stmt.setInt(1,eventId);
      stmt.setString(2,eventName);
      stmt.setString(3,eventDescription);
      stmt.setString(4,eventType);
      stmt.setString(5,String.valueOf(eventStart));
      stmt.setString(6,String.valueOf(eventEnd));
      stmt.setInt(7,active);
      stmt.execute();
    }
  }

  @Override
  public void delete(Event event) throws Exception {
    //logic to delete
  }
  public List<Event> getAllUpcomingEvents() throws Exception {
    List<Event> events = new ArrayList<>();
    try(Connection conn = DatabaseUtil.getConnection()) {
      CallableStatement stmt = conn.prepareCall("{call show_upcoming_events()}");
      ResultSet rs = stmt.executeQuery();
      retrieveEventInfo(rs, events);
    } catch(SQLException e) {
      throw new Exception(e.getMessage());
    }
    return events;
  }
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



