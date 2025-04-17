package view;

import java.awt.CardLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

import controller.Features;
import model.Audience;
import model.City;
import model.User;



import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import controller.Features;
import model.Event;
import model.EventOrganizer;
import model.SeatCategory;
import model.Venue;

public class EventConnectViewImpl extends JFrame implements EventConnectView {

  private JPanel mainPanel;
  List<SeatCategory> seatCategories;
  SeatCategory seatCategory;
  private CardLayout cardLayout;
  private AudiencePanel audiencePanel;
  private EventOrganiserPanel eventOrganizerPanel;
//  public EventConnectViewImpl(EventOrganizer currentOrganizer, Features controller) {
//
//    mainPanel = new JPanel(new BorderLayout());
//
//    JButton createEventButton = new JButton("Create Event");
//
//    JButton addSeatCategoryButton = new JButton("Add Seat Category");
//    JButton allocateSeatsButton = new JButton("Allocate Seats");
//    JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
//    bottomPanel.add(addSeatCategoryButton);
//    bottomPanel.add(allocateSeatsButton);
//    bottomPanel.add(createEventButton);
//    mainPanel.add(bottomPanel, BorderLayout.SOUTH);
//    //  Add button listener
//    //List<Venue> venueList = controller.getVenueList();
//    createEventButton.addActionListener(e -> {
//      try {
//        new CreateEventPane(controller,currentOrganizer);
//        //opens the dialog
//      } catch (Exception e1) {
//        outputResponse(e1.getMessage());
//      }
//    });
//    addSeatCategoryButton.addActionListener(e -> {
//      new AddSeatCategoryPane(controller);
//    });
//
//    List<Event> events = controller.getEventListForOrg(currentOrganizer.getUsername());
//    allocateSeatsButton.addActionListener(e -> {
//      try {
//        new SeatAllocationPane(controller, events, seatCategories); // `seatCategories` must be tracked
//      } catch (Exception ex) {
//        outputResponse(ex.getMessage());
//      }
//    });
//
//    // Load and add the EventOrgView with event buttons
//   // EventOrgView eventOrgView = new EventOrgView(events,controller);
//   // mainPanel.add(eventOrgView, BorderLayout.CENTER);
//
//  }



  public EventConnectViewImpl() {
    cardLayout = new CardLayout();
    mainPanel = new JPanel(cardLayout);
  }

  public void addFeatures(Features features) {

    City city1 = new City("Boston", "MA");
    User audience = new Audience("aud1", "Utkarsh", "Khursale", "XYZ", "umk@gmail.com", null, 24,
            city1,"Veg", null);
    audiencePanel = new AudiencePanel(audience, features, this);

    EventOrganizer eventOrganizer = new EventOrganizer();
    eventOrganizer.setUsername("org1");
    eventOrganizerPanel = new EventOrganiserPanel(eventOrganizer, features,this);
    mainPanel.add(audiencePanel, "Audience");
    mainPanel.add(eventOrganizerPanel, "EventOrganizer");
    add(mainPanel);
   // cardLayout.show(mainPanel, "Audience");
    cardLayout.show(mainPanel, "EventOrganizer");
    setTitle("Event Connect");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(800, 600);
    setLocationRelativeTo(null);
    setVisible(true);
  }
  @Override
  public void outputResponse(String data) {
    JOptionPane.showMessageDialog(this, data, "Message",
            JOptionPane.INFORMATION_MESSAGE);
  }


}
