package flashcards;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class CreateCollectionWindow implements ActionListener {
    public JLabel frontText;
    public JLabel backText;
    public JTextField frontTextInput;
    public JTextField backTextInput;
    public JButton createBtn;

    public CreateCollectionWindow() {
        JFrame frame = new JFrame();
        addCloseListener(frame);
        createCollection(frame);
    }

    public void addCloseListener(JFrame frame)
    {
        frame.addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent event)
            {
                frame.dispose();
            }
        });
    }

    public void createCollection(JFrame frame) {
        this.frontTextInput = new JTextField();
        this.backTextInput = new JTextField();
        this.frontText = new JLabel();
        this.backText = new JLabel();
        this.createBtn = new JButton("Create");

        this.frontText.setBounds(50, 25, 100, 30);
        this.frontTextInput.setBounds(50, 45, 100, 30);
        this.backText.setBounds(160, 25, 100, 30);
        this.backTextInput.setBounds(160, 45, 100, 20);
        this.createBtn.setBounds(200, 100, 100, 30);

        this.createBtn.addActionListener(this);

        frame.add(this.frontText);
        frame.add(this.backText);
        frame.add(this.backTextInput);
        frame.add(this.frontTextInput);
        frame.add(this.createBtn);
        frame.setSize(450,450);
        frame.setLayout(null);
        frame.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        this.frontText.setText(frontTextInput.getText());
        this.backText.setText(backTextInput.getText());
    }
}
