import controller.ControllerImpl;
import controller.IController;
import view.EventConnectView;
import view.EventConnectViewImpl;

public class EventConnectApp {

  public static void main(String[] args) throws ClassNotFoundException {
    Class.forName("com.mysql.cj.jdbc.Driver");
    EventConnectView eventConnectView = new EventConnectViewImpl();
    IController controller = new ControllerImpl(eventConnectView);

  }
}
