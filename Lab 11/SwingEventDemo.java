import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class SwingEventDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SwingEventDemo().createAndShowGUI());
    }

    private void createAndShowGUI() {
        JFrame frame = new JFrame("Event Handling Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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

        frame.add(tabbedPane);
        frame.setVisible(true);
    }

    private JPanel createButtonEventPanel() {
        JPanel panel = new JPanel();
        JButton button = new JButton("Click Me");
        button.addActionListener(new ButtonClickListener());
        panel.add(button);
        return panel;
    }

    private static class ButtonClickListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            System.out.println("Button clicked!");
        }
    }

    private JPanel createTimeUpdatePanel() {
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Time: ");
        JButton button = new JButton("Get Time");
        
        button.addActionListener(e -> {
            String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            label.setText("Time: " + time);
        });
        
        panel.add(button);
        panel.add(label);
        return panel;
    }

    private JPanel createDialogBoxPanel() {
        JPanel panel = new JPanel();
        JButton button = new JButton("Show Dialog");
        
        button.addActionListener(e -> JOptionPane.showMessageDialog(null, "Custom Message!"));
        
        panel.add(button);
        return panel;
    }

    private JPanel createRadioButtonEventPanel() {
        JPanel panel = new JPanel();
        JRadioButton rb1 = new JRadioButton("Option 1");
        JRadioButton rb2 = new JRadioButton("Option 2");
        ButtonGroup group = new ButtonGroup();
        JLabel label = new JLabel("Select an option");
        
        group.add(rb1);
        group.add(rb2);
        
        ActionListener listener = e -> label.setText("Selected: " + ((JRadioButton) e.getSource()).getText());
        rb1.addActionListener(listener);
        rb2.addActionListener(listener);
        
        panel.add(rb1);
        panel.add(rb2);
        panel.add(label);
        return panel;
    }

    private JPanel createCheckBoxEventPanel() {
        JPanel panel = new JPanel();
        JCheckBox checkBox = new JCheckBox("Check me");
        JLabel label = new JLabel("Unchecked");
        
        checkBox.addActionListener(e -> label.setText(checkBox.isSelected() ? "Checked" : "Unchecked"));
        
        panel.add(checkBox);
        panel.add(label);
        return panel;
    }

    private JPanel createCalculatorPanel() {
        JPanel panel = new JPanel();
        JTextField num1 = new JTextField(5);
        JTextField num2 = new JTextField(5);
        JButton addButton = new JButton("Add");
        JLabel resultLabel = new JLabel("Result: ");
        
        addButton.addActionListener(e -> {
            int sum = Integer.parseInt(num1.getText()) + Integer.parseInt(num2.getText());
            resultLabel.setText("Result: " + sum);
        });
        
        panel.add(num1);
        panel.add(num2);
        panel.add(addButton);
        panel.add(resultLabel);
        return panel;
    }

    private JPanel createListAdditionPanel() {
        JPanel panel = new JPanel();
        DefaultListModel<String> listModel = new DefaultListModel<>();
        JList<String> list = new JList<>(listModel);
        JButton button = new JButton("Add Item");
        
        button.addActionListener(e -> listModel.addElement("Item " + (listModel.size() + 1)));
        
        panel.add(new JScrollPane(list));
        panel.add(button);
        return panel;
    }

    private JPanel createColorChangePanel() {
        JPanel panel = new JPanel();
        JComboBox<String> comboBox = new JComboBox<>(new String[]{"Red", "Green", "Blue"});
        
        comboBox.addActionListener(e -> {
            String color = (String) comboBox.getSelectedItem();
            panel.setBackground(switch (color) {
                case "Red" -> Color.RED;
                case "Green" -> Color.GREEN;
                case "Blue" -> Color.BLUE;
                default -> panel.getBackground();
            });
        });
            
        panel.add(comboBox);
        return panel;
    }

    private JPanel createNameDisplayPanel() {
        JPanel panel = new JPanel();
        JTextField textField = new JTextField(10);
        JButton button = new JButton("Display Name");
        JLabel label = new JLabel("Enter Name:");
        
        button.addActionListener(e -> label.setText("Hello, " + textField.getText() + "!"));
        
        panel.add(textField);
        panel.add(button);
        panel.add(label);
        return panel;
    }
}
