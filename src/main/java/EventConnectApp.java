import java.sql.SQLException;

import controller.ControllerImpl;
import controller.IController;
import model.DAO.DatabaseUtil;
import view.EventConnectView;
import view.EventConnectViewImpl;

public class EventConnectApp {

  public static void main(String[] args) {

    try {
      Class.forName("com.mysql.cj.jdbc.Driver");
    } catch (ClassNotFoundException e) {
      System.err.println("JDBC Driver not found!");
    }
    try {
      DatabaseUtil.getConnection();
    } catch (SQLException e) {
      System.err.println("SQLException: " + e.getMessage());
    }
    EventConnectView eventConnectView = new EventConnectViewImpl();
    IController controller = new ControllerImpl(eventConnectView);
  }
}
