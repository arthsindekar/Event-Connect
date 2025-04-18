package model.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class DatabaseUtil {
  private static final String URL = "jdbc:mysql://localhost:3306/event_connect_project";
  private static String USER = "root";
  private static String PASSWORD = "";
  private static boolean credentialsSet = false;


  /**
   * Method to initiate connection with database.
   * @return the connection of database.
   * @throws SQLException if connection fails.
   */
  public static Connection getConnection() throws SQLException {
    if (!credentialsSet) {
      Scanner scanner = new Scanner(System.in);
      System.out.print("Enter database username: ");
      USER = scanner.nextLine();
      System.out.print("Enter database password: ");
      PASSWORD = scanner.nextLine();
      credentialsSet = true;
      scanner.close();
    }
    return DriverManager.getConnection(URL, USER, PASSWORD);
  }
}
