package JDBC_Connectivity_postgre;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCDUpdate {
    static void main(String[] args) throws SQLException, ClassNotFoundException {

//        load and register the driver

            Class.forName("org.postgresql.Driver");


//        connection with db
        String url = "jdbc:postgresql://localhost:5432/Demo";
        String name = "postgres";
        String pass = "Rishu3132@";
        Connection connection = DriverManager.getConnection(url,name,pass);
            System.out.println("Connection is Estaiblished!!!");


//        create statement and execute


        String query = "update student set name = 'Riya' where s_id = 101";
        Statement statement = connection.createStatement();

//        execute the statement
         statement.executeUpdate(query);
//        System.out.println(execute);

//close the connections
        connection.close();
        System.out.println("Connection is closed!!!");

    }
}


// Steps for JDBC connectivity
//1. import the package
//2. Load and register the driver
//3. connection with db
//4. create statement and execute
//5. get the result in resultSet (if select -> getting data from db)
//6. close the connections