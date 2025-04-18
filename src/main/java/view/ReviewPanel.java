package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.Border;

import model.Event;
import model.Review;
import model.User;

public class ReviewPanel extends JPanel {

  private StarRatingPanel starRatingPanel;
  private JTextArea contentArea;
  private JTextField titleField;
  private User user;
  private Event event;
  private Review review;

  public ReviewPanel(Review review, User user, Event event) {
    this.user = user;
    this.event = event;
    this.review = review;
    setLayout(new GridBagLayout());
    setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(5, 5, 5, 5);
    gbc.anchor = GridBagConstraints.WEST;

    Font labelFont = new Font("SansSerif", Font.BOLD, 14);
    Font valueFont = new Font("SansSerif", Font.PLAIN, 14);
    Font titleFont = new Font("SansSerif", Font.BOLD, 14);

    // Rating
    gbc.gridx = 0;
    gbc.gridy = 0;
    int rating = review != null ? review.getRating() : 0;
    starRatingPanel = new StarRatingPanel(5, rating);
    add(starRatingPanel, gbc);

    // Title
    gbc.gridx = 0;
    gbc.gridy++;
    String title = review != null ? review.getTitle() : null;
    titleField = new JTextField(title);
    titleField.setFont(titleFont);
    titleField.setBackground(getBackground());
    titleField.setBorder(null);
    titleField.setEditable(false);
    titleField.setMinimumSize(new Dimension(330, 40));
    titleField.setPreferredSize(new Dimension(330, 40));
    titleField.setMaximumSize(new Dimension(330, 40));
    add(titleField, gbc);

    // Content
    gbc.gridx = 0;
    gbc.gridy++;
    String content = review != null ? review.getContent() : null;
    contentArea = new JTextArea(content, 3, 30);
    contentArea.setLineWrap(true);
    contentArea.setWrapStyleWord(true);
    contentArea.setFont(valueFont);
    contentArea.setEditable(false);
    contentArea.setBackground(getBackground());
    JScrollPane contentScrollPane = new JScrollPane(contentArea);
    contentScrollPane.setBorder(null);
    add(contentScrollPane, gbc);
  }

  public Review getReview() {
    if(review == null) {
      return new Review(null, titleField.getText(), contentArea.getText(),
              starRatingPanel.getRating(), user, event);
    }
    return new Review(review.getId(), titleField.getText(), contentArea.getText(),
            starRatingPanel.getRating(), user, event);
  }

  @Override
  public void setEnabled(boolean enabled) {
    super.setEnabled(enabled);
    Border bottomBorder = BorderFactory.createMatteBorder(
            0, 0, 2, 0, Color.BLACK // top, left, bottom, right, color
    );
    starRatingPanel.setEnabled(enabled);
    contentArea.setEditable(enabled);
    titleField.setEditable(enabled);
    if (enabled) {
      contentArea.setBorder(bottomBorder);
      titleField.setBorder(bottomBorder);
    }
    titleField.setBackground(getBackground());
  }
}
