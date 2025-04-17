package view;

import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JToggleButton;

import controller.Features;
import model.Event;
import model.SeatAllocation;
import model.Ticket;

public class ChooseSeatsPanel extends JPanel {

  private List<Map<String, JToggleButton>> seats;

  private List<SeatAllocation> seatAllocations;

  private final Icon emptySeat;
  private final Icon filledSeat;

  public ChooseSeatsPanel(Event event, Features features) {
    emptySeat = new ImageIcon(Objects.requireNonNull(getClass()
            .getResource("/images/chair_empty.png")));
    filledSeat = new ImageIcon(Objects.requireNonNull(getClass()
            .getResource("/images/chair_filled.png")));
    seats = new ArrayList<>();
    seatAllocations = event.getSeatAllocation();
    GridLayout layout = new GridLayout();
    setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    int c = 0;
    for (SeatAllocation seatAllocation : seatAllocations) {
      Map<String, Boolean> selectedSeats = features.getSeatList(event,
              seatAllocation.getCategory());
      JLabel categoryLabel = new JLabel(seatAllocation.getCategory());
      categoryLabel.setAlignmentX(CENTER_ALIGNMENT);
      add(categoryLabel);
      JPanel seatPanel = new JPanel();
      layout.setColumns(6);
      layout.setRows(0);
      seatPanel.setLayout(layout);
      Map<String, JToggleButton> seatButtons = new TreeMap<>();
      for (String seat : selectedSeats.keySet()) {
        JToggleButton seatButton = createSeatsButton(selectedSeats, seat, c);
        seatPanel.add(seatButton);
        seatButtons.put(seat, seatButton);
      }
      seats.add(seatButtons);
      updateSeats(selectedSeats, c);
      add(seatPanel);
      c++;
    }
  }

  private JToggleButton createSeatsButton(Map<String, Boolean> selectedSeats, String seatNum,
                                          int allocationIndex) {
    JToggleButton button = new JToggleButton();
    button.setRolloverEnabled(true);
    button.setFocusPainted(false);
    button.setBorderPainted(false);
    button.setContentAreaFilled(false);
    button.setIcon(emptySeat); // Replace with your image path
    button.setSelectedIcon(filledSeat);
    button.setText("<html><div style='position: relative; top: -20px; left: -20px'>" + seatNum +
            "</div></html>");
    button.setFont(new Font("Arial", Font.PLAIN, 10));
    if (selectedSeats.get(seatNum)) {
      button.setEnabled(false);
    }

    button.addMouseListener(new MouseAdapter() {
      @Override
      public void mouseEntered(MouseEvent e) {
        if (!button.isEnabled()) {
          return;
        }
        if (button.isSelected()) {
          return;
        }
        button.setSelected(true);
      }

      @Override
      public void mouseExited(MouseEvent e) {
        if (!button.isEnabled()) {
          return;
        }
        updateSeats(selectedSeats, allocationIndex);
      }

      @Override
      public void mouseClicked(MouseEvent e) {
        if (!button.isEnabled()) {
          return;
        }
        if (button.isSelected()) {
          selectedSeats.put(seatNum, false);
        }
        else {
          selectedSeats.put(seatNum, true);
        }
        updateSeats(selectedSeats, allocationIndex);
      }
    });
    return button;
  }

  private void updateSeats(Map<String, Boolean> selectedSeats, int allocationIndex) {
    for (Map.Entry<String, Boolean> entry : selectedSeats.entrySet()) {
      seats.get(allocationIndex).get(entry.getKey()).setSelected(selectedSeats.get(entry.getKey()));
    }
  }

  public Map<String, List<String>> getSelectedSeats() {
    Map<String, List<String>> selectedSeats = new TreeMap<>();
    int c = 0;
    for (Map<String, JToggleButton> seatButtons : seats) {
      String category = seatAllocations.get(c).getCategory();
      List<String> selectedSeatNumbers = new ArrayList<>();
      for (String seatNumber : seatButtons.keySet()) {
        if (seatButtons.get(seatNumber).isSelected() && seatButtons.get(seatNumber).isEnabled()) {
          selectedSeatNumbers.add(seatNumber);
        }
      }
      selectedSeats.put(category, selectedSeatNumbers);
      c++;
    }
    return selectedSeats;
  }
}
