package com;
import javax.swing.*;
import java.awt.*;
public class ToDoApp extends JFrame {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private DefaultListModel<String> taskListModel;
	    private JList<String> taskList;
	    private JTextField taskField;
	    private JButton addButton, deleteButton;

	    public ToDoApp() {
	        setTitle("To-Do List");
	        setSize(400, 400);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setLayout(new BorderLayout());

	        // Top panel: input + add button
	        JPanel inputPanel = new JPanel(new BorderLayout());
	        taskField = new JTextField();
	        addButton = new JButton("Add Task");
	        inputPanel.add(taskField, BorderLayout.CENTER);
	        inputPanel.add(addButton, BorderLayout.EAST);

	        // Center: list of tasks
	        taskListModel = new DefaultListModel<>();
	        taskList = new JList<>(taskListModel);
	        JScrollPane scrollPane = new JScrollPane(taskList);

	        // Bottom: delete button
	        deleteButton = new JButton("Delete Task");

	        // Add components to frame
	        add(inputPanel, BorderLayout.NORTH);
	        add(scrollPane, BorderLayout.CENTER);
	        add(deleteButton, BorderLayout.SOUTH);

	        // Button listeners
	        addButton.addActionListener(e -> addTask());
	        deleteButton.addActionListener(e -> deleteTask());

	        // Enter key to add task
	        taskField.addActionListener(e -> addTask());

	        setVisible(true);
	    }

	    private void addTask() {
	        String task = taskField.getText().trim();
	        if (!task.isEmpty()) {
	            taskListModel.addElement(task);
	            taskField.setText("");
	        } else {
	            JOptionPane.showMessageDialog(this, "Please enter a task!");
	        }
	    }

	    private void deleteTask() {
	        int selectedIndex = taskList.getSelectedIndex();
	        if (selectedIndex != -1) {
	          taskListModel.remove(selectedIndex);
	        } else {
	            JOptionPane.showMessageDialog(this, "Please select a task to delete!");
	        }
	    }

	    public static void main(String[] args) {
	        SwingUtilities.invokeLater(ToDoApp::new);
	    }
	}
