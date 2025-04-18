package view;

import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Objects;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.JToggleButton;

public class StarRatingPanel extends JPanel {

  private int rating = 0;
  private int stars = 0;
  private final Icon emptyStar;
  private final Icon filledStar;
  private JToggleButton[] starButtons;

  public StarRatingPanel(int numberOfStars, int rating) {
    this.rating = rating;
    this.stars = numberOfStars;
    starButtons = new JToggleButton[stars];
    emptyStar = new ImageIcon(Objects.requireNonNull(getClass()
            .getResource("/images/empty_star.png")));
    filledStar = new ImageIcon(Objects.requireNonNull(getClass()
            .getResource("/images/filled_star.png")));
    setLayout(new FlowLayout());
    for (int i = 0; i < numberOfStars; i++) {
      JToggleButton starButton = createStarButton(i);
      if (i < rating) {
        starButton.setSelected(true);
      }
      starButtons[i] = starButton;
      add(starButton);
    }
  }

  private JToggleButton createStarButton(int starValue) {
    JToggleButton button = new JToggleButton();
    button.setRolloverEnabled(true);
    button.setFocusPainted(false);
    button.setBorderPainted(false);
    button.setContentAreaFilled(false);
    button.setIcon(emptyStar); // Replace with your image path
    button.setSelectedIcon(filledStar); // Replace with your image path
    button.setDisabledIcon(emptyStar);
    button.setDisabledSelectedIcon(filledStar);

    button.addMouseListener(new MouseAdapter() {
      @Override
      public void mouseEntered(MouseEvent e) {
        if (!button.isEnabled()) {
          return;
        }
        updateStars(starValue + 1);
      }

      @Override
      public void mouseExited(MouseEvent e) {
        if (!button.isEnabled()) {
          return;
        }
        updateStars(rating);
      }

      @Override
      public void mouseClicked(MouseEvent e) {
        if (!button.isEnabled()) {
          return;
        }
        rating = starValue + 1;
        updateStars(rating);
        // You can add additional logic here to handle the selected rating
      }
    });

    button.addActionListener(e -> {
      //updateStars(starValue);
    });
    return button;
  }

  private void updateStars(int selectedStar) {
    for (int i = 0; i < stars; i++) {
      starButtons[i].setSelected(i < selectedStar);
    }
  }

  @Override
  public void setEnabled(boolean enabled) {
    super.setEnabled(enabled);
    for (int i = 0; i < starButtons.length; i++) {
      starButtons[i].setEnabled(enabled);
    }
  }

  public int getRating() {
    return rating;
  }

}
