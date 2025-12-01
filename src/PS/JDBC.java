
package PS;
import java.sql.*;

public class JDBC {
    
    public static Connection Conn(){
    try{
    String  url = "jdbc:sqlserver://localhost:1433;databaseName=java_sep_25_env;encrypt=true;trustServerCertificate=true"; 
    String user_name = "tg";
    String password = "123";
    Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
    return DriverManager.getConnection(url, user_name, password);
    }
    catch(Exception ex){System.err.println(ex.getMessage()); return null;}
    
    }
    
}
