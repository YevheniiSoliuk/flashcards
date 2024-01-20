package flashcards.gui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel cardPanel;

    public MainFrame() {
        super("Fiszki");

        // Ustawienie rozmiaru i domyślnej operacji zamknięcia okna
        setSize(400, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrowanie okna

        // Inicjalizacja CardLayout i panelu kart
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // Tworzenie i dodawanie paneli do cardPanel
        MainPanel mainPanel = new MainPanel(cardLayout, cardPanel);
        CreateDeckPanel createDeckPanel = new CreateDeckPanel(cardLayout, cardPanel);
        EditDeckPanel editDeckPanel = new EditDeckPanel();
        ReviewDeckPanel reviewDeckPanel = new ReviewDeckPanel();


        // Dodawanie paneli do cardPanel
        cardPanel.add(mainPanel, "MainPanel");
        cardPanel.add(createDeckPanel, "CreateDeckPanel");
        cardPanel.add(editDeckPanel, "EditDeckPanel");
        cardPanel.add(reviewDeckPanel, "ReviewDeckPanel");

        // Dodanie cardPanel do JFrame
        add(cardPanel);


        // Ustawienie widoczności okna
        setVisible(true);
    }
}
