
package DB_Connection;
import java.sql.Connection;
import java.sql.DriverManager;


public class DB_Connection {
    
    public static final String username = "username";
    private static final String password = "password";
    private static final String dataConn = "jdbc:mysql://localhost:3306/DB-name";
    private static Connection con = null;
    
    public static Connection getConnection(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(dataConn, username, password);
        } catch (Exception ex){
            System.out.println(ex.getMessage());
        }
        return con;
    }
}
