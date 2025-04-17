package model.DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Event;
import model.Performer;

public class PerformerDAO extends AbstractDao<Performer> implements IDAO <Performer> {

  @Override
  public void save(Performer performer) throws Exception {//call insert performer procedure

  }

  @Override
  public void update(Performer performer) throws Exception {

  }

  @Override
  public void delete(Performer performer) throws Exception {//delete user

  }

  public void cancelRegistration(int eventId,String performerId) throws Exception {
    try(Connection conn = DatabaseUtil.getConnection();) {
      CallableStatement stmt = conn.prepareCall("{CALL performer_withdraws(?, ?)}");
      stmt.setInt(1, eventId);
      stmt.setString(2, performerId);
      stmt.execute();
    } catch (SQLException e) {
      throw new Exception(e.getMessage());
    }
  }

  public void confirmParticipation(int eventId,String performerId) throws Exception {
    try(Connection conn = DatabaseUtil.getConnection();) {
      CallableStatement stmt = conn.prepareCall("{CALL performer_register_for_event(?, ?)}");
      stmt.setInt(1, eventId);
      stmt.setString(2, performerId);
      stmt.execute();
    } catch (SQLException e) {
      throw new Exception(e.getMessage());
    }
  }

  public List<Event> getAllEventsForPerformers(String performerUsername) throws Exception {
    List<Event> events = new ArrayList<>();
    try(Connection conn = DatabaseUtil.getConnection();) {
      CallableStatement stmt = conn.prepareCall("{call show_performer_events(?)}");
      stmt.setString(1, performerUsername);
      ResultSet rs = stmt.executeQuery();
      retrieveEventInfo(rs,events);
    } catch (SQLException e) {
      throw new Exception(e.getMessage());
    }
    return events;
  }

}
