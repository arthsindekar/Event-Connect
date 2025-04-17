package view;

import java.awt.CardLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

import controller.Features;
import model.Audience;
import model.City;
import model.User;

public class EventConnectViewImpl extends JFrame implements EventConnectView {

  private CardLayout cardLayout;
  private JPanel mainPanel;
  private AudiencePanel audiencePanel;

  public EventConnectViewImpl() {
    cardLayout = new CardLayout();
    mainPanel = new JPanel(cardLayout);
  }

  public void addFeatures(Features features) {
    City city1 = new City("Boston", "MA");
    User audience = new Audience("aud1", "Utkarsh", "Khursale", "XYZ", "umk@gmail.com", null, 24,
            city1,"Veg", null);
    audiencePanel = new AudiencePanel(audience, features, this);
    mainPanel.add(audiencePanel, "Audience");
    add(mainPanel);
    cardLayout.show(mainPanel, "Audience");
    setTitle("Event Connect");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(800, 600);
    setLocationRelativeTo(null);
    setVisible(true);
  }


}
