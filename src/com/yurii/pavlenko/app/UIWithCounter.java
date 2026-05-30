package com.yurii.pavlenko.app;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

/**
 * Custom frame architecture isolating spacebar hotkey tracking and real-time counter mutations.
 */
public class UIWithCounter extends JFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UIWithCounter app = new UIWithCounter();
            app.setVisible(true);
        });
    }

    /**
     * Constructs the window layout and wires the spacebar event processing layers.
     */
    public UIWithCounter() {
        super("Spacebar Counter Demo");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null);

        // Core visual presentation panel container mapping layout coordinates
        JPanel mainPanel = new JPanel(new BorderLayout());
        add(mainPanel);

        // Explicit visual label displaying the updated spacebar totals
        JLabel counterLabel = new JLabel("Spacepress Counter: 0", JLabel.CENTER);
        counterLabel.setFont(new Font("Arial", Font.BOLD, 22));
        mainPanel.add(counterLabel, BorderLayout.CENTER);

        // Target the physical Spacebar key token without any combined modifier masks
        KeyStroke spaceKey = KeyStroke.getKeyStroke(KeyEvent.VK_SPACE, 0);
        String counterActionToken = "incrementSpaceCounter";

        // Retrieve core maps utilizing the highly stable window-focused input filter bounds
        InputMap inputMap = mainPanel.getInputMap(JPanel.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = mainPanel.getActionMap();

        // Route the physical space keystroke onto our abstract named identity identifier
        inputMap.put(spaceKey, counterActionToken);

        // Bind the named token identifier to the state calculation behavior block
        actionMap.put(counterActionToken, new AbstractAction() {
            private int currentCount = 0; // Encapsulated primitive mutable state field

            @Override
            public void actionPerformed(ActionEvent e) {
                // Execute standard increment and refresh the visual text metrics layout
                currentCount++;
                counterLabel.setText("Spacepress Counter: " + currentCount);
            }
        });
    }
}