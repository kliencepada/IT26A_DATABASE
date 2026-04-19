package     Final_Project_Jireh;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class DBConnection {
    
    public static Connection connect() {
        Connection conn = null;
        try {
            // 1. I-load ang driver nga imong gi-add sa Libraries
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // 2. I-set ang connection details (user_db ang database name nimo sa CMD)
            String url = "jdbc:mysql://localhost:3306/user_db";
            String user = "root";
            String pass = ""; // Default sa XAMPP
            
            conn = DriverManager.getConnection(url, user, pass);
            
            // 3. ETO YUNG COMMIT LOGIC: I-disable ang AutoCommit
            // Pasabot: Ikaw ang mag-buot kanus-a i-save ang data
            conn.setAutoCommit(false); 
            
            return conn;
            
        } catch (ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Connection Error: " + e.getMessage());
            return null;
        }
    }
}