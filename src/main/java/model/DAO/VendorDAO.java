package model.DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import model.City;
import model.Event;
import model.EventOrganizer;
import model.Vendor;
import model.Venue;

public class VendorDAO extends AbstractDao<Vendor> implements IDAO<Vendor> {
  @Override
  public void save(Vendor vendor) throws Exception {
    //save vendor
  }

  @Override
  public void update(Vendor vendor) throws Exception {
    //change vendor info
  }

  @Override
  public void delete(Vendor vendor) throws Exception {
    //vendor deletes  account
  }


  public List<Event> getUpcomingEventsInVendorCity(String vendorUsername) throws Exception {
    List<Event> events = new ArrayList<>();
    try(Connection conn = DatabaseUtil.getConnection()) {
      CallableStatement stmt = conn.prepareCall("{call show_upcoming_events_for_vendors(?)}");
      stmt.setString(1, vendorUsername);
      ResultSet rs = stmt.executeQuery();
      while(rs.next()) {
        Event event = new Event();
        Venue venue = new Venue();
        City city = new City();
        String eventName = rs.getString("event_name");
        String eventDescription = rs.getString("event_description");
        LocalDateTime eventStartDate = rs.getTimestamp("event_start").toLocalDateTime();
        LocalDateTime eventEndDate = rs.getTimestamp("event_end").toLocalDateTime();
        String venueName = rs.getString("venue_name");
        int address_street_num = rs.getInt("address_street_num");
        String address_street_name = rs.getString("address_street_num");
        String address_city_name = rs.getString("address_city");

        city.setName(address_city_name);
        venue.setName(venueName);
        venue.setStreetNumber(address_street_num);
        venue.setStreetName(address_street_name);
        event.setEventName(eventName);
        event.setEventDescription(eventDescription);
        event.setEventStart(eventStartDate);
        event.setEventEnd(eventEndDate);
        event.setVenue(venue);
        events.add(event);
      }
    } catch(SQLException e) {
      throw new Exception(e.getMessage());
    }
    return events;
  }

  public List<Vendor> getAllVendorsForOrganiser(EventOrganizer currentOrganiser) throws Exception {
    List<Vendor> vendors = new ArrayList<>();
    try(Connection conn = DatabaseUtil.getConnection()) {
      CallableStatement stmt = conn.prepareCall("{call show_vendors(?)}");
      stmt.setString(1, currentOrganiser.getUsername());
      ResultSet rs = stmt.executeQuery();
      while(rs.next()) {
        Vendor vendor = new Vendor();
        City city = new City();
        String username = rs.getString("username");
        String vendorFirstName = rs.getString("firstname");
        String vendorLastName = rs.getString("lastname");
        String vendorType = rs.getString("vendor_type");
        int serviceFee = rs.getInt("service_fee");
        String vendorCity = rs.getString("city_name");
        String vendorState = rs.getString("state_initial");
        String mobileNumber = rs.getString("mobile_number");
        String email = rs.getString("emailid");
        vendor.setUsername(username);
        vendor.setEmail(email);
        vendor.setFirstName(vendorFirstName);
        vendor.setLastName(vendorLastName);
        vendor.setVendorType(vendorType);
        vendor.setServiceFee(serviceFee);
        vendor.setPhone(mobileNumber);
        city.setName(vendorCity);
        city.setState(vendorState);
        vendor.setCity(city);
        vendors.add(vendor);
      }
    } catch(SQLException e) {
      throw new Exception(e.getMessage());
    }
    return vendors;
  }
}
