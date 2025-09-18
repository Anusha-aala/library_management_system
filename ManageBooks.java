package librarysystem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;


public class ManageBooks {
    
    
    public final Scanner sc;
    public ManageBooks(Scanner scanner){
        this.sc=scanner;
    }
    public void AddBook(int book_ref,String title,String Author){
    try(Connection con=DBconnection.getconnection()){
        String query="INSERT INTO book (book_no, title, author, total) " +
                     "VALUES (?, ?, ?, 1) " +
                     "ON DUPLICATE KEY UPDATE " +
                     "total = total + 1, " +
                     "title = VALUES(title), " +
                     "author = VALUES(author)";
        PreparedStatement pst=con.prepareStatement(query);
        pst.setInt(1,book_ref);
        pst.setString(2,title);
        pst.setString(3,Author);
        int res=pst.executeUpdate();
        if(res>0){
            System.out.println("Book entered into library successfully");
        }
        else{
            System.out.println("invalid");
        }

    }
    catch(SQLException e){
        System.err.println("error when add book");
        e.printStackTrace();
    }
    }
    public void Editbook(int book_ref) throws SQLException{
        System.out.println("enter what you want to edit");
        String edit_variable=sc.nextLine();
        if("title".equalsIgnoreCase(edit_variable)){
        try(Connection con=DBconnection.getconnection()){
            System.out.println("enter the title of book");
            String new_title=sc.nextLine();
            String query="UPDATE BOOK SET title=? where book_no=?";
            PreparedStatement pst=con.prepareStatement(query);
            pst.setString(1,new_title);
            pst.setInt(2,book_ref);
            int result=pst.executeUpdate();
            if(result>0){
                System.out.println("Book adition is done sucussfully!");
            }
            else{
                System.out.println("Not done!");
            }
            


        }
        catch(SQLException e){
            System.err.println("error occur when edit book");
            e.printStackTrace();
        }
    }
    if("Author".equalsIgnoreCase(edit_variable)){
        try(Connection con=DBconnection.getconnection()){
            System.out.println("enter the Author of book");
            String new_Author=sc.nextLine();
            String query="UPDATE BOOK SET Author=? where book_no=?";
            PreparedStatement pst=con.prepareStatement(query);
            pst.setString(1,new_Author);
            pst.setInt(2,book_ref);
            int result=pst.executeUpdate();
            if(result>0){
                System.out.println("Book update is done sucussfully!");
            }
            else{
                System.out.println("Not done!");
            }
            


        }
        catch(SQLException e){
            System.err.println("error occur when edit book");
            e.printStackTrace();
        }
    }
    }
    public void view_book(int book_ref) throws SQLException{
        try(Connection con=DBconnection.getconnection()){
            String query="select * from books where book_no=?";
            PreparedStatement pst=con.prepareStatement(query);
            pst.setInt(1,book_ref);
            ResultSet res=pst.executeQuery();
            while(res.next()){
                int book_num=res.getInt("book_no");
                String title=res.getString("Title");
                String Author=res.getString("Author");
                System.out.println("you are ssearching for book no:  "+book_num+"title: "+ title +"Author: "+Author);

            }

        }
        catch(SQLException e){
            System.err.println("error in view");
            e.printStackTrace();
        }
    }
    public void delete_book(int book_ref) throws SQLException{
        try(Connection con=DBconnection.getconnection()){
            String query="DELETE FROM BOOK WHERE BOOK_NO=?";
            PreparedStatement pst=con.prepareStatement(query);
            pst.setInt(1,book_ref);
            int res=pst.executeUpdate();
            if(res>0){
                System.out.println("deleted the book successfully.");
            }
            else{
                System.out.println("not deleted ");
            }
        }

    }



}
