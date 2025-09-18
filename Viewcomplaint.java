package librarysystem;
import java.sql.*;

public class Viewcomplaint  {

    public void viewcom() throws SQLException{
        try(Connection con=DBconnection.getconnection()){
            String query="select * from compbox";
            PreparedStatement pst=con.prepareStatement(query);
            ResultSet res=pst.executeQuery();
            while(res.next()){
                String message1=res.getString("message");
                System.out.println("complaints are\r\n"+message1);
            }

        }
    }
}
