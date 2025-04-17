package model.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import model.City;
import model.Event;
import model.Venue;

public abstract class AbstractDao<T> implements IDAO<T> {

  void retrieveEventInfo(ResultSet rs, List<Event> events) throws SQLException {
    while(rs.next()) {
      int eventId = rs.getInt("event_id");
      String eventName = rs.getString("event_name");
      String eventDescription = rs.getString("event_description");
      LocalDateTime eventStart = rs.getTimestamp("event_start").toLocalDateTime();
      LocalDateTime eventEnd = rs.getTimestamp("event_end").toLocalDateTime();
      String eventType = rs.getString("event_type");
      String venueName = rs.getString("venue_name");
      int streetNum = rs.getInt("address_street_num");
      String streetName = rs.getString("address_street_name");
      String cityName = rs.getString("address_city");

      Event event = new Event();
      Venue venue = new Venue();
      City cityObj = new City();
      //obj creation
      cityObj.setName(cityName);
      venue.setName(venueName);
      venue.setStreetName(streetName);
      venue.setStreetNumber(streetNum);
      venue.setCity(cityObj);

      event.setEventID(eventId);
      event.setEventName(eventName);
      event.setEventDescription(eventDescription);
      event.setEventStart(eventStart);
      event.setEventEnd(eventEnd);
      event.setVenue(venue);
      event.setEventType(eventType);
      events.add(event);

    }
  }
}
