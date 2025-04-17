package view;

import java.awt.CardLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

import controller.Features;
import model.Audience;
import model.City;
import model.Performer;
import model.User;



import java.awt.*;
import java.util.ArrayList;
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
  private PerformerPanel performerPanel;
  private VendorPanel vendorPanel;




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
    Performer performer = new Performer();
    performer.setUsername("perf1");
    Vendor vendor = new Vendor();
    vendor.setUsername("vendor1");
    vendor.setCity(new City("New York", "NY"));
    performerPanel = new PerformerPanel(performer,features,this);

    vendorPanel =  new VendorPanel(vendor,features);
    eventOrganizerPanel = new EventOrganiserPanel(eventOrganizer, features,this);
    mainPanel.add(audiencePanel, "Audience");
    mainPanel.add(eventOrganizerPanel, "EventOrganizer");
    mainPanel.add(performerPanel, "Performer");
    mainPanel.add(vendorPanel, "Vendor");
    add(mainPanel);
    // cardLayout.show(mainPanel, "Audience");
    cardLayout.show(mainPanel, "EventOrganizer");
    //cardLayout.show(mainPanel, "Performer");
    //cardLayout.show(mainPanel, "Vendor");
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


}
