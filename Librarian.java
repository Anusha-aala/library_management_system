package librarysystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Librarian {
    public boolean checkAuthentication(String username,String password){
        try(Connection con=DBconnection.getconnection()){
            String query="SELECT * FROM LIBRARIANS WHERE USERNAME=? AND PASSWORD=?";
            PreparedStatement pst=con.prepareStatement(query);
            pst.setString(1,username);
            pst.setString(2,password);
            ResultSet res=pst.executeQuery();
            if(res.next()){
                System.out.println("librarian authenciated successfully");
                return true;
            }
            else{
                System.out.println("Inavalid");
                return false;
               
            }
            
            
            
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            System.err.println("error when checking authentication");
            e.printStackTrace();
        }
        return false;
    }
}
