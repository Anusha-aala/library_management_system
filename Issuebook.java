package librarysystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class Issuebook {
    public int ref;
    
    public  int isavailabiltycheck(int book_no) throws SQLException{
        try(Connection con=DBconnection.getconnection()){
            String query="select total  from book where book_no=?";
            PreparedStatement pst=con.prepareStatement(query);
            pst.setInt(1,book_no);
            ResultSet res=pst.executeQuery();
            while(res.next()){
                int cou_book=res.getInt("total");
                ref=cou_book;
                
            }
            

        }
        catch(SQLException e){
            e.printStackTrace();
        }
         return ref;
       }
    public void issuebook(int book_no) throws SQLException{
        try(Connection con=DBconnection.getconnection()){
            String query="SELECT * FROM BOOK WHERE BOOK_NO=?";
            PreparedStatement pst=con.prepareStatement(query);
            pst.setInt(1,book_no);
            LocalDate currentDate = LocalDate.now();
            ResultSet res=pst.executeQuery();
           while (res.next()) {
    int book_no1 = res.getInt("BOOK_NO");
    String title1 = res.getString("TITLE");
    String author1 = res.getString("AUTHOR");

    System.out.println("The book " + book_no1 + " Title: " + title1 + " Author: " + author1 + 
                       " issued on date " + currentDate);
}

            }
         
        
        catch(SQLException e){
            e.printStackTrace();
        }
    }   
    
}
