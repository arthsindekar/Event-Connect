package model.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseUtil {
  private static final String URL = "jdbc:mysql://localhost:3306/event_connect_project";
  private static final String USER = "root";
  private static final String PASSWORD = "arth1310";


  /**
   * Method to initiate connection with database.
   * @return the connection of database.
   * @throws SQLException if connection fails.
   */
  public static Connection getConnection() throws SQLException {
    return DriverManager.getConnection(URL, USER, PASSWORD);
  }
}
