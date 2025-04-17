package model.DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Venue;

public class VenueDAO implements IDAO<Venue> {
  @Override
  public void save(Venue venue) throws Exception {
    //save venue
  }

  @Override
  public void update(Venue venue) throws Exception {
    //update venue info
  }

  @Override
  public void delete(Venue venue) throws Exception {
    //delete a venue
  }

  public List<Venue> getVenue() throws Exception {
    List<Venue> venues = new ArrayList<>();
    try(Connection conn = DatabaseUtil.getConnection();) {
      CallableStatement stmt = conn.prepareCall("{call get_venues()}");
      ResultSet rs = stmt.executeQuery();
      while(rs.next()) {
        Venue venue = new Venue();
        venue.setName(rs.getString("venue_name"));
        venue.setId(rs.getInt("venue_id"));
        venues.add(venue);
      }
      return venues;
    }
    catch (SQLException e) {
    throw new Exception(e.getMessage());
    }
  }
}
