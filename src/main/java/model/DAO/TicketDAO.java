package model.DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Event;
import model.Ticket;
import model.User;

public class TicketDAO {

  public List<Ticket> getAllSeats(Event event) {
    Connection conn = null;
    List<Ticket> tickets = new ArrayList<>();
    try {
      conn = DatabaseUtil.getConnection();
      CallableStatement cstmt = conn.prepareCall("{CALL show_seats(?)}");
      cstmt.setInt(1, event.getEventID());
      ResultSet rs = cstmt.executeQuery();
      while (rs.next()) {
        Ticket ticket = new Ticket(rs.getInt("ticket_id"),
                rs.getString("seat_number"), rs.getString("category"),
                event, rs.getInt("order_id"),
                rs.getTimestamp("hold_until").toLocalDateTime());
        tickets.add(ticket);
      }
    }
    catch (SQLException e) {
      throw new RuntimeException(e);
    }
    return tickets;
  }

  public void reserveTickets(String seatList) {
    Connection conn = null;
    try {
      conn = DatabaseUtil.getConnection();
      CallableStatement cstmt = conn.prepareCall("{CALL book_tickets(?)}");
      cstmt.setString(1, seatList);
      ResultSet rs = cstmt.executeQuery();
    }
    catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public void generateTicketInvoice(String seatList, User audience, String cardList) {
    Connection conn = null;
    try {
      conn = DatabaseUtil.getConnection();
      CallableStatement cstmt = conn.prepareCall("{CALL generate_ticket_invoice(?,?,?)}");
      cstmt.setString(1, seatList);
      cstmt.setString(2, audience.getUsername());
      cstmt.setString(3, cardList);
      ResultSet rs = cstmt.executeQuery();
    }
    catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public void cancelPayment(String seatList) {
    Connection conn = null;
    try {
      conn = DatabaseUtil.getConnection();
      CallableStatement cstmt = conn.prepareCall("{CALL cancel_payment(?)}");
      cstmt.setString(1, seatList);
      ResultSet rs = cstmt.executeQuery();
    }
    catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public void cancelTicket(int orderID) {
    Connection conn = null;
    try {
      conn = DatabaseUtil.getConnection();
      CallableStatement cstmt = conn.prepareCall("{CALL cancel_ticket(?)}");
      cstmt.setInt(1, orderID);
      ResultSet rs = cstmt.executeQuery();
    }
    catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public List<Ticket> getTicketForAudienceEvent(Event event, User audience) {
    Connection conn = null;
    List<Ticket> tickets = new ArrayList<>();
    try {
      conn = DatabaseUtil.getConnection();
      CallableStatement cstmt = conn.prepareCall("{CALL get_tickets(?,?)}");
      cstmt.setString(1, audience.getUsername());
      cstmt.setInt(2, event.getEventID());
      ResultSet rs = cstmt.executeQuery();
      while (rs.next()) {
        Ticket ticket = new Ticket(rs.getInt("ticket_id"),
                rs.getString("seat_number"), rs.getString("category"),
                event, rs.getInt("order_id"),
                rs.getTimestamp("hold_until").toLocalDateTime());
        tickets.add(ticket);
      }
    }
    catch (SQLException e) {
      throw new RuntimeException(e);
    }
    return tickets;
  }

}
