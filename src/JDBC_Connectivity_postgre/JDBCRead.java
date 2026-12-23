package JDBC_Connectivity_postgre;
import java.sql.*;
public class JDBCRead {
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


        String query = "select * from student ";
        Statement statement = connection.createStatement();


        //        result in resultset

        ResultSet resultSet = statement.executeQuery(query);
        //        only one value set for a row
//        resultSet.next();
//        System.out.println(resultSet.getString("name"));
        //        Multi value set for one row
//        int uid = resultSet.getInt(1);
//        String uname = resultSet.getString(2);
//        int umarks = resultSet.getInt(3);
//
//        System.out.println("Id: "+uid +" Name: "+ uname + " Marks: " +umarks);


//        multi value for multi row
        while (resultSet.next()){
            System.out.print("Id: "+ resultSet.getInt("s_id") +"  ");
            System.out.print("Name: "+ resultSet.getString("name")+"  ");
            System.out.print("Marks: "+ resultSet.getInt("marks"));
            System.out.println();
        }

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