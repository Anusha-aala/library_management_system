package librarysystem;

import java.sql.*;
import java.sql.SQLException;
import java.util.Scanner;

public class Writecomp {
    public String compllaint;
    public Scanner sc = null;

   public Writecomp(Scanner var1) {
      this.sc = var1;
   }
    public void writecomp() throws SQLException{
        try(Connection con=DBconnection.getconnection()){
            System.out.println("write your complaint");
            String complaint=sc.nextLine();
            String query="insert into compbox values(?)";
            PreparedStatement pst=con.prepareStatement(query);
            pst.setString(1,complaint);
            int res=pst.executeUpdate();
            if(res>0){
                System.out.println("your complaint reached successfully");
            }
            else{
                System.out.println("failed to reach");
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }
    
}
