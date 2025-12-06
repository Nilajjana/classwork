import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SwingDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SwingDemo().createAndShowGUI());
    }

    private void createAndShowGUI() {
        JFrame frame = new JFrame("Swing Components Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Greeting", createGreetingPanel());
        tabbedPane.addTab("Text Input", createTextInputPanel());
        tabbedPane.addTab("Buttons & Colors", createButtonPanel());
        tabbedPane.addTab("Radio Buttons", createRadioButtonPanel());
        tabbedPane.addTab("CheckBox", createCheckBoxPanel());
        tabbedPane.addTab("ComboBox", createComboBoxPanel());
        tabbedPane.addTab("JList", createListPanel());
        tabbedPane.addTab("TextArea", createTextAreaPanel());
        tabbedPane.addTab("JSlider", createSliderPanel());
        tabbedPane.addTab("JSpinner", createSpinnerPanel());
        tabbedPane.addTab("JTable", createTablePanel());

        frame.add(tabbedPane);
        frame.setVisible(true);
    }

    private JPanel createGreetingPanel() {
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Hello, Welcome to Swing!");
        panel.add(label);
        return panel;
    }

    private JPanel createTextInputPanel() {
        JPanel panel = new JPanel();
        JTextField textField = new JTextField(10);
        JButton button = new JButton("Greet");
        JLabel label = new JLabel("Enter Name:");
        
        button.addActionListener(e -> label.setText("Hello, " + textField.getText() + "!"));
        
        panel.add(label);
        panel.add(textField);
        panel.add(button);
        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        JButton button = new JButton("Click Me");
        button.setBackground(Color.BLUE);
        button.setForeground(Color.WHITE);
        panel.add(button);
        return panel;
    }

    private JPanel createRadioButtonPanel() {
        JPanel panel = new JPanel();
        ButtonGroup group = new ButtonGroup();
        JRadioButton option1 = new JRadioButton("Option 1");
        JRadioButton option2 = new JRadioButton("Option 2");
        JButton button = new JButton("Check Selection");
        JLabel label = new JLabel("Select an option");
        
        group.add(option1);
        group.add(option2);
        
        button.addActionListener(e -> {
            if (option1.isSelected()) label.setText("Selected: Option 1");
            else if (option2.isSelected()) label.setText("Selected: Option 2");
        });
        
        panel.add(option1);
        panel.add(option2);
        panel.add(button);
        panel.add(label);
        return panel;
    }

    private JPanel createCheckBoxPanel() {
        JPanel panel = new JPanel();
        JCheckBox checkBox = new JCheckBox("Check me");
        JButton button = new JButton("Check Status");
        JLabel label = new JLabel("Unchecked");
        
        button.addActionListener(e -> label.setText(checkBox.isSelected() ? "Checked" : "Unchecked"));
        
        panel.add(checkBox);
        panel.add(button);
        panel.add(label);
        return panel;
    }

    private JPanel createComboBoxPanel() {
        JPanel panel = new JPanel();
        JComboBox<String> comboBox = new JComboBox<>(new String[]{"Apple", "Banana", "Mango"});
        JButton button = new JButton("Show Selected");
        JLabel label = new JLabel("Select a fruit");
        
        button.addActionListener(e -> label.setText("Selected: " + comboBox.getSelectedItem()));
        
        panel.add(comboBox);
        panel.add(button);
        panel.add(label);
        return panel;
    }

    private JPanel createListPanel() {
        JPanel panel = new JPanel();
        JList<String> list = new JList<>(new String[]{"Item 1", "Item 2", "Item 3"});
        JButton button = new JButton("Show Selected");
        JLabel label = new JLabel("Select an item");
        
        button.addActionListener(e -> label.setText("Selected: " + list.getSelectedValue()));
        
        panel.add(new JScrollPane(list));
        panel.add(button);
        panel.add(label);
        return panel;
    }

    private JPanel createTextAreaPanel() {
        JPanel panel = new JPanel();
        JTextArea textArea = new JTextArea(5, 20);
        JButton button = new JButton("Show Text");
        
        button.addActionListener(e -> JOptionPane.showMessageDialog(null, textArea.getText()));
        
        panel.add(new JScrollPane(textArea));
        panel.add(button);
        return panel;
    }

    private JPanel createSliderPanel() {
        JPanel panel = new JPanel();
        JSlider slider = new JSlider(0, 100, 50);
        JButton button = new JButton("Show Value");
        JLabel label = new JLabel("Value: 50");
        
        button.addActionListener(e -> label.setText("Value: " + slider.getValue()));
        
        panel.add(slider);
        panel.add(button);
        panel.add(label);
        return panel;
    }

    private JPanel createSpinnerPanel() {
        JPanel panel = new JPanel();
        JSpinner spinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        JButton button = new JButton("Show Number");
        
        button.addActionListener(e -> JOptionPane.showMessageDialog(null, "Selected: " + spinner.getValue()));
        
        panel.add(spinner);
        panel.add(button);
        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel();
        String[][] data = { {"1", "Alice", "22"}, {"2", "Bob", "25"}, {"3", "Charlie", "30"} };
        String[] columns = {"ID", "Name", "Age"};
        JTable table = new JTable(data, columns);
        panel.add(new JScrollPane(table));
        return panel;
    }
}
