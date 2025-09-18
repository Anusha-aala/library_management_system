package librarysystem;

import java.util.*;
import java.io.IOException;
import java.sql.SQLException;

public class LibraryManage {
    public static void main(String[] args) throws SQLException, IOException {
        Librarian l = new Librarian();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("1. Login as Librarian\n" +
                               "2. Return Book\n" +
                               "3. Write complaint\n" +
                               "4. Exit\n" +
                               "Enter choice:");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.nextLine(); // clear bad input
                continue;
            }

            int choose = sc.nextInt();
            sc.nextLine(); // flush newline

            switch (choose) {
                case 1:
                    System.out.println("Enter the username:");
                    String username = sc.nextLine();
                    String password = PasswordUtil.readPassword("Enter password: ");
                    if (password.isEmpty()) {
                        System.out.println("Password entry cancelled.");
                        break;
                    }

                    System.out.println("\nWelcome, " + username + "!");

                    boolean check_auth = l.checkAuthentication(username, password);

                    if (check_auth) {
                        boolean inner_run = true;
                        while (inner_run) {
                            System.out.println("1.manage books\n2.manage students\n3.issue book\n4.view complaints\n5.exit");
                            if (!sc.hasNextInt()) {
                                System.out.println("Invalid number.");
                                sc.nextLine();
                                continue;
                            }
                            int admin_choose = sc.nextInt();
                            sc.nextLine(); // flush newline

                            switch (admin_choose) {
                                case 1:
                                    ManageBooks b = new ManageBooks(sc);
                                    System.out.println("1.Add Book\n2.edit book\n3.view book\n4.delete book");
                                    int bookchoose = sc.nextInt();
                                    sc.nextLine();

                                    if (bookchoose == 1) {
                                        System.out.println("enter the book number");
                                        int book_no = sc.nextInt();
                                        sc.nextLine();
                                        System.out.println("enter the title");
                                        String title = sc.nextLine();
                                        System.out.println("enter the author");
                                        String author = sc.nextLine();
                                        b.AddBook(book_no, title, author);
                                    }

                                    if (bookchoose == 2) {
                                        System.out.println("enter the book_no");
                                        int book_ref = sc.nextInt();
                                        sc.nextLine();
                                        try {
                                            b.Editbook(book_ref);
                                        } catch (SQLException e) {
                                            System.err.println("error in edit");
                                            e.printStackTrace();
                                        }
                                    }

                                    if (bookchoose == 3) {
                                        System.out.println("enter the book number to view");
                                        int book_no = sc.nextInt();
                                        sc.nextLine();
                                        try {
                                            b.view_book(book_no);
                                        } catch (SQLException e) {
                                            System.err.println(e);
                                            e.printStackTrace();
                                        }
                                    }

                                    if (bookchoose == 4) {
                                        System.out.println("enter the book number to delete");
                                        int book_no1 = sc.nextInt();
                                        sc.nextLine();
                                        try {
                                            b.delete_book(book_no1);
                                        } catch (SQLException e) {
                                            System.err.println(e);
                                            e.printStackTrace();
                                        }
                                    }
                                    break;

                                case 2:
                                    System.out.println("1.add student\t2.deletestudent\t3.view student profile");
                                    int chose = sc.nextInt();
                                    sc.nextLine();
                                    Managestudents m = new Managestudents();

                                    if (chose == 1) {
                                        System.out.println("enter the student id");
                                        String student_id = sc.nextLine();
                                        System.out.println("enter the student name");
                                        String name = sc.nextLine();
                                        System.out.println("enter the student branch");
                                        String branch = sc.nextLine();
                                        System.out.println("enter the student college name");
                                        String college = sc.nextLine();
                                        m.addstu(student_id, name, branch, college);
                                    }

                                    if (chose == 2) {
                                        System.out.println("enter the student id for remove");
                                        int student_id1 = sc.nextInt();
                                        sc.nextLine();
                                        m.delete_student(student_id1);
                                    }

                                    if (chose == 3) {
                                        System.out.println("Enter the student id for view profile");
                                        int student_id2 = sc.nextInt();
                                        sc.nextLine();
                                        m.view_student_pro(student_id2);
                                    }
                                    break;

                                case 3:
                                    Issuebook i = new Issuebook();
                                    System.out.println("enter the book  no for issue");
                                    int issue_book_id = sc.nextInt();
                                    sc.nextLine();
                                    int total = i.isavailabiltycheck(issue_book_id);
                                    if(total>0){
                                        i.issuebook(issue_book_id);
                                    }
                                    else{
                                        System.out.println("No availability");
                                    }
                                    break;

                                case 4:
                                    Viewcomplaint v = new Viewcomplaint();
                                    v.viewcom();
                                    break;

                                case 5:
                                    System.out.println("Logout as a librarian");
                                    inner_run = false;
                                    break;

                                default:
                                    System.out.println("Invalid option");
                            }
                        }
                    }
                    break;

                case 2:
                    Returnbook r = new Returnbook();
                    System.out.println("enter the book id to check return status");
                    int return_book_id = sc.nextInt();
                    sc.nextLine();
                    r.returnbook(return_book_id);
                    break;

                case 3:
                    Writecomp w = new Writecomp(sc);
                    w.writecomp();
                    break;

                case 4:
                    System.out.println("Exit");
                    running = false;
                    break;

                default:
                    System.out.println("invalid choice");
            }
        }
        sc.close();
    }
}
