package flashcards.gui;

import javax.swing.*;
import java.awt.*;

public class ReviewDeckPanel extends JPanel {

    public ReviewDeckPanel() {
        setLayout(new BorderLayout());
        add(new JLabel("Okno przeglądu talii", SwingConstants.CENTER), BorderLayout.CENTER);
        // Możesz tu dodać więcej komponentów związanych z przeglądaniem talii
    }
}
