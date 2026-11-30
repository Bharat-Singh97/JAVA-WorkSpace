package UpdateStudent;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateStudent {

    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        // 1. Naya data aur ID jise update karna hai
        int id = 11;               // Jis student ka record badalna hai uski ID (jaise 11 ya 10)
        String name = "Kareena";   // Naya naam
        double marks = 76.76;      // Naye marks

        // 2. Driver Load aur Connection
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jap92", "root", "#Bharat12");

        // 3. UPDATE Query 
        String query = "UPDATE student SET name = ?, marks = ? WHERE id = ?";

        PreparedStatement ps = con.prepareStatement(query);

        // 4. Question marks (?) ki jagah values set karein
        ps.setString(1, name);     // Pehla ? (name)
        ps.setDouble(2, marks);    // Dusra ? (marks)
        ps.setInt(3, id);          // Teesra ? (WHERE id)

        // 5. Query Execute karein
        int rowCount = ps.executeUpdate();

        if (rowCount > 0) {
            System.out.println("Data updated SUCCESS...");
        } else {
            System.out.println("Is ID ka koi record nahi mila!");
        }

        con.close();
    }
}
