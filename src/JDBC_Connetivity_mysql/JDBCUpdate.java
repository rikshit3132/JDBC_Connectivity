package JDBC_Connetivity_mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JDBCUpdate {
    static void main(String[] args) throws ClassNotFoundException, SQLException {
//        load and register the driver
        Class.forName("com.mysql.cj.jdbc.Driver");
//        Make a connection
        String url = "jdbc:Mysql://localhost:3306/bank";
        String name = "root";
        String pass = "Ricky3132@";
        Connection connection = DriverManager.getConnection(url,name,pass);
        System.out.println("Connection is Estaiblished!!1");
//
        String sql = "update employee set name = 'Hani' where name = 'honey'";
//        Create statement and execute
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.executeUpdate(sql);


//        close the connection
        connection.close();
        System.out.println("Connection is closed!!");
    }
}
