package flashcards.gui;

import flashcards.utils.JsonFileManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CreateFlashcardPanel extends JPanel {
    GridBagConstraints gbc = new GridBagConstraints();
    JTextField frontFlashcardField, backwardFlashcardField;
    public CreateFlashcardPanel(CardLayout cardLayout, JPanel cardPanel, String filepath, String frontPart, String backPart, ActionListener actionListener) {
        setLayout(new GridBagLayout());

        // Etykieta "Przód fiszki"
        JLabel frontFlashcardLabel = new JLabel("Przód fiszki:", SwingConstants.CENTER);
        frontFlashcardLabel.setFont(new Font("Arial", Font.PLAIN, 24));
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.ipady = 10;
        setInGrid(frontFlashcardLabel, 0);

        // Pole tekstowe dla przodu fiszki
        frontFlashcardField = new JTextField(30);
        frontFlashcardField.setText(frontPart);
        frontFlashcardField.setFont(new Font("Arial", Font.PLAIN, 24));
        gbc.ipadx = 200;
        setInGrid(frontFlashcardField, 1);

        // Etykieta "Tył fiszki"
        JLabel backwardFlashcardLabel = new JLabel("Tył fiszki:", SwingConstants.CENTER);
        backwardFlashcardLabel.setFont(new Font("Arial", Font.PLAIN, 24));
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.ipady = 10;
        setInGrid(backwardFlashcardLabel, 2);

        // Pole tekstowe dla tyłu fiszki
        backwardFlashcardField = new JTextField(30);
        backwardFlashcardField.setText(backPart);
        backwardFlashcardField.setFont(new Font("Arial", Font.PLAIN, 24));
        gbc.ipadx = 200;
        setInGrid(backwardFlashcardField, 3);

        // Przycisk "Zatwierdź"
        JButton confirmButton = new JButton("Zatwierdź");
        gbc.insets = new Insets(40, 0, 10, 0);
        gbc.ipady = 40;
        gbc.ipadx = 50;
        confirmButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String frontName = frontFlashcardField.getText();
                String backName = backwardFlashcardField.getText();

                if (frontName.isEmpty() || backName.isEmpty()) {
                    JOptionPane.showMessageDialog(cardPanel, "Podaj przód i tył fiszki.", "Informacja", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JsonFileManager jsonFileManager = new JsonFileManager();
                    jsonFileManager.writeToFile(filepath, frontName, backName);

                    clearFields();
                    cardLayout.show(cardPanel, "EditDeckPanel"); // Powrót do strony edycji talii
                }
            }
        });
        confirmButton.addActionListener(actionListener);
        setInGrid(confirmButton, 4);

        // Przycisk "Anuluj"
        JButton cancelButton = new JButton("Anuluj");
        gbc.insets = new Insets(10, 0, 40, 0);
        gbc.ipady = 40;
        gbc.ipadx = 50;
        cancelButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearFields();
                cardLayout.show(cardPanel, "EditDeckPanel"); // Powrót do strony edycji talii
            }
        });
        setInGrid(cancelButton, 5);
    }

    private void  setInGrid (Component component, int y){
        gbc.gridx=1;
        gbc.gridy=y;
        add (component, gbc);
    }

    private void clearFields () {
        frontFlashcardField.setText("");
        backwardFlashcardField.setText("");
    }
}
