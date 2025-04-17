package view;


import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import controller.Features;
import model.Event;
import model.SeatCategory;




public class SeatAllocationPane extends JDialog {
  private static class SeatAllocationGroup {
    JComboBox<Event> eventDropdown;
    JComboBox<SeatCategory> categoryDropdown;
    JSpinner seatCountSpinner;
    JSpinner priceSpinner;
    JPanel panel;

    public SeatAllocationGroup(JComboBox<Event> eventDropdown, JComboBox<SeatCategory> categoryDropdown,
                               JSpinner seatCountSpinner, JSpinner priceSpinner, JPanel panel) {
      this.eventDropdown = eventDropdown;
      this.categoryDropdown = categoryDropdown;
      this.seatCountSpinner = seatCountSpinner;
      this.priceSpinner = priceSpinner;
      this.panel = panel;
    }
  }
  private JPanel formContainer;
  private final List<SeatAllocationGroup> allocationGroups = new ArrayList<>();

  public SeatAllocationPane(Features controller, List<Event> events,
                            List<SeatCategory> seatCategories,EventConnectView eventConnectView) {
    setTitle("Allocate Seats");
    setModal(true);
    setSize(700, 600);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout());

    formContainer = new JPanel();
    formContainer.setLayout(new BoxLayout(formContainer, BoxLayout.Y_AXIS));

    JScrollPane scrollPane = new JScrollPane(formContainer);
    add(scrollPane, BorderLayout.CENTER);

    addSeatForm(events, seatCategories); // Add initial form

    JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    JButton addMoreBtn = new JButton("Add seats for another category");
    JButton saveBtn = new JButton("Save All Allocations");

    addMoreBtn.addActionListener(e -> addSeatForm(events, seatCategories));
    saveBtn.addActionListener(e -> {
      for (SeatAllocationGroup group : allocationGroups) {
        Event event = (Event) group.eventDropdown.getSelectedItem();
        int eventId = ((Event) group.eventDropdown.getSelectedItem()).getEventID();
        event.setEventID(eventId);
        SeatCategory category = (SeatCategory) group.categoryDropdown.getSelectedItem();
        int seatCount = (Integer) group.seatCountSpinner.getValue();
        int price = (Integer) group.priceSpinner.getValue();

        try {
          controller.allocateSeat(event, category.getCategory(), seatCount, price);
          eventConnectView.outputResponse("Successfully allocated seats for category "
                  + category.getCategory() + " and seat count set to : " + seatCount );
        } catch (Exception ex) {
          eventConnectView.outputResponse(ex.getMessage());
        }

      }
      eventConnectView.refreshEventOrganiser(controller);
      dispose(); // close dialog
    });

    bottomPanel.add(addMoreBtn);
    bottomPanel.add(saveBtn);
    add(bottomPanel, BorderLayout.SOUTH);

    setVisible(true);
  }

  private void addSeatForm(List<Event> events, List<SeatCategory> categories) {
    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
    ));

    JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
    JComboBox<Event> eventDropdown = new JComboBox<>(events.toArray(new Event[0]));
    row1.add(new JLabel("Event:"));
    row1.add(eventDropdown);

    JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
    JComboBox<SeatCategory> categoryDropdown = new JComboBox<>(categories.toArray(new SeatCategory[0]));
    row2.add(new JLabel("Seat Category:"));
    row2.add(categoryDropdown);

    JPanel row3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
    JSpinner seatCountSpinner = new JSpinner(new SpinnerNumberModel(10, 0, 10000, 1));
    row3.add(new JLabel("Seat Count:"));
    row3.add(seatCountSpinner);

    JPanel row4 = new JPanel(new FlowLayout(FlowLayout.LEFT));
    JSpinner priceSpinner = new JSpinner(new SpinnerNumberModel(100, 0, 100000, 10));
    row4.add(new JLabel("Price:"));
    row4.add(priceSpinner);

    panel.add(row1);
    panel.add(row2);
    panel.add(row3);
    panel.add(row4);

    // Optional: add a little space between forms
    panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, panel.getPreferredSize().height));
    formContainer.add(Box.createVerticalStrut(10));
    formContainer.add(panel);
    formContainer.revalidate();
    formContainer.repaint();
    SeatAllocationGroup group = new SeatAllocationGroup(eventDropdown, categoryDropdown,
            seatCountSpinner, priceSpinner, panel);
    allocationGroups.add(group);

  }

}
