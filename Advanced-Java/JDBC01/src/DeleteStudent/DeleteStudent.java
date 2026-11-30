package DeleteStudent;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteStudent {

    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        // 1. Jis student ka record delete karna hai uski ID yahan likhein
        int id = 64;

        // 2. Driver Load aur DB Connection
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jap92", "root", "#Bharat12");

        // 3. DELETE Query (? placeholder ke saath)
        String query = "DELETE FROM student WHERE id = ?";

        // 4. PreparedStatement banayein aur ID set karein
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id); // Pehla ? (id)

        // 5. Query Execute karein
        int rowCount = ps.executeUpdate();

        if (rowCount > 0) {
            System.out.println("Data deleted SUCCESS...");
        } else {
            System.out.println("Is ID ka koi record database mein nahi mila!");
        }

        con.close();
    }
}
