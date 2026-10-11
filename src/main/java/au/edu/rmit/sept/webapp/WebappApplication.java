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

//		try {
//			Connection connection = H2DatabaseConnection.getConnection();
//			// Create a table and insert data
//			String createTableSQL = "CREATE TABLE IF NOT EXISTS users (id INT AUTO_INCREMENT PRIMARY KEY, firstName VARCHAR(255), lastName VARCHAR(255), email VARCHAR(255), password VARCHAR(255), userType VARCHAR(255))";
//			PreparedStatement createTableStatement = connection.prepareStatement(createTableSQL);
//			createTableStatement.executeUpdate();
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
		try {
			// The database exists, so insert some data into it
			Connection connection = MySQLDatabaseConnection.getConnection();
//			String insertDataSQL = "INSERT INTO users (firstName, lastName, email, password, userType) VALUES (?, ?, ?, ?, ?)";
//
//			try (PreparedStatement insertDataStatement = connection.prepareStatement(insertDataSQL)) {
//				//insert data
//
//				//cook data
//				insertDataStatement.setString(1, "John");
//				insertDataStatement.setString(2, "Doe");
//				insertDataStatement.setString(3, "johndoe@gmail.com");
//				insertDataStatement.setString(4, "123");
//				insertDataStatement.setString(5, "cook");
//
//				insertDataStatement.executeUpdate();
//
//				//buyer data
//				insertDataStatement.setString(1, "Jane");
//				insertDataStatement.setString(2, "Doe");
//				insertDataStatement.setString(3, "janedoe@gmail.com");
//				insertDataStatement.setString(4, "123");
//				insertDataStatement.setString(5, "buyer");
//				insertDataStatement.executeUpdate();
//
//				// Now get the data back out again
//				String selectDataSQL = "SELECT * FROM users";
//				try (PreparedStatement selectDataStatement = connection.prepareStatement(selectDataSQL)) {
//					ResultSet resultSet = selectDataStatement.executeQuery();
//					while (resultSet.next()) {
//						// There may be multiple selected rows from the table; this loop iterates over each of them
//						int id = resultSet.getInt("id");
//						String name = resultSet.getString("firstName");
//						String phNum = resultSet.getString("phoneNum");
//						System.out.println("ID: " + id + ", Name: " + name + ", Phone Number: " + phNum);
//					}
//				}
//			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		//run the application
		SpringApplication.run(WebappApplication.class, args);

	}

}
