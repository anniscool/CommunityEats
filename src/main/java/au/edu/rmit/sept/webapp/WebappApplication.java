package au.edu.rmit.sept.webapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.ArrayList;

//tutorial 6 stuff
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


@SpringBootApplication
public class WebappApplication {
	public static void main(String[] args) {

		try {
			Connection connection = H2DatabaseConnection.getConnection();
			// Create a table and insert data
			String createTableSQL = "CREATE TABLE IF NOT EXISTS users (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(255), email VARCHAR(255), password VARCHAR(255), userType VARCHAR(255))";
			PreparedStatement createTableStatement = connection.prepareStatement(createTableSQL);
			createTableStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		try {
			// The database exists, so insert some data into it
			Connection connection = H2DatabaseConnection.getConnection();
			String insertDataSQL = "INSERT INTO users (name, email, password, userType) VALUES (?, ?, ?, ?)";

			try (PreparedStatement insertDataStatement = connection.prepareStatement(insertDataSQL)) {
				//insert data

				//cook data
				insertDataStatement.setString(1, "John Doe");
				insertDataStatement.setString(2, "johndoe@gmail.com");
				insertDataStatement.setString(3, "123");
				insertDataStatement.setString(4, "cook");

				insertDataStatement.executeUpdate();

				//buyer data
				insertDataStatement.setString(1, "Jane Doe");
				insertDataStatement.setString(2, "janedoe@gmail.com");
				insertDataStatement.setString(3, "123");
				insertDataStatement.setString(4, "buyer");
				insertDataStatement.executeUpdate();

				// Now get the data back out again
				String selectDataSQL = "SELECT * FROM users";
				try (PreparedStatement selectDataStatement = connection.prepareStatement(selectDataSQL)) {
					ResultSet resultSet = selectDataStatement.executeQuery();
					while (resultSet.next()) {
						// There may be multiple selected rows from the table; this loop iterates over each of them
						int id = resultSet.getInt("id");
						String name = resultSet.getString("name");
						System.out.println("ID: " + id + ", Name: " + name);
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		//run the application
		SpringApplication.run(WebappApplication.class, args);

	}

}
