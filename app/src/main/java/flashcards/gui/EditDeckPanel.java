package flashcards.gui;

import javax.swing.*;
import java.awt.*;

public class EditDeckPanel extends JPanel {

    private JLabel label;

    public EditDeckPanel() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        label = new JLabel("TALIA", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(label, gbc);
    }

    public void setLabelText(String text) {
        label.setText(text);
    }
}
