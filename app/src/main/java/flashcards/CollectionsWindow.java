package flashcards;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class CollectionsWindow implements ActionListener {
    public CollectionsWindow() {
        JFrame frame = new JFrame();
        addCloseListener(frame);
        getInfo(frame);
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

    public void getInfo(JFrame frame) {
        JLabel label = new JLabel("Collections window");
        label.setBounds(100, 100, 100, 100);
        frame.add(label);
        frame.setSize(450,450);
        frame.setLayout(null);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

    }
}
