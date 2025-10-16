package jdbc1;
import java.sql.Connection;
import java.sql.DriverManager;

public class jdbcconnect {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/vivek";  
		String user = "root";             
		String password = "Kvs@1917";   

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Attempt to connect
			Connection connection = DriverManager.getConnection(url, user, password);

			if (connection != null) {
				System.out.println("Connected to the database successfully!");
				connection.close();
			}
		} catch (Exception e) {
			System.out.println("Failed to connect to the database.");
			e.printStackTrace();
		}
	}
}
