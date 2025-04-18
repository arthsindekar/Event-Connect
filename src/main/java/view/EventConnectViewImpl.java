package view;

import java.awt.CardLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

import controller.Features;
import model.Audience;
import model.City;
import model.Performer;
import model.User;


import java.util.List;

import javax.swing.*;

import controller.Features;
import model.Event;
import model.EventOrganizer;
import model.SeatCategory;
import model.Vendor;
import model.Venue;

public class EventConnectViewImpl extends JFrame implements EventConnectView {

  private JPanel mainPanel;
  List<SeatCategory> seatCategories;
  SeatCategory seatCategory;
  private CardLayout cardLayout;
  private AudiencePanel audiencePanel;
  private EventOrganiserPanel eventOrganizerPanel;
  private UserRegistrationPanel audienceRegistrationPanel;
  private UserRegistrationPanel eventOrganizerRegistrationPanel;
  private UserRegistrationPanel performerRegistrationPanel;
  private UserRegistrationPanel vendorRegistrationPanel;
  private PerformerPanel performerPanel;
  private VendorPanel vendorPanel;




  public EventConnectViewImpl() {
    cardLayout = new CardLayout();
    mainPanel = new JPanel(cardLayout);
  }

  public void addFeatures(Features features) {

    audienceRegistrationPanel = new AudienceRegistrationPanel(this, features);
    audienceRegistrationPanel.setBorder(BorderFactory.createTitledBorder("Audience Registration"));
    mainPanel.add(audienceRegistrationPanel, "AudienceSignup");

    eventOrganizerRegistrationPanel = new EventOrganizerRegistrationPanel(this, features);
    eventOrganizerRegistrationPanel.setBorder(BorderFactory.createTitledBorder("Event Organizer " +
            "Registration"));
    mainPanel.add(eventOrganizerRegistrationPanel, "EventOrganizerSignup");

    performerRegistrationPanel = new PerformerRegistrationPanel(this, features);
    performerRegistrationPanel.setBorder(BorderFactory.createTitledBorder("Performer " +
            "Registration"));
    mainPanel.add(performerRegistrationPanel, "PerformerSignup");

    vendorRegistrationPanel = new VendorRegistrationPanel(this, features);
    vendorRegistrationPanel.setBorder(BorderFactory.createTitledBorder("Vendor Registration"));
    mainPanel.add(vendorRegistrationPanel, "VendorSignup");

    LoginPanel loginPanel = new LoginPanel(this, features);
    loginPanel.setBorder(BorderFactory.createTitledBorder("Login"));
    mainPanel.add(loginPanel, "Login");
    cardLayout.show(mainPanel, "Login");
    add(mainPanel);
    //cardLayout.show(mainPanel, "Audience");
    //cardLayout.show(mainPanel, "EventOrganizer");
    setTitle("Event Connect");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(800, 600);
    setLocationRelativeTo(null);
    setVisible(true);
  }

  @Override
  public void refreshEventOrganiser(Features features) {
    mainPanel.remove(eventOrganizerPanel);
    EventOrganizer eventOrganizer = new EventOrganizer();
    eventOrganizer.setUsername("org1");
    eventOrganizerPanel = new EventOrganiserPanel(eventOrganizer, features,this);
    mainPanel.add(eventOrganizerPanel, "EventOrganizer");

    cardLayout.show(mainPanel, "EventOrganizer");
    repaint();
    revalidate();
  }

  @Override
  public void refreshPerformer(Features features) {
    mainPanel.remove(performerPanel);
    Performer performer = new Performer();
    performer.setUsername("perf1");
    performerPanel = new PerformerPanel(performer, features,this);
    mainPanel.add(performerPanel, "Performer");
    cardLayout.show(mainPanel, "Performer");
    repaint();
    revalidate();
  }

  @Override
  public void outputResponse(String data) {
    JOptionPane.showMessageDialog(this, data, "Message",
            JOptionPane.INFORMATION_MESSAGE);
  }

  private void assignAudiencePanel(Features features, User audience) {
    audiencePanel = new AudiencePanel(audience, features, this);
  }

  public void audiencePageRefresh(Features features, User audience) {
    mainPanel.remove(audiencePanel);
    assignAudiencePanel(features, audience);
    mainPanel.add(audiencePanel, "Audience");
    cardLayout.show(mainPanel, "Audience");
    repaint();
    revalidate();
  }

  public void traverseToRoleRegistration(String role) {
    switch(role) {
      case "Audience":
        cardLayout.show(mainPanel, "AudienceSignup");
        break;
      case "Event Organizer":
        cardLayout.show(mainPanel, "EventOrganizerSignup");
        break;
      case "Performer":
        cardLayout.show(mainPanel, "PerformerSignup");
        break;
      case "Vendor":
        cardLayout.show(mainPanel, "VendorSignup");
        break;
      default:
    }
  }

  public void traverseToHomepage(String role, User user, Features features) {
    switch(role) {
      case "Audience":
        audiencePanel = new AudiencePanel(user, features, this);
        mainPanel.add(audiencePanel, "Audience");
        break;
      case "Event Organizer":
        eventOrganizerPanel = new EventOrganiserPanel((EventOrganizer) user, features,this);
        mainPanel.add(eventOrganizerPanel, "Event Organizer");
        break;
      case "Performer":
        performerPanel = new PerformerPanel((Performer) user, features, this);
        mainPanel.add(performerPanel, "Performer");
        break;
      case "Vendor":
        vendorPanel = new VendorPanel((Vendor) user, features, this);
        mainPanel.add(vendorPanel, "Vendor");
        break;
      case "Admin":
        cardLayout.show(mainPanel, "AdminSignup");
      default:
    }
    showPanel(role);
  }

  public void showPanel(String panelName) {
    cardLayout.show(mainPanel, panelName);
  }


}
