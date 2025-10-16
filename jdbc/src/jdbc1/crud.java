package jdbc1;
import java.sql.*;
public class crud {
	static final String url = "jdbc:mysql://localhost:3306/viveknani";
	static final String user= "root";
	static final String pass = "Kvsri@1917";

	public static void main(String[] args) {
		try {

			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn = DriverManager.getConnection(url, user, pass);
			Statement  stmt = conn.createStatement();

			// 3. CREATE (Insert)
			String insertSQL = "INSERT INTO std (id, name, age) VALUES (1, 'John Doe', 20)";
			int insertCount = stmt.executeUpdate(insertSQL);
			System.out.println("Inserted rows: " + insertCount);

			// 4. READ (Select)
			String selectSQL = "SELECT * FROM students";
			ResultSet rs = stmt.executeQuery(selectSQL);
			System.out.println("Reading data from students table:");
			while (rs.next()) {
				int id = rs.getInt("id");
				String name = rs.getString("name");
				int age = rs.getInt("age");
				System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age);
			}
			rs.close();

			// 5. UPDATE
			String updateSQL = "UPDATE students SET age = 21 WHERE id = 1";
			int updateCount = stmt.executeUpdate(updateSQL);
			System.out.println("Updated rows: " + updateCount);

			// 6. DELETE
			String deleteSQL = "DELETE FROM students WHERE id = 1";
			int deleteCount = stmt.executeUpdate(deleteSQL);
			System.out.println("Deleted rows: " + deleteCount);

		} catch (SQLException se) {
			se.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


}


