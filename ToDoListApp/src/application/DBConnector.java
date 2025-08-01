package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DBConnector {

	String url = "jdbc:postgresql://localhost:5432/todolistapp";
	String user = "postgres";
	String password = "2001";

	//Insert a task
	public void insertTask(String user_input) throws Exception {

		String insertSql = "INSERT INTO tasks (task_name) VALUES (?)";

		Connection con = DriverManager.getConnection(url, user, password);
		PreparedStatement stmt = con.prepareStatement(insertSql);

		stmt.setString(1, user_input);
		stmt.executeUpdate();

	}
	
	//Delete tasks individually
	public void deleteTask(String user_input) throws Exception {
		String deleteSql = "DELETE FROM tasks WHERE task_name = ?";

		Connection con = DriverManager.getConnection(url, user, password);
		PreparedStatement stmt = con.prepareStatement(deleteSql);

		stmt.setString(1, user_input);
		stmt.executeUpdate();
	}
	
	
	//Delete all tasks
	public void deleteAllTasks() throws Exception {
		String deleteAllSql = "DELETE FROM tasks";

		Connection con = DriverManager.getConnection(url, user, password);
		PreparedStatement stmt = con.prepareStatement(deleteAllSql);

		stmt.executeUpdate();

	}

}
