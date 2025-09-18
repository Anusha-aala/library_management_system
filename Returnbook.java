package librarysystem;
import java.sql.*;
import java.util.Calendar;


public class Returnbook {
    public int return_book_id;
    
    public void returnbook(int return_book_id){
        try(Connection con=DBconnection.getconnection()){
            Calendar calendar = Calendar.getInstance();
            java.util.Date currentDate = calendar.getTime();
            Date sqlDate = new Date(currentDate.getTime());
            String query="insert into returnbook values(?,?)";
            PreparedStatement pst=con.prepareStatement(query);
            pst.setInt(1,return_book_id);
            pst.setDate(2,sqlDate);
            int res=pst.executeUpdate();
            if(res>0){
                System.out.println("successfully returned book");
            }
            else{
                System.out.println("not returned book ");
            }
            

        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }
}
