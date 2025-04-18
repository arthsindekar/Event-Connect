package model.DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

import model.Event;
import model.Review;
import model.User;

public class ReviewDAO {
  public void addReview(Review review) {
    Connection conn = null;
    try {
      conn = DatabaseUtil.getConnection();
      CallableStatement cstmt = conn.prepareCall("{CALL add_review(?,?,?,?,?,?)}");
      cstmt.setString(1, review.getTitle());
      cstmt.setString(2, review.getContent());
      cstmt.setInt(3, review.getRating());
      cstmt.setString(4, review.getUser().getUsername());
      cstmt.setInt(5, review.getEvent().getEventID());
      cstmt.setObject(6, review.getId(), Types.INTEGER);
      ResultSet rs = cstmt.executeQuery();
    }
    catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public void deleteReview(Review review) {
    Connection conn = null;
    try {
      conn = DatabaseUtil.getConnection();
      CallableStatement cstmt = conn.prepareCall("{CALL delete_review(?,?)}");
      cstmt.setInt(1, review.getEvent().getEventID());
      cstmt.setString(2, review.getUser().getUsername());
      ResultSet rs = cstmt.executeQuery();
    }
    catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public Review getReviewForAudience(Event event, User audience) {
    Connection conn = null;
    Review review = null;
    try {
      conn = DatabaseUtil.getConnection();
      CallableStatement cstmt = conn.prepareCall("{CALL get_user_review(?,?)}");
      cstmt.setString(1, audience.getUsername());
      cstmt.setInt(2, event.getEventID());
      ResultSet rs = cstmt.executeQuery();
      while (rs.next()) {
        review = new Review(rs.getInt("reviewid"),
                rs.getString("title"), rs.getString("description"),
                rs.getInt("rating"), audience, event);
      }
    }
    catch (SQLException e) {
      throw new RuntimeException(e);
    }
    return review;
  }
}
