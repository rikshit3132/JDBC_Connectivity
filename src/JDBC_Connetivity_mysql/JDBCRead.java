package JDBC_Connetivity_mysql;
import java.sql.*;
public class JDBCRead {
    static void main(String[] args) throws ClassNotFoundException, SQLException {
//        load and register the driver
        Class.forName("com.mysql.cj.jdbc.Driver");
//        Make a connection
        String url = "jdbc:Mysql://localhost:3306/bank";
        String name = "root";
        String pass = "Ricky3132@";
        Connection connection = DriverManager.getConnection(url,name,pass);
        System.out.println("Connection is Estaiblished!!1");
//        String sql = "select * from employee where id = 3";
        String sql = "select * from employee";
//        Create statement and execute
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);

        while (resultSet.next()){
            System.out.print("Id: "+ resultSet.getInt("id") +"  ");
            System.out.print("Name: "+ resultSet.getString("name")+"  ");
            System.out.print("Salary: "+ resultSet.getInt("salary"));
            System.out.println();
        }
//        close the connection
        connection.close();
        System.out.println("Connection is closed!!");
    }
}
