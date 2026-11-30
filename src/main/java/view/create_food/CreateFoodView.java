package view.create_food;

import entity.Building;
import entity.FoodType;
import entity.Location;
import entity.Subject;
import interface_adapter.create_food.CreateFoodController;
import interface_adapter.create_food.CreateFoodViewModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Set;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * View for creating a food event.
 */
public class CreateFoodView extends JPanel {
  private final CreateFoodController controller;
  private final CreateFoodViewModel viewModel;
  private final JTextField titleField = new JTextField();
  private final JTextArea descriptionArea = new JTextArea(4, 20);
  private final JTextField roomField = new JTextField();
  private final JTextField expirationField = new JTextField();
  private final JComboBox<FoodType> foodTypeBox = new JComboBox<>(FoodType.values());
  private final JComboBox<Subject> subjectBox = new JComboBox<>(Subject.values());
  private final JCheckBox registrationBox = new JCheckBox("Registration required");
  private final JButton createButton = new JButton("Create Food Event");

  private final JComboBox<Building> buildingBox = new JComboBox<>();

  /**
   * Constructs the Create Food Event view.
   */
  public CreateFoodView(
          List<Building> buildings,
          CreateFoodController controller,
          CreateFoodViewModel viewModel) {

    this.controller = controller;
    this.viewModel = viewModel;
    for (Building building : buildings) {
      buildingBox.addItem(building);
    }
    setLayout(new BorderLayout(10, 10));
    setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
    JLabel heading = new JLabel("Create Food Event");
    add(heading, BorderLayout.NORTH);

    JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));
    form.add(new JLabel("Title:"));
    form.add(titleField);

    form.add(new JLabel("Description:"));
    form.add(new JScrollPane(descriptionArea));

    form.add(new JLabel("Building:"));
    form.add(buildingBox);

    form.add(new JLabel("Room Number:"));
    form.add(roomField);

    form.add(new JLabel("Food Type:"));
    form.add(foodTypeBox);

    form.add(new JLabel("Related Subject:"));
    form.add(subjectBox);

    form.add(new JLabel("Expiration (yyyy-MM-dd HH:mm):"));
    form.add(expirationField);

    form.add(new JLabel("Registration:"));
    form.add(registrationBox);

    add(form, BorderLayout.CENTER);
    add(createButton, BorderLayout.SOUTH);

    createButton.addActionListener(event -> {
      try {
        LocalDateTime expiresAt = getExpirationTime();
        JOptionPane.showMessageDialog(
                      this,
                      "Expiration time: " + expiresAt
        );
      } catch (DateTimeParseException exception) {
        JOptionPane.showMessageDialog(
                  this,
                      "Please enter a valid expiration time.\n"
                              + "Format: yyyy-MM-dd HH:mm",
                      "Invalid Date",
                      JOptionPane.ERROR_MESSAGE
        );
      }
    });
  }

  private LocalDateTime getExpirationTime() {
    DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    return LocalDateTime.parse(
            expirationField.getText().trim(), formatter);
  }

  private void createFoodEvent() {
    try {
      LocalDateTime expiresAt = getExpirationTime();

      Building building = (Building) buildingBox.getSelectedItem();

      if (building == null) {
        JOptionPane.showMessageDialog(
                    this,
                    "Please select a building.",
                    "Missing Building",
                    JOptionPane.ERROR_MESSAGE
        );
        return;
      }

      Location location = new Location(
                    building,
                    roomField.getText().trim()
      );

      FoodType selectedFoodType =
                (FoodType) foodTypeBox.getSelectedItem();

      Subject selectedSubject =
                (Subject) subjectBox.getSelectedItem();

      if (selectedFoodType == null || selectedSubject == null) {
        JOptionPane.showMessageDialog(
                    this,
                    "Please select a food type and a subject.",
                    "Missing Selection",
                    JOptionPane.ERROR_MESSAGE
        );
        return;
      }

      controller.execute(
                    titleField.getText().trim(),
                    descriptionArea.getText().trim(),
                    location,
                    Set.of(selectedFoodType),
                    Set.of(selectedSubject),
                    registrationBox.isSelected(),
                    expiresAt
      );

      JOptionPane.showMessageDialog(
                    this,
                    viewModel.getMessage()
      );

    } catch (DateTimeParseException exception) {
      JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid expiration time.\n"
                            + "Format: yyyy-MM-dd HH:mm",
                    "Invalid Date",
                    JOptionPane.ERROR_MESSAGE
      );
    }
  }
}
