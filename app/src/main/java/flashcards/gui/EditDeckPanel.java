package flashcards.gui;

import flashcards.utils.JsonFileManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Optional;

public class EditDeckPanel extends JPanel implements ActionListener {

    private JLabel label;
    private JButton newCardBtn;
    GridBagConstraints gbc = new GridBagConstraints();
    private static JsonFileManager jsonFileManager = new JsonFileManager();
    private HashMap<String, String> flashcards;
    private String filepath;
    private CardLayout cardLayout;
    private JPanel cardPanel;
    public EditDeckPanel(CardLayout cardLayout, JPanel cardPanel, String filepath) {
        setLayout(new GridBagLayout());
        this.cardLayout = cardLayout;
        this.cardPanel = cardPanel;
        this.filepath = filepath;
        flashcards = jsonFileManager.readFromFile(filepath);

        label = new JLabel(filepath.split("/")[1].split("\\.")[0], SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 40, 0);
        gbc.ipady = 40;

        newCardBtn = new JButton("NOWA");
        newCardBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                CreateFlashcardPanel createFlashcardPanel = new CreateFlashcardPanel(cardLayout, cardPanel, filepath, "", "", this);
                cardPanel.add(createFlashcardPanel, "CreateFlashcardPanel");
                cardLayout.show(cardPanel, "CreateFlashcardPanel"); // Przejście do ekranu tworzenia fiszki
            }
        });
        gbc.insets = new Insets(10, 0, 40, 0);
        gbc.ipady = 40;
        gbc.ipadx = 50;

        add(label, gbc);
        flashcards.forEach((frontPart, backPart) -> {
            JPanel flashCardPanel = createCard(frontPart, backPart, cardLayout, cardPanel, filepath);
            add(flashCardPanel, gbc);
        });
        add(newCardBtn, gbc);
    }

    public void setLabelText(String text) {
        label.setText(text);
    }

    private JPanel createCard(String frontText, String backwardText, CardLayout cardLayout, JPanel cardPanel, String filepath) {
        JPanel card = new JPanel();

        JLabel frontLabel = new JLabel(frontText);
        label.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.ipady = 20;

        JLabel backwardLabel = new JLabel(backwardText);
        label.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.ipady = 20;

        JButton editButton = new JButton("EDYTUJ");
        gbc.insets = new Insets(0, 0, 20, 0);
        gbc.ipady = 40;
        gbc.ipadx = 50;

        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                CreateFlashcardPanel createFlashcardPanel = new CreateFlashcardPanel(cardLayout, cardPanel, filepath, frontText, backwardText, this);
                cardPanel.add(createFlashcardPanel, "CreateFlashcardPanel");
                cardLayout.show(cardPanel, "CreateFlashCardPanel"); // Powrót do strony edycji talii
            }
        });

        card.add(frontLabel, gbc);
        card.add(backwardLabel, gbc);
        card.add(editButton, gbc);

        return card;
    }
    private void  setInGrid (Component component, int y){
        gbc.gridx=1;
        gbc.gridy=y;
        add (component, gbc);
    }

    public void actionPerformed(ActionEvent e){
        System.out.println("here");
        HashMap<String, String> flashcards = jsonFileManager.readFromFile(filepath);
        flashcards.forEach((frontPart, backPart) -> {
            JPanel flashCardPanel = createCard(frontPart, backPart, cardLayout, cardPanel, filepath);
            add(flashCardPanel, gbc);
        });
    }
}
