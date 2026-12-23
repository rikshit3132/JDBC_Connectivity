package JDBC_Connectivity_postgre;

import java.sql.*;


/*
problem with statement
1. Messier code :- uses alots of commas in query.
2.Security problem or SQl Injection problem :- Due to Manually concatenate values it has security issues.
3.Performance lower :- No caching mechanism for repeated query or statement.


Feature	                    Statement	                                         PreparedStatement
SQL query	               Written directly             	                         Uses ? placeholders
Parameters      	    Manually concatenate values	                            Uses setter methods
Compilation	           Generally compiled on execution	                Prepared/compiled by DB when prepared
Performance	           Less efficient for repeated queries	        Can be more efficient for repeated queries
SQL Injection	       Vulnerable if input is concatenated	                Protects against SQL injection for parameter values
Reusability	             Query must be constructed again	                Same prepared query can be reused
Dynamic values	            String concatenation	                   setInt(), setString(), etc.
 */
public class JDBCDPreparedStatement {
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

//        simple statement
//        int sid = 100;
//        String sname = "Monu";
//        int marks = 35;
//
//        String sql = "insert into student values (" + sid + ", '" + sname + "', " + marks + ")";


//        Statement statement = connection.createStatement();

//        preparedStatement
        String uname = "Mukand";
        int uid = 110;
        int marks = 80;
        String sql = "insert into student values (?, ?, ? )";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1,uid);
        preparedStatement.setString(2,uname);
        preparedStatement.setInt(3,marks);

//        execute the statement
        preparedStatement.executeUpdate();


//close the connections
        connection.close();
        System.out.println("Connection is closed!!!");

    }
}


