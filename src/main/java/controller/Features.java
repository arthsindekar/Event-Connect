package controller;

import java.util.List;
import java.util.Map;

import model.CreditCard;
import model.Event;
import model.Review;
import model.User;

public interface Features {
  List<Event> getRegisteredEvents(User user);

  List<Event> getPersonalizedEvents(User user);

  List<Event> getAttendedEvents(User user);

  Review getReview(User user, Event event);

  Map<String, Boolean> getSeatList(Event event, String category);

  void reserveTickets(Event event, Map<String, List<String>> selectedSeats);

  List<CreditCard> getCreditCards(User user);
}
