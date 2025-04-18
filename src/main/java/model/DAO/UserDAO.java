package model.DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

import model.Audience;
import model.City;
import model.EventOrganizer;
import model.Performer;
import model.User;
import model.Vendor;

public class UserDAO {

  public User loginUser(String username, String password, String role) {
    Connection conn = null;
    User user = null;
    try {
      conn = DatabaseUtil.getConnection();
      CallableStatement cstmt = conn.prepareCall("{CALL user_login(?,?,?)}");
      cstmt.setString(1, username);
      cstmt.setString(2, password);
      cstmt.setString(3, role);
      ResultSet rs = cstmt.executeQuery();
      City city = new City();
      while (rs.next()) {
        switch (role) {
          case "Admin":
            break;
          case "Audience":

            city.setName(rs.getString("city_name"));
            city.setState(rs.getString("state_initial"));
            user = new Audience(rs.getString("username"), rs.getString("firstname"),
                    rs.getString("lastname"), rs.getString("password"), rs.getString("emailid"),
                    rs.getString("mobile_number"), rs.getInt("age"), city, null, null);
            break;
          case "Event Organizer":
            city.setName(rs.getString("city_name"));
            city.setState(rs.getString("state_initial"));
            user = new EventOrganizer(rs.getString("username"), rs.getString("firstname"),
                    rs.getString("lastname"), rs.getString("password"), rs.getString("emailid"),
                    rs.getString("mobile_number"), city, rs.getString("organization_name"),
                    rs.getInt("events_conducted"));

            break;
          case "Performer":
            city.setName(rs.getString("city_name"));
            city.setState(rs.getString("state_initial"));
            user = new Performer(rs.getString("username"), rs.getString("firstname"),
                    rs.getString("lastname"), rs.getString("password"), rs.getString("emailid"),
                    rs.getString("mobile_number"), city);
            break;
          case "Vendor":
            city.setName(rs.getString("city_name"));
            city.setState(rs.getString("state_initial"));
            user = new Vendor(rs.getString("username"), rs.getString("firstname"),
                    rs.getString("lastname"), rs.getString("password"), rs.getString("emailid"),
                    rs.getString("mobile_number"), city);
            break;
          default:
        }
      }
      return user;
    }
    catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }

  public void userSignup(String username,String firstName, String lastName, String password,
                         String emailId, String phone, String role, String food, Integer age,
                         String city, String state, String orgName, String perfType,
                         String perfDescription, String vendorType, Integer rate) {
    Connection conn = null;
    try {
      conn = DatabaseUtil.getConnection();
      CallableStatement cstmt = conn.prepareCall("{CALL user_signup(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
      cstmt.setString(1, username);
      cstmt.setString(2, firstName);
      cstmt.setString(3, lastName);
      cstmt.setString(4, password);
      cstmt.setString(5, emailId);
      cstmt.setString(6, phone);
      cstmt.setString(7, role);
      cstmt.setString(8, food);
      cstmt.setObject(9, age, Types.INTEGER);
      cstmt.setString(10, city);
      cstmt.setString(11, state);
      cstmt.setString(12, orgName);
      cstmt.setString(13, perfType);
      cstmt.setString(14, perfDescription);
      cstmt.setString(15, vendorType);
      cstmt.setObject(16, rate, Types.INTEGER);
      ResultSet rs = cstmt.executeQuery();
    }
    catch (SQLException e) {
      throw new RuntimeException(e);
    }
  }
}
