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
      retrieveEventInfo(rs, events);
    } catch(SQLException e) {
      throw new Exception(e.getMessage());
    }
    return events;
  }
}
