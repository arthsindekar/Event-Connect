package model.DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import model.CreditCard;
import model.Event;
import model.Ticket;
import model.User;

public class CreditCardDAO {

  public List<CreditCard> getUserCreditCards(User audience) {
    Connection conn = null;
    List<CreditCard> creditCards = new ArrayList<>();
    try {
      conn = DatabaseUtil.getConnection();
      CallableStatement cstmt = conn.prepareCall("{CALL get_credit_cards(?)}");
      cstmt.setString(1, audience.getUsername());
      ResultSet rs = cstmt.executeQuery();
      while (rs.next()) {
        CreditCard creditCard = new CreditCard(rs.getLong("card_number"),
                rs.getString("card_holder_name"),
                rs.getDate("expiry_date").toLocalDate(), rs.getInt("cvv"));
        creditCards.add(creditCard);
      }
    }
    catch (SQLException e) {
      throw new RuntimeException(e);
    }
    return creditCards;
  }

  public void addCreditCard(long cardNumber, String cardHolderName, LocalDate expiryDate, int cvv
          , User audience) {
    Connection conn = null;
    try {
      conn = DatabaseUtil.getConnection();
      CallableStatement cstmt = conn.prepareCall("{CALL add_credit_card(?,?,?,?,?)}");
      cstmt.setLong(1, cardNumber);
      cstmt.setString(2, cardHolderName);
      cstmt.setInt(3, cvv);
      cstmt.setDate(4, Date.valueOf(expiryDate));
      cstmt.setString(5, audience.getUsername());
      ResultSet rs = cstmt.executeQuery();
    }
    catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }
}
