import controller.ControllerImpl;
import controller.IController;
import view.EventConnectView;
import view.EventConnectViewImpl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import controller.ControllerImpl;
import controller.Features;
import controller.IController;
import model.Event;
import model.EventOrganizer;
import model.Venue;
import view.EventConnectView;
import view.EventConnectViewImpl;

public class EventConnectApp {

  public static void main(String[] args) throws ClassNotFoundException {
//    List<Event> dummyEvents = new ArrayList<>();
//    List<Venue> dummyVenues = new ArrayList<>();
//    EventOrganizer dummyOrganizer = new EventOrganizer();
//    Venue dummyVenue = new Venue();
//    dummyVenue.setName("Dummy Venue");
//    dummyVenues.add(dummyVenue);
//    dummyOrganizer.setUsername("Dummy Organizer");
//
//    dummyEvents.add(new Event(1, "Music Fest", "A great concert", "Music",
//            LocalDateTime.of(2025, 5, 10, 18, 0),
//            LocalDateTime.of(2025, 5, 10, 21, 0),
//            true, dummyVenue, "Offline", dummyOrganizer, 100, 5));
//
//    dummyEvents.add(new Event(2, "Tech Talk", "Latest in AI", "Tech",
//            LocalDateTime.of(2025, 6, 2, 14, 0),
//            LocalDateTime.of(2025, 6, 2, 16, 0),
//            false, dummyVenue, "Online", dummyOrganizer, 200, 2));
//
//    dummyEvents.add(new Event(3, "Food Expo", "Explore cuisines", "Exhibition",
//            LocalDateTime.of(2025, 7, 20, 11, 0),
//            LocalDateTime.of(2025, 7, 20, 17, 0),
//            true, dummyVenue, "Offline", dummyOrganizer, 300, 10));
    Class.forName("com.mysql.cj.jdbc.Driver");
    EventConnectView eventConnectView = new EventConnectViewImpl();
    IController controller = new ControllerImpl(eventConnectView);
  }
}
