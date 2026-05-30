# Component Event Interaction: UI Spacebar Counter (JavaBasics_Task_516_V0.1)

## 📖 Description
In interactive event-driven desktop architectures, tracking specific structural keystrokes to mutate numeric states is a fundamental requirement. This project implements a reliable keyboard-driven counter dashboard using Java Swing's **Key Bindings** framework. By registering the physical **`SPACE`** key matrix inside the underlying panel's **`InputMap`** with the **`WHEN_IN_FOCUSED_WINDOW`** focus threshold, the application guarantees consistent gesture capture regardless of internal component focus. Each trigger dispatches to a dedicated action inside the **`ActionMap`**, which increments an encapsulated state tracker and safely updates a **`JLabel`** presentation counter display in real time.

## 📋 Requirements Compliance
- **Focused Window Matrix**: Leveraged `WHEN_IN_FOCUSED_WINDOW` to capture spacebar dispatches reliably.
- **Spacebar Key Interception**: Bound the `KeyEvent.VK_SPACE` structural key to a custom action token.
- **Encapsulated State Mutation**: Managed the tracking calculation safely within the lifecycle of the action instance.
- **Dynamic Text Refactoring**: Updated the visual layout metrics of a central `JLabel` layout component instantly.

## 🚀 Architectural Stack
- Java 17+ (Java AWT Event Delegation Model, Java Swing)

## 🏗️ Implementation Details
- **UIWithCounter**: The orchestration window framing the interactive workspace layout and wiring hotkey mapping dictionaries.

## 📋 Expected result
*(Every single press of the Spacebar key increments the value displayed inside the frame instantly)*
```text
Spacepress Counter: 1
Spacepress Counter: 2
Spacepress Counter: 3
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_516/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── UIWithCounter.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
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

public class UIWithCounter extends JFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UIWithCounter app = new UIWithCounter();
            app.setVisible(true);
        });
    }

    public UIWithCounter() {
        super("Spacebar Counter Demo");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        add(mainPanel);

        JLabel counterLabel = new JLabel("Spacepress Counter: 0", JLabel.CENTER);
        counterLabel.setFont(new Font("Arial", Font.BOLD, 22));
        mainPanel.add(counterLabel, BorderLayout.CENTER);

        KeyStroke spaceKey = KeyStroke.getKeyStroke(KeyEvent.VK_SPACE, 0);
        String counterActionToken = "incrementSpaceCounter";

        InputMap inputMap = mainPanel.getInputMap(JPanel.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = mainPanel.getActionMap();

        inputMap.put(spaceKey, counterActionToken);

        actionMap.put(counterActionToken, new AbstractAction() {
            private int currentCount = 0;

            @Override
            public void actionPerformed(ActionEvent e) {
                currentCount++;
                counterLabel.setText("Spacepress Counter: " + currentCount);
            }
        });
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
