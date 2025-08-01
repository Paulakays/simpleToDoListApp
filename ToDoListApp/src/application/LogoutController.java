package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class LogoutController {
	@FXML
	private TextField taskInput;
	@FXML
	private ListView<String> todoListView;
	
	private final ObservableList<String> tasks = FXCollections.observableArrayList();
	
	private final DBConnector dbConnector = new DBConnector();
	
	@FXML
	private void initialize() {
		todoListView.setItems(tasks);
		// Allow multiple selection in the list view
        todoListView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

        todoListView.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            // Ctrl + A = Select all tasks
            if (event.getCode() == KeyCode.A && event.isControlDown()) {
                todoListView.getSelectionModel().selectAll();
                event.consume();
            }

            // Delete = remove selected tasks
            if (event.getCode() == KeyCode.DELETE) {
                handleClearTasks();
                event.consume();
            }
        });
		
	}

	//method to add tasks when the add task key is pressed
	@FXML
	private void handleAddTask() {
		String task = taskInput.getText();
		if(!task.isEmpty()) {
			tasks.add(task);
			taskInput.clear();
		} 
	}
	
	//method to add tasks when enter key is pressed after typing
	@FXML
	private void handleEnterKey(KeyEvent key) {
		String task = taskInput.getText();
		if(key.getCode().equals(KeyCode.ENTER)) {
			tasks.add(task);
			taskInput.clear();
			}
	}
	
	//method to delete tasks when delete tasks is pressed 
	@FXML
	private void handleDeletedTask() {
		int index = todoListView.getSelectionModel().getSelectedIndex();
		if(index >= 0) {
			todoListView.getItems().remove(index);
		}
	}
	
	//method to clear all tasks
	@FXML 
	private void handleClearTasks() {
		todoListView.getItems().clear();
		
	}
 	
	//method to handle the Logout button when clicked
	@FXML
	public void handleLogout() {
		try {
			//FXML file is searched for and loaded
			FXMLLoader fxmlloader = new FXMLLoader(getClass().getResource("login.fxml"));
			Parent root = fxmlloader.load();
			Stage stage = (Stage) taskInput.getScene().getWindow();
			stage.setScene(new Scene(root));
			stage.show();			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
