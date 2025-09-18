
package librarysystem;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBconnection {
    
    private static final String  url="jdbc:mysql://localhost:3306/librarydb";
    private static final String user="root";
    private static final String password="";
    public static Connection getconnection(){
        Connection con=null;
        try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        con=DriverManager.getConnection(url,user,password);
    }catch(Exception e){
        System.out.println(e);
    }
    return con;

}
}

    

