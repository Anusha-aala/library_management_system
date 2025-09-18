package librarysystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;



public class Managestudents {
    
    
    
   
    public void addstu(String student_id,String name,String branch,String college){
        try(Connection con=DBconnection.getconnection()){
            
                String query="INSERT INTO STUDENTS(STUDENT_ID,NAME,BRANCH,COLLEGE) VALUES(?,?,?,?)";
                PreparedStatement pst=con.prepareStatement(query);
                pst.setString(1,student_id);
                pst.setString(2,name);
                pst.setString(3,branch);
                pst.setString(4,college);
                int res=pst.executeUpdate();
                if(res>0){
                    System.out.println("student values updated successfully");
                }
                else{
                    System.out.println("failed to insert");
                }
                
        }
    
    
    
    
        catch(SQLException e){
            System.err.println("error while enter the student details");
            e.printStackTrace();
        }
    }
    public void view_student_pro(int student_id){
        try(Connection con=DBconnection.getconnection()){
            String query="SELECT * FROM STUDENTS WHERE STUDENT_ID=?";
            PreparedStatement pst=con.prepareStatement(query);
            pst.setInt(1, student_id);
            ResultSet res=pst.executeQuery();
            while(res.next()){
                int student_id1=res.getInt("student_id");
                String name1=res.getString("name");
                String branch1=res.getString("branch");
                String college1=res.getString("college");
                System.out.println("Student roll no:"+ student_id1 +"Name:"+ name1 +"branch:"+ branch1 +"college:"+ college1);
            }

        }
        catch(SQLException e){
            System.err.println("error while view the student details");
            e.printStackTrace();
        }
    }
    public void delete_student(int student_id){
        try(Connection con=DBconnection.getconnection()){
            String query="DELETE FROM STUDENTS WHERE STUDENT_ID=?";
            PreparedStatement pst=con.prepareStatement(query);
            pst.setInt(1,student_id);
            int res=pst.executeUpdate();
            if(res>0){
                System.out.println("successfully deleted the student");
            }
            else{
                System.out.println("failed in delete");
            }
        }
        catch(SQLException e){
            System.err.println("error while delete the student details");
            e.printStackTrace();
        }
    }
   

    
}
