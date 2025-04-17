package controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

import model.City;
import model.CreditCard;
import model.DAO.CreditCardDAO;
import model.DAO.EventDAO;
import model.DAO.TicketDAO;
import model.Event;
import model.EventOrganizer;
import model.Review;
import model.SeatAllocation;
import model.Ticket;
import model.User;
import model.Venue;
import view.EventConnectView;

public class ControllerImpl implements Features, IController {

  public ControllerImpl(EventConnectView eventConnectView) {
    eventConnectView.addFeatures(this);

  }

  @Override
  public List<Event> getRegisteredEvents(User user) {
    EventDAO eventDAO = new EventDAO();
    List<Event> eventList = eventDAO.getAudienceEvents(user);
    return eventList.stream().filter(Event::isActive).collect(Collectors.toList());
  }

  private List<Event> getEvents() {
    List<Event> events = new ArrayList<>();
    City city1 = new City("Boston", "MA");
    Venue venue = new Venue(1, "Cultural Center", 75, "Huntington Street",
            city1, "02155", 100);
    EventOrganizer organizer1 = new EventOrganizer("CulturalCell", null, null, null, null, null,
            city1, "Northeastern cultural cell", 54);
    List<SeatAllocation> seatAllocations = new ArrayList<>();
    int seatCount = 24;
    SeatAllocation seatAllocation1 = new SeatAllocation(seatCount, 15, "Bronze");
    SeatAllocation seatAllocation2 = new SeatAllocation(seatCount, 25, "Silver");
    SeatAllocation seatAllocation3 = new SeatAllocation(seatCount, 30, "Gold");
    List<Ticket> tickets = new ArrayList<>();
    for(int i = 0; i < seatCount / 6; i++) {
      Character c = (char) (i + 65);
      for(int j = 0; j < 6; j++) {
        //Ticket ticket = new Ticket(i+j, c.toString() + (j + 1), null, null);
        //tickets.add(ticket);
      }
    }

    seatAllocation1.setTickets(tickets);
    seatAllocation2.setTickets(tickets);
    seatAllocation3.setTickets(tickets);
    seatAllocations.add(seatAllocation1);
    seatAllocations.add(seatAllocation2);
    seatAllocations.add(seatAllocation3);
    Event event1 = new Event(1, "Diwali Celebration", "Festival of lights",
            "Festival", LocalDateTime.of(2025, 10, 28, 10, 0),
            LocalDateTime.of(2025, 10, 28, 12, 0), true, venue,
            "Offline", organizer1, null, 0, 0, seatAllocations);
    Event event2 = new Event(1, "Career Studio", "Career workshop",
            "Conference", LocalDateTime.of(2025, 5, 10, 11, 0),
            LocalDateTime.of(2025, 5, 11, 11, 30), true, venue,
            "Offline", organizer1, null, 0, 0, seatAllocations);
    events.add(event1);
    events.add(event2);
    events.add(event1);
    events.add(event2);
    events.add(event1);
    events.add(event2);
    events.add(event1);
    events.add(event2);
    return events;
  }

  @Override
  public List<Event> getPersonalizedEvents(User user) {
    EventDAO eventDAO = new EventDAO();
    List<Event> eventList = eventDAO.getPersonalizedEvents(user);
    return eventList.stream().filter(Event::isActive).collect(Collectors.toList());
  }

  @Override
  public List<Event> getAttendedEvents(User user) {
    return getEvents();
  }

  @Override
  public Review getReview(User user, Event event) {
    Review review1 = new Review(1, "Awesome Event !!!", "The event was great, the food " +
            "arrangements and celebration was really good", 3, user);
    event.addReview(review1);
    List<Review> reviewsList = event.getReviews();
    reviewsList =reviewsList.stream().filter(review -> review.getUser().equals(user))
            .collect(Collectors.toList());
    if (reviewsList.isEmpty()) {
      return null;
    }
    return null;//reviewsList.get(0);
  }

  @Override
  public Map<String, Boolean> getSeatList(Event event, String category) {
    Map<String, Boolean> seatList = new TreeMap<>();
    TicketDAO ticketDAO = new TicketDAO();
    List<Ticket> tickets = ticketDAO.getAllSeats(event);
    for (Ticket ticket : tickets) {
      if (ticket.getCategory().equals(category)) {
        if (ticket.getOrderId() != 0 || LocalDateTime.now().isBefore(ticket.getHoldUntil())) {
          seatList.put(ticket.getSeatNumber(), true);
        }
        else {
          seatList.put(ticket.getSeatNumber(), false);
        }
      }
    }
    return seatList;
  }

  @Override
  public void reserveTickets(Event event, Map<String, List<String>> selectedSeats) {
    TicketDAO ticketDAO = new TicketDAO();
    List<Ticket> tickets = ticketDAO.getAllSeats(event);
    List<Integer> ticketIds = new ArrayList<>();
    for (String category : selectedSeats.keySet()) {
      List<String> seats = selectedSeats.get(category);
      for (String seat : seats) {
        for (Ticket ticket : tickets) {
          if (ticket.getSeatNumber().equals(seat)) {
            ticketIds.add(ticket.getId());
            break;
          }
        }
      }
    }
    List<String> ticketIdString = new ArrayList<>();
    ticketIds.forEach(id -> ticketIdString.add(id.toString()));
    String idList = String.join(",", ticketIdString);
    ticketDAO.reserveTickets(idList);
  }

  @Override
  public List<CreditCard> getCreditCards(User user) {
    CreditCardDAO creditCardDAO = new CreditCardDAO();
    return creditCardDAO.getUserCreditCards(user);
  }
}
