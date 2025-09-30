package Assignment4;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ComboBox {
    public static void main(String[] args) {
        // Create frame
        JFrame frame = new JFrame("ComboBox Example");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Create label to show selected language
        JLabel resultLabel = new JLabel("Programming language Selected: Java");
        resultLabel.setBounds(50, 20, 300, 25);

        // Create combo box with languages
        String[] languages = {"C", "C++", "C#", "Java", "PHP"};
        JComboBox<String> languageBox = new JComboBox<>(languages);
        languageBox.setSelectedItem("Java"); // Set default
        languageBox.setBounds(50, 60, 100, 25);

        // Create button
        JButton showButton = new JButton("Show");
        showButton.setBounds(170, 60, 80, 25);

        // Add action listener to button
        showButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedLanguage = (String) languageBox.getSelectedItem();
                resultLabel.setText("Programming language Selected: " + selectedLanguage);
            }
        });

        // Add components to frame
        frame.add(resultLabel);
        frame.add(languageBox);
        frame.add(showButton);

        // Set frame visible
        frame.setVisible(true);
    }
}

