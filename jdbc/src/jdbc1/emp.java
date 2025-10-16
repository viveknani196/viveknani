package jdbc1;
import java.sql.*;
public class emp {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/emp";
		String username = "root";
		String password = "Kvs@1917"; 

		String name = "vivek";   //Employee data
		double salary = 40000.0;
		String department = "it";
		try {

			Class.forName("com.mysql.cj.jdbc.Driver");  //Load JDBC driver

			Connection conn = DriverManager.getConnection(url, username, password);  //Create connection 
			Statement st = conn.createStatement();  //Create Statement

			String query = "INSERT INTO employes (name, salary, department)" +
					"VALUES ('" + name + "', " + salary + ", '" + department + "')";   //Create INSERT query manually

			int result = st.executeUpdate(query);  //Execute the query
			System.out.println("result:"+result);
			if (result > 0) {
				System.out.println("Employee inserted");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
