package flashcards.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.stream.Collectors;

public class CreateDeckPanel extends JPanel {

    public CreateDeckPanel(CardLayout cardLayout, JPanel cardPanel) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        // Etykieta "Podaj nazwę talii"
        JLabel nameLabel = new JLabel("Podaj nazwę talii:", SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 24));
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 40, 0);
        gbc.ipady = 40;
        add(nameLabel, gbc);

        // Pole tekstowe dla nazwy
        JTextField nameField = new JTextField(30);
        nameField.setFont(new Font("Arial", Font.PLAIN, 24));
        gbc.ipadx = 200;
        add(nameField, gbc);

        // Przycisk "Zatwierdź"
        JButton confirmButton = new JButton("Zatwierdź");
        confirmButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String deckName = nameField.getText();
                if (!deckName.isEmpty()) {
                    boolean isCreated = createDeckFile(deckName, CreateDeckPanel.this);
                    if (isCreated) {
                        cardLayout.show(cardPanel, "EditDeckPanel"); // Przechodzi do Okna edycji talii
                    }
                }
            }
        });
        add(confirmButton, gbc);

        // Przycisk "Anuluj"
        JButton cancelButton = new JButton("Anuluj");
        cancelButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "MainPanel"); // Powrót do głównego panelu
            }
        });
        add(cancelButton, gbc);
    }

    private boolean createDeckFile(String deckName, JPanel parentPanel) {
        String formattedName = Arrays.stream(deckName.trim().split("\\s+"))
                .map(word -> word.substring(0, 1).toUpperCase() + word.substring(1))
                .collect(Collectors.joining());

        File directory = new File("Talie");
        if (!directory.exists()) {
            directory.mkdir();
        }

        try {
            File file = new File(directory, formattedName + ".json");

            if (file.createNewFile()) {
                // Tutaj możemy dodać logikę inicjalizacji nowego pliku JSON
                return true; // Plik został utworzony
            } else {
                JOptionPane.showMessageDialog(parentPanel, "Plik o nazwie \"" + formattedName + "\" już istnieje.", "Informacja", JOptionPane.INFORMATION_MESSAGE);
                return false; // Plik już istnieje
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(parentPanel, "Wystąpił błąd przy tworzeniu pliku: " + ex.getMessage(), "Błąd", JOptionPane.ERROR_MESSAGE);
            return false; // Wystąpił błąd
        }
    }

}
