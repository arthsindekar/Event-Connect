package view;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import controller.Features;
import model.Event;
import model.EventOrganizer;
import model.SeatCategory;

public class EventOrganiserPanel extends JPanel {
  private final JPanel organiserEventsPanel;//only organiser events
  JPanel centerPanel;
  private JPanel allEventsPanel;
  private final JScrollPane organiserEventScrollPane;
  private final JScrollPane allEventsScrollPane;
  private final Features  controller;
  private SeatCategory seatCategory;
  List<SeatCategory> categoryList;
  EventConnectView eventConnectView;
  ShowVendorsPanel showVendorsPanel;
  private EventOrganizer currentOrganizer;



  public EventOrganiserPanel(EventOrganizer currentOrganizer, Features controller,
                             EventConnectViewImpl eventConnectView) {
    this.currentOrganizer = currentOrganizer;
    categoryList = new ArrayList<>();
    seatCategory = new SeatCategory();
    seatCategory.setCategory("");
    categoryList.add(seatCategory);
    this.eventConnectView = eventConnectView;
    setLayout(new BorderLayout());
    JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
    JButton createEventButton = new JButton("Create Event");
    JButton addSeatCategoryButton = new JButton("Add Seat Category");
    JButton allocateSeatsButton = new JButton("Allocate Seats");
    JButton showVendors = new JButton("Show Vendors");

    bottomPanel.add(showVendors);
    bottomPanel.add(addSeatCategoryButton);
    bottomPanel.add(allocateSeatsButton);
    bottomPanel.add(createEventButton);
    add(bottomPanel, BorderLayout.SOUTH);

    createEventButton.addActionListener(e -> {
      try {
        new CreateEventPane(controller,currentOrganizer, eventConnectView);
        //opens the dialog
      } catch (Exception e1) {
        eventConnectView.outputResponse(e1.getMessage());
      }
    });
    addSeatCategoryButton.addActionListener(e -> {
      new AddSeatCategoryPane(controller,eventConnectView);
    });
    final List<Event> organiserEvents = controller.getEventListForOrg(currentOrganizer.getUsername());
    final List<Event> allEvents = controller.getAllUpcomingEvents();
    categoryList = controller.getCategories();
    allocateSeatsButton.addActionListener(e -> {
      try {
        new SeatAllocationPane(controller, organiserEvents, categoryList,eventConnectView); // `seatCategories` must be tracked
      } catch (Exception ex) {
        eventConnectView.outputResponse(ex.getMessage());
      }
    });
    this.controller = controller;
    JPanel centerPanel = new JPanel();
    centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
    organiserEventsPanel = new JPanel();
    organiserEventsPanel.setLayout(new BoxLayout(organiserEventsPanel, BoxLayout.Y_AXIS));
    organiserEventsPanel.setBorder(BorderFactory.createTitledBorder(" Your Event List"));
    allEventsPanel = new JPanel(); // ← your new panel
    allEventsPanel.setLayout(new BoxLayout(allEventsPanel, BoxLayout.Y_AXIS));
    allEventsPanel.setBorder(BorderFactory.createTitledBorder(" All upcoming Events "));
    organiserEventScrollPane = new JScrollPane(organiserEventsPanel);
    allEventsScrollPane = new JScrollPane(allEventsPanel);
    centerPanel.add(organiserEventsPanel);  // top
    centerPanel.add(Box.createRigidArea(new Dimension(0, 20))); // spacing
    centerPanel.add(allEventsPanel);

    JScrollPane mainScrollPane = new JScrollPane(centerPanel);
    add(mainScrollPane, BorderLayout.CENTER);

    showVendorButtonAction(showVendors,organiserEvents);
    setVisible(true);
    loadEvents(organiserEvents);
    loadAllEvents(allEvents);
  }

  private void loadEvents(List<Event> events) {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    for (Event event : events) {
      String buttonText = "<html><b>" + event.getEventName() + "</b><br>"
              + formatter.format(event.getEventStart()) + " to "
              + formatter.format(event.getEventEnd()) + "</html>";

      JButton eventButton = new JButton(buttonText);

      eventButton.addActionListener((ActionEvent e) -> {
        boolean readOnly = false;
        new EditEventPane(event, controller, eventConnectView, readOnly); // open edit pane
      });

      organiserEventsPanel.add(eventButton);
    }

  }

  private void showVendorButtonAction(JButton showVendorsButton, List<Event> eventList) {
    showVendorsButton.addActionListener(e -> {
      showVendorsPanel = new ShowVendorsPanel(controller,currentOrganizer,eventList,eventConnectView);

      JFrame vendorFrame = new JFrame("Available Vendors");
      vendorFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
      vendorFrame.setSize(700, 500);
      vendorFrame.setLocationRelativeTo(null);
      vendorFrame.setContentPane(showVendorsPanel);
      vendorFrame.setVisible(true);
    });
  }


  private void loadAllEvents(List<Event> events) {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    for (Event event : events) {
      String buttonText = "<html><b>" + event.getEventName() + "</b><br>"
              + formatter.format(event.getEventStart()) + " to "
              + formatter.format(event.getEventEnd()) + "</html>";

      JButton eventButton = new JButton(buttonText);
      eventButton.addActionListener((ActionEvent e) -> {
        boolean readonly = true;
        new EditEventPane(event,controller,eventConnectView,readonly); // open edit pane
      });

      allEventsPanel.add(eventButton);
    }
  }

}
