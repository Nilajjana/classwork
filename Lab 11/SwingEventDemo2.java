import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class SwingEventDemo2 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SwingEventDemo().createAndShowGUI());
    }

    private void createAndShowGUI() {
        JFrame frame = new JFrame("Event Handling Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOS E);
        frame.setSize(500, 500);

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Button Event", createButtonEventPanel());
        tabbedPane.addTab("Time Update", createTimeUpdatePanel());
        tabbedPane.addTab("Dialog Box", createDialogBoxPanel());
        tabbedPane.addTab("Radio Button Event", createRadioButtonEventPanel());
        tabbedPane.addTab("CheckBox Event", createCheckBoxEventPanel());
        tabbedPane.addTab("Simple Calculator", createCalculatorPanel());
        tabbedPane.addTab("List Addition", createListAdditionPanel());
        tabbedPane.addTab("Change Background", createColorChangePanel());
        tabbedPane.addTab("Name Display", createNameDisplayPanel());
        tabbedPane.addTab("Mouse Click Event", createMouseClickPanel());
        tabbedPane.addTab("Toggle Label", createToggleLabelPanel());
        tabbedPane.addTab("Font Size Change", createFontSizePanel());
        tabbedPane.addTab("TextField Submit", createTextFieldSubmitPanel());

        frame.add(tabbedPane);
        frame.setVisible(true);
    }

    private JPanel createTextFieldSubmitPanel() {
        JPanel panel = new JPanel();
        JTextField textField = new JTextField(15);
        JLabel label = new JLabel("Press Enter");
        
        textField.addActionListener(e -> label.setText("You entered: " + textField.getText()));
        
        panel.add(textField);
        panel.add(label);
        return panel;
    }

    private JPanel createToggleLabelPanel() {
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Visible Label");
        JButton button = new JButton("Toggle Visibility");
        
        button.addActionListener(e -> label.setVisible(!label.isVisible()));
        
        panel.add(button);
        panel.add(label);
        return panel;
    }

    private JPanel createFontSizePanel() {
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Adjust Font Size");
        JComboBox<String> fontSizeBox = new JComboBox<>(new String[]{"12", "16", "20", "24"});
        
        fontSizeBox.addActionListener(e -> label.setFont(new Font("Arial", Font.PLAIN, Integer.parseInt((String) fontSizeBox.getSelectedItem()))));
        
        panel.add(fontSizeBox);
        panel.add(label);
        return panel;
    }
}
