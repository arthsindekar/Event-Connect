package model.DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Event;
import model.SeatAllocation;
import model.Ticket;

public class SeatAllocationDAO {

  public List<SeatAllocation> getSeatAllocation(Event event) {
    Connection conn = null;
    List<SeatAllocation> seatAllocations = new ArrayList<>();
    try {
      conn = DatabaseUtil.getConnection();
      CallableStatement cstmt = conn.prepareCall("{CALL get_seat_allocation(?)}");
      cstmt.setInt(1, event.getEventID());
      ResultSet rs = cstmt.executeQuery();
      while (rs.next()) {
        SeatAllocation seatAllocation = new SeatAllocation(rs.getInt("seat_count"),
                rs.getInt("price"), rs.getString("category"));
        seatAllocations.add(seatAllocation);
      }
    }
    catch (SQLException e) {
      throw new RuntimeException(e);
    }
    return seatAllocations;
  }
}
