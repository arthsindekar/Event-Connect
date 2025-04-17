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

public class SeatAllocationDAO implements IDAO<SeatAllocation> {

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
  public SeatAllocationDAO() {
  }

  public void save(SeatAllocation seatAllocation) throws Exception {
    int eventId = seatAllocation.getEvent().getEventID();
    int seatCount = seatAllocation.getSeatCount();
    int price = seatAllocation.getPrice();
    String category = seatAllocation.getCategory();
    String sql = "{CALL create_seat_allocation(?,?,?,?)}";

    try {
      try (Connection conn = DatabaseUtil.getConnection()) {
        CallableStatement stmt = conn.prepareCall(sql);
        stmt.setInt(1, eventId);
        stmt.setInt(2, seatCount);
        stmt.setInt(3, price);
        stmt.setString(4, category);
        stmt.execute();
      }

    } catch (Exception e) {
      throw new Exception(e.getMessage());
    }
  }

  public void update(SeatAllocation seatAllocation) throws Exception {
  }

  public void delete(SeatAllocation seatAllocation) throws Exception {
  }
}
