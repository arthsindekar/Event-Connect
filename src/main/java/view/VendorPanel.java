package view;

import java.awt.*;
import java.util.List;

import javax.swing.*;

import controller.Features;
import model.Event;
import model.EventOrganizer;
import model.Vendor;


public class VendorPanel extends JPanel {

  private final JPanel eventDetailPanel;

  public VendorPanel(Vendor vendor, Features controller, EventConnectViewImpl eventConnectView) {
    setLayout(new BorderLayout());
    JPanel topPanel = new JPanel();
    //  Title
    JLabel title = new JLabel("Vendor Dashboard", SwingConstants.CENTER);
    title.setFont(new Font("Arial", Font.BOLD, 18));
    topPanel.add(title);
    add(topPanel, BorderLayout.NORTH);

    //  Main content: 2 sections
    JPanel mainSection = new JPanel(new GridLayout(1, 2));

    // Section 1: Upcoming Events in Vendor City
    List<Event> upcomingInCity = controller.getUpcomingEventsInVendorCity(vendor.getUsername());
    JPanel upcomingPanel = new JPanel();
    upcomingPanel.setLayout(new BoxLayout(upcomingPanel, BoxLayout.Y_AXIS));
    upcomingPanel.setBorder(BorderFactory.createTitledBorder("Upcoming Events in Your City"));

    for (Event event : upcomingInCity) {
      JButton eventBtn = new JButton(event.getEventName());
      eventBtn.addActionListener(e -> showEventDetails(event, vendor.getUsername(), controller));
      upcomingPanel.add(eventBtn);
    }

    //  Section 2: All Event Org Info
    List<EventOrganizer> allEventOrganisers = controller.getAllEventOrganisers(vendor.getUsername());
    JPanel allPanel = new JPanel();
    allPanel.setLayout(new BoxLayout(allPanel, BoxLayout.Y_AXIS));
    allPanel.setBorder(BorderFactory.createTitledBorder("All Event Organisers in your city"));

    for (EventOrganizer eventOrg : allEventOrganisers) {
      JButton eventBtn = new JButton(eventOrg.getFirstName() + " " + eventOrg.getLastName());
      eventBtn.addActionListener(e -> showEventOrganiserDetails(eventOrg, controller));
      allPanel.add(eventBtn);
    }

    mainSection.add(new JScrollPane(upcomingPanel));
    mainSection.add(new JScrollPane(allPanel));
    add(mainSection, BorderLayout.CENTER);

    //  Bottom Section: Read-only event details
    eventDetailPanel = new JPanel();
    JButton signOutButton = new JButton("Sign Out");
    signOutButton.setBackground(Color.WHITE);
    signOutButton.setFocusPainted(false);
    topPanel.add(signOutButton);
    signOutButton.addActionListener(e -> {
      eventConnectView.showPanel("Login");
    });
    eventDetailPanel.setLayout(new BoxLayout(eventDetailPanel, BoxLayout.Y_AXIS));
    add(eventDetailPanel, BorderLayout.SOUTH);
  }

  //  Show event details for vendor-specific event
  private void showEventDetails(Event event, String vendorUsername, Features controller) {
    eventDetailPanel.removeAll();
    eventDetailPanel.setBorder(BorderFactory.createTitledBorder("Event Details"));
    eventDetailPanel.add(new JLabel("Vendor: " + vendorUsername));
    addEventLabels(event);
  }

  //  Show event details for  event org
  private void showEventOrganiserDetails(EventOrganizer eventOrg, Features controller) {

    eventDetailPanel.removeAll();
    eventDetailPanel.setBorder(BorderFactory.createTitledBorder("Event Organiser Details"));
    eventDetailPanel.add(new JLabel("Event Organiser: " +
            eventOrg.getFirstName() + " " + eventOrg.getLastName()));
    eventDetailPanel.add(new JLabel("Email :" + eventOrg.getEmail()));
    eventDetailPanel.add(new JLabel("Mobile Number :" + eventOrg.getPhone()));
    eventDetailPanel.revalidate();
    eventDetailPanel.repaint();
  }

  // Helper to populate event info
  private void addEventLabels(Event event) {
    eventDetailPanel.add(new JLabel("Event Name: " + event.getEventName()));
    eventDetailPanel.add(new JLabel("Description: " + event.getEventDescription()));
    eventDetailPanel.add(new JLabel("Type: " + event.getEventType()));
    eventDetailPanel.add(new JLabel("Start Time: " + event.getEventStart()));
    eventDetailPanel.add(new JLabel("End Time: " + event.getEventEnd()));
    eventDetailPanel.add(new JLabel("Mode: " + event.getMode()));

    if (event.getVenue() != null) {
      eventDetailPanel.add(new JLabel("Venue: " + event.getVenue().getName()));
    }

    eventDetailPanel.revalidate();
    eventDetailPanel.repaint();
  }
}



