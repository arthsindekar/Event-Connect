package view;

import java.awt.*;
import java.util.List;

import javax.swing.*;

import controller.Features;
import model.EventOrganizer;
import model.Vendor;
import model.Event;

public class ShowVendorsPanel extends JPanel {
  private JPanel vendorListPanel;
  private JPanel vendorDetailPanel;
  private JScrollPane scrollPane;
  private Features controller; // Interface to interact with backend
  private EventOrganizer currentOrganizer;
  private List<Event> eventList;
  EventConnectView eventConnectView;
  public ShowVendorsPanel(Features controller, EventOrganizer currentOrganizer,
                          List<Event> eventList, EventConnectView eventConnectView) {
    this.eventConnectView = eventConnectView;
    this.eventList = eventList;
    this.currentOrganizer = currentOrganizer;
    this.controller = controller;
    setLayout(new BorderLayout());

    vendorListPanel = new JPanel();
    vendorListPanel.setLayout(new BoxLayout(vendorListPanel, BoxLayout.Y_AXIS));

    scrollPane = new JScrollPane(vendorListPanel);
    scrollPane.setPreferredSize(new Dimension(250, 400));
    add(scrollPane, BorderLayout.WEST);

    vendorDetailPanel = new JPanel();
    vendorDetailPanel.setLayout(new BoxLayout(vendorDetailPanel, BoxLayout.Y_AXIS));
    add(vendorDetailPanel, BorderLayout.CENTER);

    loadVendors();
  }

  private void loadVendors() {
    List<Vendor> vendors = controller.getAllVendorsForOrganiser(currentOrganizer);

    vendorListPanel.removeAll();
    for (Vendor vendor : vendors) {
      String name = vendor.getFirstName() + " " + vendor.getLastName();
      JButton vendorButton = new JButton(name);
      vendorButton.setAlignmentX(Component.LEFT_ALIGNMENT);

      vendorButton.addActionListener(e -> showVendorDetails(vendor,eventList));
      vendorListPanel.add(vendorButton);
      vendorListPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    }

    vendorListPanel.revalidate();
    vendorListPanel.repaint();
  }

  private void showVendorDetails(Vendor vendor,List<Event> eventList) {
    vendorDetailPanel.removeAll();

    vendorDetailPanel.add(new JLabel("First Name: " + vendor.getFirstName()));
    vendorDetailPanel.add(new JLabel("Last Name: " + vendor.getLastName()));
    vendorDetailPanel.add(new JLabel("Email: " + vendor.getEmail()));
    vendorDetailPanel.add(new JLabel("Mobile: " + vendor.getPhone()));
    vendorDetailPanel.add(new JLabel("Service Fee in $: " + vendor.getServiceFee()));
    vendorDetailPanel.add(Box.createRigidArea(new Dimension(0, 10)));

    JButton hireButton = new JButton("Hire Vendor");
    hireVendorButton(vendor, eventList, hireButton);

    vendorDetailPanel.add(hireButton);
    vendorDetailPanel.revalidate();
    vendorDetailPanel.repaint();
  }

  private void hireVendorButton(Vendor vendor, List<Event> eventList, JButton hireButton) {
    hireButton.addActionListener(e -> {
      // Create the dialog panel
      JPanel dialogPanel = new JPanel();
      dialogPanel.setLayout(new BoxLayout(dialogPanel, BoxLayout.Y_AXIS));
      dialogPanel.add(new JLabel("Select an event to hire the vendor:"));

      // Create JComboBox with event names
      JComboBox<String> eventDropdown = new JComboBox<>();
      for (Event event : eventList) {
        eventDropdown.addItem(event.getEventName());
      }
      dialogPanel.add(eventDropdown);

      dialogPanel.add(Box.createRigidArea(new Dimension(0, 10)));

      // Confirm button
      JButton confirmButton = new JButton("Confirm Hire");
      dialogPanel.add(confirmButton);

      // Create dialog
      JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Confirm Hire", true);
      dialog.setContentPane(dialogPanel);
      dialog.pack();
      dialog.setLocationRelativeTo(this);

      // Handle confirm click
      confirmButton.addActionListener(ae -> {
        int selectedIndex = eventDropdown.getSelectedIndex();
        if (selectedIndex >= 0) {
          Event selectedEvent = eventList.get(selectedIndex);
          selectedEvent.setEventOrganizer(currentOrganizer);
          vendor.getUsername();

          try {
            controller.hireVendorForEvent(vendor, selectedEvent);
            this.eventConnectView.outputResponse("Hired vendor " +
                    vendor.getFirstName() + " " + vendor.getLastName() + " for event : " +
                    selectedEvent.getEventName());
          } catch (Exception ex) {
            this.eventConnectView.outputResponse(ex.getMessage());
          }
          eventConnectView.refreshEventOrganiser(controller);
          dialog.dispose();
        }
      });

      dialog.setVisible(true);
    });
  }
}

