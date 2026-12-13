package dao;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class DbConnection {

    public static Connection getConnection() {

        Connection connection = null;

        try {

            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cafe_db","root","mydba1");

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(null, ex.getMessage());

        }

        return connection;
    }
}
