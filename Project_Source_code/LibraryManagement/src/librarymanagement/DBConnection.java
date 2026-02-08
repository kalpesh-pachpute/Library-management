/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package librarymanagement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import java.util.List;
/**
 *
 * @author Prakash
 */

public class DBConnection {

    static final String JDBC_DRIVER = "com.mysql.jdbc.Driver";
    static final String DB_URL = "jdbc:mysql://localhost/library_management";
    static final String USER = "root";
    static final String pass = "";
    
     public static void create(Admin a)
     {
         Connection conn=null;
         java.sql.Statement stmt=null;
         List<Admin>log=new ArrayList<Admin>();
          try 
        {
            System.out.println("5");
             Class.forName("com.mysql.jdbc.Driver");
               conn = DriverManager.getConnection(DB_URL, USER, pass);
                stmt = conn.createStatement();
            String sql, sql1;
                System.out.println("8");
                sql = "INSERT INTO adminuser(F_Name, L_Name, Date_of_birth, Gender, Contact_No, Email_Id, Password, R_Password, City, Address) VALUES ('"+ a.F_Name+ "','"+a.L_Name+"','"+a.Date_of_birth+"','"+a.Gender+"','"+a.Contact_No+"','"+a.Email_Id+"','" + a.Password + "','"+a.R_Password+"','"+a.City+"','"+a.Address+"')";
              stmt.executeUpdate(sql);
                System.out.println("7");
                 stmt.close();
            conn.close();
        } 
          catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        }
       finally {
            //finally block used to close resources
            try {
                if (stmt != null)
                {
                    stmt.close();
                }
            } 
            catch (SQLException se2) 
            {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } 
            catch (SQLException se) {
                se.printStackTrace();
            }
          }
     }
       public static void update(Admin a)
     {
         Connection conn=null;
         java.sql.Statement stmt=null;
         List<Admin>log=new ArrayList<Admin>();
          try 
        {
            System.out.println("5");
             Class.forName("com.mysql.jdbc.Driver");
               conn = DriverManager.getConnection(DB_URL, USER, pass);
                stmt = conn.createStatement();
            String sql, sql1;
                System.out.println("8");
                sql = "update adminuser set F_Name='"+ a.F_Name+ "',L_Name='"+a.L_Name+"',Date_of_birth='"+a.Date_of_birth+"',Gender='"+a.Gender+"',Contact_No='"+a.Contact_No+"',Email_Id='"+a.Email_Id+"',Password='" + a.Password + "',R_Password='"+a.R_Password+"',City='"+a.City+"',Address='"+a.Address+"' where Admin_Id='"+a.Admin_Id+"'";
              stmt.executeUpdate(sql);
                System.out.println("7");
                 stmt.close();
            conn.close();
        } 
          catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        }
       finally {
            //finally block used to close resources
            try {
                if (stmt != null)
                {
                    stmt.close();
                }
            } 
            catch (SQLException se2) 
            {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } 
            catch (SQLException se) {
                se.printStackTrace();
            }
          }
     }
        public static void delete(Admin a)
     {
         Connection conn=null;
         java.sql.Statement stmt=null;
         List<Admin>log=new ArrayList<Admin>();
          try 
        {
            System.out.println("5");
             Class.forName("com.mysql.jdbc.Driver");
               conn = DriverManager.getConnection(DB_URL, USER, pass);
                stmt = conn.createStatement();
            String sql, sql1;
                System.out.println("8");
                sql = "Delete from adminuser where Admin_Id=('"+a.Admin_Id+"')";
                        stmt.executeUpdate(sql);
                System.out.println("7");
                 stmt.close();
            conn.close();
        } 
          catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        }
       finally {
            //finally block used to close resources
            try {
                if (stmt != null)
                {
                    stmt.close();
                }
            } 
            catch (SQLException se2) 
            {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } 
            catch (SQLException se) {
                se.printStackTrace();
            }
          }
     }
         public static List<Admin> getAllAdmin() {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<Admin> us = new ArrayList<Admin>();
        try {
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            stmt = conn.createStatement();
            String sql;

            sql = "Select * from adminuser";
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) 
            {
           // DBConnection db = new DBConnection();
              Admin Ad= new Admin();

                Ad.Admin_Id= rs.getInt("Admin_Id");
                Ad.F_Name=rs.getString("F_Name");
                Ad.L_Name=rs.getString("L_Name");
                Ad.Date_of_birth=rs.getString("Date_of_birth");
                Ad.Gender=rs.getString("Gender");
                Ad.Contact_No=rs.getString("Contact_No");
                Ad.Email_Id = rs.getString("Email_Id");
                Ad.Password = rs.getString("Password");
                Ad.R_Password=rs.getString("R_Password");
                Ad.City=rs.getString("City");
                Ad.Address=rs.getString("Address");
                us.add(Ad);
            }
            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();

        } finally {
            //finally block used to close resources
            try {
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException se2) {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException se) {
                se.printStackTrace();
            }
        }
        return us;
    }
          public static List<Admin> getAllAdminById(Admin aa) {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<Admin> us = new ArrayList<Admin>();
        try {
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            stmt = conn.createStatement();
            String sql;

            sql = "Select * from adminuser where Admin_Id='"+aa.Admin_Id+"'";
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) 
            {
           // DBConnection db = new DBConnection();
            Admin Ad= new Admin();

                Ad.Admin_Id= rs.getInt("Admin_Id");
                Ad.F_Name=rs.getString("F_Name");
                Ad.L_Name=rs.getString("L_Name");
                Ad.Date_of_birth=rs.getString("Date_of_birth");
                Ad.Gender=rs.getString("Gender");
                Ad.Contact_No=rs.getString("Contact_No");
                Ad.Email_Id = rs.getString("Email_Id");
                Ad.Password = rs.getString("Password");
                Ad.R_Password=rs.getString("R_Password");
                Ad.City=rs.getString("City");
                Ad.Address=rs.getString("Address");
                us.add(Ad);
            }
            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();

        } finally {
            //finally block used to close resources
            try {
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException se2) {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException se) {
                se.printStackTrace();
            }
        }
        return us;
    }
    public static void add(Book b)
    {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<Book> book = new ArrayList<Book>();
        try 
        {
            System.out.println("5");
            //STEP 2: Register JDBC driver
            Class.forName("com.mysql.jdbc.Driver");
            //STEP 3: Open a connection
            //System.out.println("Connecting to database...");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            //STEP 4: Execute a query
            //System.out.println("Creating statement...");
            stmt = conn.createStatement();
            String sql, sql1;
           
                
                System.out.println("6");
                sql = "INSERT INTO book_detail(Reference_No, Book_Name, Author_Name, Book_Category, Book_Language, Edition_No, Publisher_Name, Y_of_publication, Book_Price, T_Quantity, Description) VALUES ('" + b.Reference_No + "','" +b.Book_Name + "','" +b.Author_Name+ "','"+b.Book_Category+"','"+b.Book_Language+"','"+b.Edition_No+"','"+b.Publisher_Name+"','"+b.Y_of_publication+"','"+b.Book_Price+"','"+b.T_Quantity+"','"+b.Description+"')";
              stmt.executeUpdate(sql);
                System.out.println("7");
           

            stmt.close();
            conn.close();
        } 
       catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        }
       finally {
            //finally block used to close resources
            try {
                if (stmt != null)
                {
                    stmt.close();
                }
            } 
            catch (SQLException se2) 
            {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } 
            catch (SQLException se) {
                se.printStackTrace();
            }
               
        }
        
    }
    public static void update(Book b)
    {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<Book> book = new ArrayList<Book>();
        try 
        {
            System.out.println("5");
            //STEP 2: Register JDBC driver
            Class.forName("com.mysql.jdbc.Driver");
            //STEP 3: Open a connection
            //System.out.println("Connecting to database...");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            //STEP 4: Execute a query
            //System.out.println("Creating statement...");
            stmt = conn.createStatement();
            String sql, sql1;
           
                
                System.out.println("6");
                sql = "UPDATE book_detail SET Reference_No='" + b.Reference_No + "',Book_Name='" +b.Book_Name + "',Author_Name='" +b.Author_Name+ "',Book_Category='"+b.Book_Category+"',Book_Language='"+b.Book_Language+"',Edition_No='"+b.Edition_No+"',Publisher_Name='"+b.Publisher_Name+"',Y_of_publication='"+b.Y_of_publication+"',Book_Price='"+b.Book_Price+"',T_Quantity='"+b.T_Quantity+"',Description='"+b.Description+"' WHERE Book_Id='"+b.Book_Id+"'";
              stmt.executeUpdate(sql);
                System.out.println("7");
           

            stmt.close();
            conn.close();
        } 
       catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        }
       finally {
            //finally block used to close resources
            try {
                if (stmt != null)
                {
                    stmt.close();
                }
            } 
            catch (SQLException se2) 
            {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } 
            catch (SQLException se) {
                se.printStackTrace();
            }
               
        }
        
    }
    
        public static void updateQuantity(Book b)
    {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<Book> book = new ArrayList<Book>();
        try 
        {
            System.out.println("5");
            //STEP 2: Register JDBC driver
            Class.forName("com.mysql.jdbc.Driver");
            //STEP 3: Open a connection
            //System.out.println("Connecting to database...");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            //STEP 4: Execute a query
            //System.out.println("Creating statement...");
            stmt = conn.createStatement();
            String sql, sql1;
           
                
                System.out.println("6");
                sql = "UPDATE book_detail SET T_Quantity='"+b.T_Quantity+"' WHERE Book_Id='"+b.Book_Id+"'";
              stmt.executeUpdate(sql);
                System.out.println("7");
           

            stmt.close();
            conn.close();
        } 
       catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        }
       finally {
            //finally block used to close resources
            try {
                if (stmt != null)
                {
                    stmt.close();
                }
            } 
            catch (SQLException se2) 
            {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } 
            catch (SQLException se) {
                se.printStackTrace();
            }
               
        }
        
    }
   public static void delete(Book b)
    {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<Book> book = new ArrayList<Book>();
        try 
        {
            System.out.println("5");
            //STEP 2: Register JDBC driver
            Class.forName("com.mysql.jdbc.Driver");
            //STEP 3: Open a connection
            //System.out.println("Connecting to database...");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            //STEP 4: Execute a query
            //System.out.println("Creating statement...");
            stmt = conn.createStatement();
            String sql, sql1;
           
                
                System.out.println("6");
                sql = "Delete from student where Book_Id=('"+b.Book_Id+"')";
              stmt.executeUpdate(sql);
                System.out.println("7");
           

            stmt.close();
            conn.close();
        } 
       catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        }
       finally {
            //finally block used to close resources
            try {
                if (stmt != null)
                {
                    stmt.close();
                }
            } 
            catch (SQLException se2) 
            {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } 
            catch (SQLException se) {
                se.printStackTrace();
            }
               
        }
        
    }
    public static List<Book> getAllBook() {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<Book> us = new ArrayList<Book>();
        try {
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            stmt = conn.createStatement();
            String sql;

            sql = "Select * from book_detail";
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) 
            {
           // DBConnection db = new DBConnection();
          Book b = new Book();

                b.Book_Id= rs.getInt("Book_Id");
                b.Reference_No= rs.getString("Reference_No");
                b.Book_Name= rs.getString("Book_Name");
                b.Author_Name= rs.getString("Author_Name");
                b.Book_Category= rs.getString("Book_Category");
                b.Book_Language= rs.getString("Book_Language");
                b.Edition_No= rs.getString("Edition_No");
                b.Publisher_Name= rs.getString("Publisher_Name");
                b.Y_of_publication= rs.getString("Y_of_publication");
                b.Book_Price=rs.getString("Book_Price");
                b.T_Quantity=rs.getString("T_Quantity");  
                b.Description=rs.getString("Description");
                us.add(b);
            }
            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();

        } finally {
            //finally block used to close resources
            try {
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException se2) {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException se) {
                se.printStackTrace();
            }
        }
        return us;
    }
     
       public static List<Book> getAllBookById(Book bb) {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<Book> us = new ArrayList<Book>();
        try {
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            stmt = conn.createStatement();
            String sql;

            sql =  "Select * from book_detail where Book_Id=('"+bb.Book_Id+"')";
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) 
            {
           // DBConnection db = new DBConnection();
               Book b = new Book();

                b.Book_Id= rs.getInt("Book_Id");
                b.Reference_No= rs.getString("Reference_No");
                b.Book_Name= rs.getString("Book_Name");
                b.Author_Name= rs.getString("Author_Name");
                b.Book_Category= rs.getString("Book_Category");
                b.Book_Language= rs.getString("Book_Language");
                b.Edition_No= rs.getString("Edition_No");
                b.Publisher_Name= rs.getString("Publisher_Name");
                b.Y_of_publication= rs.getString("Y_of_publication");
                b.Book_Price=rs.getString("Book_Price");
                b.T_Quantity=rs.getString("T_Quantity");  
                b.Description=rs.getString("Description");
                us.add(b);
            }
            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();

        } finally {
            //finally block used to close resources
            try {
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException se2) {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException se) {
                se.printStackTrace();
            }
        }
        return us;
    }
    
    
     public static void add(Student s)
    {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<Student> student = new ArrayList<Student>();
        try 
        {
            System.out.println("5");
            //STEP 2: Register JDBC driver
            Class.forName("com.mysql.jdbc.Driver");
            //STEP 3: Open a connection
            //System.out.println("Connecting to database...");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            //STEP 4: Execute a query
            //System.out.println("Creating statement...");
            stmt = conn.createStatement();
            String sql, sql1;
           
                
                System.out.println("6");
                sql = "INSERT INTO student(Student_Name, Fathers_Name, Mothers_Name, Date_of_birth, Gender, Contact_No, Department, Roll_No, Session, Semester, City, Address) VALUES ('" +s.Student_Name + "','" +s.Fathers_Name + "','" +s.Mothers_Name+ "','"+s.Date_of_birth+"','"+s.Gender+"','"+s.Contact_No+"','"+s.Department+"','"+s.Roll_No+"','"+s.Session+"','"+s.Semester+"','"+s.City+"','"+s.Address+"')";
              stmt.executeUpdate(sql);
                System.out.println("7");
           

            stmt.close();
            conn.close();
        } 
       catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        }
       finally {
            //finally block used to close resources
            try {
                if (stmt != null)
                {
                    stmt.close();
                }
            } 
            catch (SQLException se2) 
            {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } 
            catch (SQLException se) {
                se.printStackTrace();
            }
               
        }
        
    }
      public static void update(Student s)
    {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<Student> student = new ArrayList<Student>();
        try 
        {
            System.out.println("5");
            //STEP 2: Register JDBC driver
            Class.forName("com.mysql.jdbc.Driver");
            //STEP 3: Open a connection
            //System.out.println("Connecting to database...");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            //STEP 4: Execute a query
            //System.out.println("Creating statement...");
            stmt = conn.createStatement();
            String sql, sql1;
           
                
                System.out.println("6");
                sql = "UPDATE student SET Student_Name='" +s.Student_Name + "',Fathers_Name='"+s.Fathers_Name+"',Mothers_Name='"+s.Mothers_Name+ "',Date_of_birth='"+s.Date_of_birth+"',Gender='"+s.Gender+"',Contact_No='"+s.Contact_No+"',Department='"+s.Department+"',Roll_No='"+s.Roll_No+"',Session='"+s.Session+"',Semester='"+s.Semester+"',City='"+s.City+"',Address='"+s.Address+"' where S_Id='"+s.S_Id+"'";
              stmt.executeUpdate(sql);
                System.out.println("7");
           

            stmt.close();
            conn.close();
        } 
       catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        }
       finally {
            //finally block used to close resources
            try {
                if (stmt != null)
                {
                    stmt.close();
                }
            } 
            catch (SQLException se2) 
            {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } 
            catch (SQLException se) {
                se.printStackTrace();
            }
               
        }
        
    }
    public static void delete(Student s)
    {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<Student> student = new ArrayList<Student>();
        try 
        {
            System.out.println("5");
            //STEP 2: Register JDBC driver
            Class.forName("com.mysql.jdbc.Driver");
            //STEP 3: Open a connection
            //System.out.println("Connecting to database...");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            //STEP 4: Execute a query
            //System.out.println("Creating statement...");
            stmt = conn.createStatement();
            String sql, sql1;
           
                
                System.out.println("6");
                sql = "Delete from student where S_Id=('"+s.S_Id+"')";
              stmt.executeUpdate(sql);
                System.out.println("7");
           

            stmt.close();
            conn.close();
        } 
       catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        }
       finally {
            //finally block used to close resources
            try {
                if (stmt != null)
                {
                    stmt.close();
                }
            } 
            catch (SQLException se2) 
            {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } 
            catch (SQLException se) {
                se.printStackTrace();
            }
               
        }
        
    }
     public static List<Student> getAllStudent() {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<Student> us = new ArrayList<Student>();
        try {
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            stmt = conn.createStatement();
            String sql;

            sql = "Select * from student";
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) 
            {
           // DBConnection db = new DBConnection();
          Student s= new Student();

                s.S_Id= rs.getInt("S_Id");
                s.Student_Name= rs.getString("Student_Name");
                s.Fathers_Name= rs.getString("Fathers_Name");
                s.Mothers_Name= rs.getString("Mothers_Name");
                s.Date_of_birth= rs.getString("Date_of_birth");
                s.Gender= rs.getString("Gender");
                s.Contact_No= rs.getString("Contact_No");
                s.Department= rs.getString("Department");
                s.Roll_No= rs.getString("Roll_No");
                s.Session=rs.getString("Session");
                s.Semester=rs.getString("Semester");  
                s.City=rs.getString("City");
                s.Address=rs.getString("Address");
                us.add(s);
            }
            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();

        } finally {
            //finally block used to close resources
            try {
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException se2) {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException se) {
                se.printStackTrace();
            }
        }
        return us;
    }
     
       public static List<Student> getAllStudentById(Student ss) {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<Student> us = new ArrayList<Student>();
        try {
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            stmt = conn.createStatement();
            String sql;

            sql =  "Select * from student where S_Id=('"+ss.S_Id+"')";
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) 
            {
           // DBConnection db = new DBConnection();
          Student s= new Student();

                s.S_Id= rs.getInt("S_Id");
                s.Student_Name= rs.getString("Student_Name");
                s.Fathers_Name= rs.getString("Fathers_Name");
                s.Mothers_Name= rs.getString("Mothers_Name");
                s.Date_of_birth= rs.getString("Date_of_birth");
                s.Gender= rs.getString("Gender");
                s.Contact_No= rs.getString("Contact_No");
                s.Department= rs.getString("Department");
                s.Roll_No= rs.getString("Roll_No");
                s.Session=rs.getString("Session");
                s.Semester=rs.getString("Semester");  
                s.City=rs.getString("City");
                s.Address=rs.getString("Address");
                us.add(s);
            }
            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();

        } finally {
            //finally block used to close resources
            try {
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException se2) {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException se) {
                se.printStackTrace();
            }
        }
        return us;
    }
    
    
     public static void add(Faculty f)
    {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<Faculty> faculty = new ArrayList<Faculty>();
        try 
        {
            System.out.println("5");
            //STEP 2: Register JDBC driver
            Class.forName("com.mysql.jdbc.Driver");
            //STEP 3: Open a connection
            //System.out.println("Connecting to database...");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            //STEP 4: Execute a query
            //System.out.println("Creating statement...");
            stmt = conn.createStatement();
            String sql, sql1;
           
                
                System.out.println("6");
                sql = "INSERT INTO faculty(Faculty_Name, Date_of_birth, Gender, Contact_No, Designation, Department, Email_Id, City, Address) VALUES ('"+f.Faculty_Name+"','"+f.Date_of_birth+"','"+f.Gender+"','"+f.Contact_No+"','"+f.Designation+"','"+f.Department+"','"+f.Email_Id+"','"+f.City+"','"+f.Address+"')";
              stmt.executeUpdate(sql);
                System.out.println("7");
           

            stmt.close();
            conn.close();
        } 
       catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        }
       finally {
            //finally block used to close resources
            try {
                if (stmt != null)
                {
                    stmt.close();
                }
            } 
            catch (SQLException se2) 
            {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } 
            catch (SQLException se) {
                se.printStackTrace();
            }
               
        }
        
    }
     public static void update(Faculty f)
    {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<Faculty> faculty = new ArrayList<Faculty>();
        try 
        {
            System.out.println("5");
            //STEP 2: Register JDBC driver
            Class.forName("com.mysql.jdbc.Driver");
            //STEP 3: Open a connection
            //System.out.println("Connecting to database...");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            //STEP 4: Execute a query
            //System.out.println("Creating statement...");
            stmt = conn.createStatement();
            String sql, sql1;
           
                
                System.out.println("6");
                sql = "UPDATE faculty SET Faculty_Name='"+f.Faculty_Name+"',Date_of_birth='"+f.Date_of_birth+"',Gender='"+f.Gender+"',Contact_No='"+f.Contact_No+"',Designation='"+f.Designation+"',Department='"+f.Department+"',Email_Id='"+f.Email_Id+"',City='"+f.City+"',Address='"+f.Address+"' where F_Id='"+f.F_Id+"'";
              stmt.executeUpdate(sql);
                System.out.println("7");
           

            stmt.close();
            conn.close();
        } 
       catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        }
       finally {
            //finally block used to close resources
            try {
                if (stmt != null)
                {
                    stmt.close();
                }
            } 
            catch (SQLException se2) 
            {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } 
            catch (SQLException se) {
                se.printStackTrace();
            }
               
        }
        
    }
    public static void delete(Faculty f)
    {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<Faculty> faculty = new ArrayList<Faculty>();
        try 
        {
            System.out.println("5");
            //STEP 2: Register JDBC driver
            Class.forName("com.mysql.jdbc.Driver");
            //STEP 3: Open a connection
            //System.out.println("Connecting to database...");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            //STEP 4: Execute a query
            //System.out.println("Creating statement...");
            stmt = conn.createStatement();
            String sql, sql1;
           
                
                System.out.println("6");
                sql = "Delete from faculty where F_Id=('"+f.F_Id+"')";
              stmt.executeUpdate(sql);
                System.out.println("7");
           

            stmt.close();
            conn.close();
        } 
       catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        }
       finally {
            //finally block used to close resources
            try {
                if (stmt != null)
                {
                    stmt.close();
                }
            } 
            catch (SQLException se2) 
            {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } 
            catch (SQLException se) {
                se.printStackTrace();
            }
               
        }
        
    }
      public static List<Faculty> getAllFaculty() {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<Faculty> us = new ArrayList<Faculty>();
        try {
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            stmt = conn.createStatement();
            String sql;

            sql = "Select * from faculty";
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) 
            {
           // DBConnection db = new DBConnection();
          Faculty f= new Faculty();

                f.F_Id= rs.getInt("F_Id");
                f.Faculty_Name= rs.getString("Faculty_Name");
                f.Date_of_birth= rs.getString("Date_of_birth");
                f.Gender= rs.getString("Gender");
                f.Contact_No= rs.getString("Contact_No");
                f.Designation= rs.getString("Designation");
                f.Department= rs.getString("Department");
                f.Email_Id= rs.getString("Email_Id");
                f.City=rs.getString("City");
                f.Address=rs.getString("Address");
                us.add(f);
            }
            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();

        } finally {
            //finally block used to close resources
            try {
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException se2) {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException se) {
                se.printStackTrace();
            }
        }
        return us;
    }
     
       public static List<Faculty> getAllFacultyById(Faculty ff) {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<Faculty> us = new ArrayList<Faculty>();
        try {
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            stmt = conn.createStatement();
            String sql;

            sql =  "Select * from faculty where F_Id=('"+ff.F_Id+"')";
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) 
            {
           // DBConnection db = new DBConnection();
         Faculty f= new Faculty();

                f.F_Id= rs.getInt("F_Id");
                f.Faculty_Name= rs.getString("Faculty_Name");
                f.Date_of_birth= rs.getString("Date_of_birth");
                f.Gender= rs.getString("Gender");
                f.Contact_No= rs.getString("Contact_No");
                f.Designation= rs.getString("Designation");
                f.Department= rs.getString("Department");
                f.Email_Id= rs.getString("Email_Id");
                f.City=rs.getString("City");
                f.Address=rs.getString("Address");
                us.add(f);
            }
            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();

        } finally {
            //finally block used to close resources
            try {
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException se2) {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException se) {
                se.printStackTrace();
            }
        }
        return us;
    }
    public static void issue(IssueBook ib)
    {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<IssueBook> Issuebook = new ArrayList<IssueBook>();
        try 
        {
            System.out.println("5");
            //STEP 2: Register JDBC driver
            Class.forName("com.mysql.jdbc.Driver");
            //STEP 3: Open a connection
            //System.out.println("Connecting to database...");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            //STEP 4: Execute a query
            //System.out.println("Creating statement...");
            stmt = conn.createStatement();
            String sql, sql1;
           
                
                System.out.println("6");
                sql = "INSERT INTO issue_book(Book_Id_1, Book_Id_2, Book_Id_3, Reference_No_1,Reference_No_2, Reference_No_3, Book_Name_1, Book_Name_2, Book_Name_3, Book_Language_1, Book_Language_2, Book_Language_3, T_B_Quantity_1, T_B_Quantity_2, T_B_Quantity_3, I_B_Quantity_1, I_B_Quantity_2, I_B_Quantity_3, L_B_Quantity_1, L_B_Quantity_2, L_B_Quantity_3, Issue_Date, Return_Date, S_Id, F_Id, Student_Name, Faculty_Name, Contact_No, Department) VALUES ('" +ib.Book_Id_1+ "','"+ib.Book_Id_2+"','"+ib.Book_Id_3+"','"+ib.Reference_No_1+"','"+ib.Reference_No_2+"','"+ib.Reference_No_3+"','" +ib.Book_Name_1+ "','"+ib.Book_Name_2+"','"+ib.Book_Name_3+"','"+ib.Book_Language_1+"','"+ib.Book_Language_2+"','"+ib.Book_Language_3+"','"+ib.T_B_Quantity_1+"','"+ib.T_B_Quantity_2+"','"+ib.T_B_Quantity_3+"','"+ib.I_B_Quantity_1+"','"+ib.I_B_Quantity_2+"','"+ib.I_B_Quantity_3+"','"+ib.L_B_Quantity_1+"','"+ib.L_B_Quantity_2+"','"+ib.L_B_Quantity_3+"','"+ib.Issue_Date+"','"+ib.Return_Date+"','"+ib.S_Id+"','"+ib.F_Id+"','"+ib.Student_Name+"','"+ib.Faculty_Name+"','"+ib.Contact_No+"','"+ib.Department+"')";
              stmt.executeUpdate(sql);
                System.out.println("7");
           

            stmt.close();
            conn.close();
        } 
       catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        }
       finally {
            //finally block used to close resources
            try {
                if (stmt != null)
                {
                    stmt.close();
                }
            } 
            catch (SQLException se2) 
            {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } 
            catch (SQLException se) {
                se.printStackTrace();
            }
               
        }
        
    }
     
//public static void update(IssueBook ib)
//    {
//        Connection conn = null;
//        java.sql.Statement stmt = null;
//        List<IssueBook> Issuebook = new ArrayList<IssueBook>();
//        try 
//        {
//            System.out.println("5");
//            //STEP 2: Register JDBC driver
//            Class.forName("com.mysql.jdbc.Driver");
//            //STEP 3: Open a connection
//            //System.out.println("Connecting to database...");
//            conn = DriverManager.getConnection(DB_URL, USER, pass);
//            //STEP 4: Execute a query
//            //System.out.println("Creating statement...");
//            stmt = conn.createStatement();
//            String sql, sql1;
//           
//                
//                System.out.println("6");
//                sql = "UPDATE issue_book SET Book_Id_1='"+ib.Book_Id_1+"',Book_Id_2='"+ib.Book_Id_2+"',Book_Id_3='"+ib.Book_Id_3+"',Reference_No_1='" +ib.Reference_No_1+"',Reference_No_2='" +ib.Reference_No_2+"',Reference_No_3='" +ib.Reference_No_3+"',Book_Name_1='" +ib.Book_Name_1+ "',Book_Name_2='" +ib.Book_Name_2+ "',Book_Name_3='" +ib.Book_Name_3+ "',Book_Language_1='"+ib.Book_Language_1+"',Book_Language_2='"+ib.Book_Language_2+"',Book_Language_3='"+ib.Book_Language_3+"',Issue_Date='"+ib.Issue_Date+"',Return_Date='"+ib.Return_Date+"',S_Id='"+ib.S_Id+"',F_Id='"+ib.F_Id+"',Student_Name='"+ib.Student_Name+"',Faculty_Name='"+ib.Faculty_Name+"',Contact_No='"+ib.Contact_No+"',Department='"+ib.Department+"' where Issue_Book_Id='"+ib.Issue_Book_Id+"'";
//              stmt.executeUpdate(sql);
//                System.out.println("7");
//           
//
//            stmt.close();
//            conn.close();
//        } 
//       catch (SQLException se) {
//            //Handle errors for JDBC
//            se.printStackTrace();
//        } catch (Exception e) {
//            //Handle errors for Class.forName
//            e.printStackTrace();
//        }
//       finally {
//            //finally block used to close resources
//            try {
//                if (stmt != null)
//                {
//                    stmt.close();
//                }
//            } 
//            catch (SQLException se2) 
//            {
//            }// nothing we can do
//            try {
//                if (conn != null) {
//                    conn.close();
//                }
//            } 
//            catch (SQLException se) {
//                se.printStackTrace();
//            }
//               
//        }
//        
//    }
    
     public static void delete(IssueBook ib)
    {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<IssueBook> Issuebook = new ArrayList<IssueBook>();
        try 
        {
            System.out.println("5");
            //STEP 2: Register JDBC driver
            Class.forName("com.mysql.jdbc.Driver");
            //STEP 3: Open a connection
            //System.out.println("Connecting to database...");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            //STEP 4: Execute a query
            //System.out.println("Creating statement...");
            stmt = conn.createStatement();
            String sql, sql1;
           
                
                System.out.println("6");
                sql = "Delete from issue_book where Issue_Book_Id=('"+ib.Issue_Book_Id+"')";
              stmt.executeUpdate(sql);
                System.out.println("7");
           

            stmt.close();
            conn.close();
        } 
       catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        }
       finally {
            //finally block used to close resources
            try {
                if (stmt != null)
                {
                    stmt.close();
                }
            } 
            catch (SQLException se2) 
            {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } 
            catch (SQLException se) {
                se.printStackTrace();
            }
               
        }
        
    }
     
      public static List<IssueBook> getAllIssueBook() {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<IssueBook> us = new ArrayList<IssueBook>();
        try {
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            stmt = conn.createStatement();
            String sql;

            sql = "Select * from issue_book";
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) 
            {
           // DBConnection db = new DBConnection();
          IssueBook ib= new IssueBook();
                ib.Issue_Book_Id=rs.getInt("Issue_Book_Id");
                ib.Book_Id_1=rs.getInt("Book_Id_1");
                ib.Book_Id_2=rs.getInt("Book_Id_2");
                ib.Book_Id_3=rs.getInt("Book_Id_3");
                ib.Reference_No_1= rs.getString("Reference_No_1");
                ib.Reference_No_2= rs.getString("Reference_No_2");
                ib.Reference_No_3= rs.getString("Reference_No_3");
                ib.Book_Name_1= rs.getString("Book_Name_1");
                ib.Book_Name_2= rs.getString("Book_Name_2");
                ib.Book_Name_3= rs.getString("Book_Name_3");
                ib.Book_Language_1= rs.getString("Book_Language_1");
                ib.Book_Language_2= rs.getString("Book_Language_2");
                ib.Book_Language_3= rs.getString("Book_Language_3");
                ib.T_B_Quantity_1=rs.getString("T_B_Quantity_1");
                ib.T_B_Quantity_2=rs.getString("T_B_Quantity_2");
                ib.T_B_Quantity_3=rs.getString("T_B_Quantity_3");
                ib.I_B_Quantity_1=rs.getString("I_B_Quantity_1");
                ib.I_B_Quantity_2=rs.getString("I_B_Quantity_2");
                ib.I_B_Quantity_3=rs.getString("I_B_Quantity_3");
                ib.L_B_Quantity_1=rs.getString("L_B_Quantity_1");
                ib.L_B_Quantity_2=rs.getString("L_B_Quantity_2");
                ib.L_B_Quantity_3=rs.getString("L_B_Quantity_3");
                ib.Issue_Date= rs.getString("Issue_Date");
                ib.Return_Date= rs.getString("Return_Date");
                ib.S_Id= rs.getInt("S_Id");
                ib.F_Id= rs.getInt("F_Id");
                ib.Student_Name=rs.getString("Student_Name");
                ib.Faculty_Name=rs.getString("Faculty_Name");
                ib.Contact_No=rs.getString("Contact_No");
                ib.Department=rs.getString("Department");
                us.add(ib);
            }
            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();

        } finally {
            //finally block used to close resources
            try {
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException se2) {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException se) {
                se.printStackTrace();
            }
        }
        return us;
    }
     
       public static List<IssueBook> getAllIssueBookById(IssueBook isb) {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<IssueBook> us = new ArrayList<IssueBook>();
        try {
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            stmt = conn.createStatement();
            String sql;

            sql =  "Select * from issue_book where Issue_Book_Id=('"+isb.Issue_Book_Id+"')";
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) 
            {
           // DBConnection db = new DBConnection();
         IssueBook ib= new IssueBook();
            ib.Issue_Book_Id=rs.getInt("Issue_Book_Id");
                ib.Book_Id_1=rs.getInt("Book_Id_1");
                ib.Book_Id_2=rs.getInt("Book_Id_2");
                ib.Book_Id_3=rs.getInt("Book_Id_3");
                ib.Reference_No_1= rs.getString("Reference_No_1");
                ib.Reference_No_2= rs.getString("Reference_No_2");
                ib.Reference_No_3= rs.getString("Reference_No_3");
                ib.Book_Name_1= rs.getString("Book_Name_1");
                ib.Book_Name_2= rs.getString("Book_Name_2");
                ib.Book_Name_3= rs.getString("Book_Name_3");
                ib.Book_Language_1= rs.getString("Book_Language_1");
                ib.Book_Language_2= rs.getString("Book_Language_2");
                ib.Book_Language_3= rs.getString("Book_Language_3");
                ib.T_B_Quantity_1=rs.getString("T_B_Quantity_1");
                ib.T_B_Quantity_2=rs.getString("T_B_Quantity_2");
                ib.T_B_Quantity_3=rs.getString("T_B_Quantity_3");
                ib.I_B_Quantity_1=rs.getString("I_B_Quantity_1");
                ib.I_B_Quantity_2=rs.getString("I_B_Quantity_2");
                ib.I_B_Quantity_3=rs.getString("I_B_Quantity_3");
                ib.L_B_Quantity_1=rs.getString("L_B_Quantity_1");
                ib.L_B_Quantity_2=rs.getString("L_B_Quantity_2");
                ib.L_B_Quantity_3=rs.getString("L_B_Quantity_3");
                ib.Issue_Date= rs.getString("Issue_Date");
                ib.Return_Date= rs.getString("Return_Date");
                ib.S_Id= rs.getInt("S_Id");
                ib.F_Id= rs.getInt("F_Id");
                ib.Student_Name=rs.getString("Student_Name");
                ib.Faculty_Name=rs.getString("Faculty_Name");
                ib.Contact_No=rs.getString("Contact_No");
                ib.Department=rs.getString("Department");
                us.add(ib);
            }
            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();

        } finally {
            //finally block used to close resources
            try {
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException se2) {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException se) {
                se.printStackTrace();
            }
        }
        return us;
    }
       
    
      public static void rbook(ReturBook rb)
    {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<ReturBook> ReturBook = new ArrayList<ReturBook>();
        try 
        {
            System.out.println("5");
            //STEP 2: Register JDBC driver
            Class.forName("com.mysql.jdbc.Driver");
            //STEP 3: Open a connection
            //System.out.println("Connecting to database...");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            //STEP 4: Execute a query
            //System.out.println("Creating statement...");
            stmt = conn.createStatement();
            String sql, sql1;
           
                
                System.out.println("6");
                sql = "INSERT INTO return_book(Issue_Book_Id, Book_Id_1, Book_Id_2, Book_Id_3, Reference_No_1,Reference_No_2, Reference_No_3, Book_Name_1, Book_Name_2, Book_Name_3, Book_Language_1, Book_Language_2, Book_Language_3, I_B_Quantity_1, I_B_Quantity_2, I_B_Quantity_3, L_B_Quantity_1, L_B_Quantity_2,L_B_Quantity_3, R_B_Quantity_1, R_B_Quantity_2, R_B_Quantity_3, T_B_Quantity_1, T_B_Quantity_2, T_B_Quantity_3, Issue_Date, Return_Date, C_Return_Date, Over_Date, Fine_Charge, Fine_Amount, S_Id, F_Id, Student_Name, Faculty_Name, Contact_No, Department) VALUES ('"+rb.Issue_Book_Id+"','"+rb.Book_Id_1+ "','"+rb.Book_Id_2+"','"+rb.Book_Id_3+"','"+rb.Reference_No_1+"','"+rb.Reference_No_2+"','"+rb.Reference_No_3+"','" +rb.Book_Name_1+ "','"+rb.Book_Name_2+"','"+rb.Book_Name_3+"','"+rb.Book_Language_1+"','"+rb.Book_Language_2+"','"+rb.Book_Language_3+"','"+rb.I_B_Quantity_1+"','"+rb.I_B_Quantity_2+"','"+rb.I_B_Quantity_3+"','"+rb.L_B_Quantity_1+"','"+rb.L_B_Quantity_2+"','"+rb.L_B_Quantity_3+"','"+rb.R_B_Quantity_1+"','"+rb.R_B_Quantity_2+"','"+rb.R_B_Quantity_3+"','"+rb.T_B_Quantity_1+"','"+rb.T_B_Quantity_2+"','"+rb.T_B_Quantity_3+"','"+rb.Issue_Date+"','"+rb.Return_Date+"','"+rb.C_Return_Date+"','"+rb.Over_Date+"','"+rb.Fine_Charge+"','"+rb.Fine_Amount+"','"+rb.S_Id+"','"+rb.F_Id+"','"+rb.Student_Name+"','"+rb.Faculty_Name+"','"+rb.Contact_No+"','"+rb.Department+"')";
              stmt.executeUpdate(sql);
                System.out.println("7");
           

            stmt.close();
            conn.close();
        } 
       catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        }
       finally {
            //finally block used to close resources
            try {
                if (stmt != null)
                {
                    stmt.close();
                }
            } 
            catch (SQLException se2) 
            {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } 
            catch (SQLException se) {
                se.printStackTrace();
            }
               
        }
        
    }
//   public static void update(ReturBook rb)
//    {
//        Connection conn = null;
//        java.sql.Statement stmt = null;
//        List<ReturBook> ReturBook = new ArrayList<ReturBook>();
//        try 
//        {
//            System.out.println("5");
//            //STEP 2: Register JDBC driver
//            Class.forName("com.mysql.jdbc.Driver");
//            //STEP 3: Open a connection
//            //System.out.println("Connecting to database...");
//            conn = DriverManager.getConnection(DB_URL, USER, pass);
//            //STEP 4: Execute a query
//            //System.out.println("Creating statement...");
//            stmt = conn.createStatement();
//            String sql, sql1;
//           
//                
//                System.out.println("6");
//              sql = "UPDATE return_book SET Issue_Book_Id='"+rb.Issue_Book_Id+"',Book_Id_1='"+rb.Book_Id_1+"',Book_Id_2='"+rb.Book_Id_2+"',Book_Id_3='"+rb.Book_Id_3+"',Reference_No_1='" +rb.Reference_No_1+"',Reference_No_2='" +rb.Reference_No_2+"',Reference_No_3='" +rb.Reference_No_3+"',Book_Name_1='" +rb.Book_Name_1+ "',Book_Name_2='" +rb.Book_Name_2+ "',Book_Name_3='" +rb.Book_Name_3+ "',Book_Language_1='"+rb.Book_Language_1+"',Book_Language_2='"+rb.Book_Language_2+"',Book_Language_3='"+rb.Book_Language_3+"',Issue_Date='"+rb.Issue_Date+"',Return_Date='"+rb.Return_Date+"',S_Id='"+rb.S_Id+"',F_Id='"+rb.F_Id+"',Student_Name='"+rb.Student_Name+"',Faculty_Name='"+rb.Faculty_Name+"',Contact_No='"+rb.Contact_No+"',Department='"+rb.Department+"' where Return_Book_Id=('"+rb.Return_Book_Id+"')";
//              stmt.executeUpdate(sql);
//                System.out.println("7");
//           
//
//            stmt.close();
//            conn.close();
//        } 
//       catch (SQLException se) {
//            //Handle errors for JDBC
//            se.printStackTrace();
//        } catch (Exception e) {
//            //Handle errors for Class.forName
//            e.printStackTrace();
//        }
//       finally {
//            //finally block used to close resources
//            try {
//                if (stmt != null)
//                {
//                    stmt.close();
//                }
//            } 
//            catch (SQLException se2) 
//            {
//            }// nothing we can do
//            try {
//                if (conn != null) {
//                    conn.close();
//                }
//            } 
//            catch (SQLException se) {
//                se.printStackTrace();
//            }
//               
//        }
//        
//    } 
   public static void delete(ReturBook rb)
    {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<ReturBook> ReturBook = new ArrayList<ReturBook>();
        try 
        {
            System.out.println("5");
            //STEP 2: Register JDBC driver
            Class.forName("com.mysql.jdbc.Driver");
            //STEP 3: Open a connection
            //System.out.println("Connecting to database...");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            //STEP 4: Execute a query
            //System.out.println("Creating statement...");
            stmt = conn.createStatement();
            String sql, sql1;
           
                
                System.out.println("6");
                sql = "Delete from return_book where Return_Book_Id=('"+rb.Return_Book_Id+"')";
                       stmt.executeUpdate(sql);
                System.out.println("7");
           

            stmt.close();
            conn.close();
        } 
       catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();
        }
       finally {
            //finally block used to close resources
            try {
                if (stmt != null)
                {
                    stmt.close();
                }
            } 
            catch (SQLException se2) 
            {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } 
            catch (SQLException se) {
                se.printStackTrace();
            }
               
        }
        
    }
   
     public static List<ReturBook> getAllReturBook() {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<ReturBook> us = new ArrayList<ReturBook>();
        try {
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            stmt = conn.createStatement();
            String sql;

            sql = "Select * from return_book";
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) 
            {
           // DBConnection db = new DBConnection();
          ReturBook rb= new ReturBook();

                rb.Issue_Book_Id=rs.getInt("Issue_Book_Id");
                rb.Book_Id_1=rs.getInt("Book_Id_1");
                rb.Book_Id_2=rs.getInt("Book_Id_2");
                rb.Book_Id_3=rs.getInt("Book_Id_3");
                rb.Reference_No_1= rs.getString("Reference_No_1");
                rb.Reference_No_2= rs.getString("Reference_No_2");
                rb.Reference_No_3= rs.getString("Reference_No_3");
                rb.Book_Name_1= rs.getString("Book_Name_1");
                rb.Book_Name_2= rs.getString("Book_Name_2");
                rb.Book_Name_3= rs.getString("Book_Name_3");
                rb.Book_Language_1= rs.getString("Book_Language_1");
                rb.Book_Language_2= rs.getString("Book_Language_2");
                rb.Book_Language_3= rs.getString("Book_Language_3");
                rb.I_B_Quantity_1=rs.getString("I_B_Quantity_1");
                rb.I_B_Quantity_2=rs.getString("I_B_Quantity_2");
                rb.I_B_Quantity_3=rs.getString("I_B_Quantity_3");
                rb.L_B_Quantity_1=rs.getString("l_B_Quantity_1");
                rb.L_B_Quantity_2=rs.getString("L_B_Quantity_2");
                rb.L_B_Quantity_3=rs.getString("l_B_Quantity_3");
                rb.R_B_Quantity_1=rs.getString("R_B_Quantity_1");
                rb.R_B_Quantity_2=rs.getString("R_B_Quantity_2");
                rb.R_B_Quantity_3=rs.getString("R_B_Quantity_3");
                rb.T_B_Quantity_1=rs.getString("T_B_Quantity_1");
                rb.T_B_Quantity_2=rs.getString("T_B_Quantity_2");
                rb.T_B_Quantity_3=rs.getString("T_B_Quantity_3");
                rb.Issue_Date= rs.getString("Issue_Date");
                rb.Return_Date= rs.getString("Return_Date");
                rb.C_Return_Date= rs.getString("C_Return_Date");
                rb.Over_Date=rs.getString("Over_date");
                rb.Fine_Charge=rs.getString("Fine_Charge");
                rb.Fine_Amount=rs.getString("Fine_Amount");
                rb.S_Id= rs.getInt("S_Id");
                rb.F_Id= rs.getInt("F_Id");
                rb.Student_Name=rs.getString("Student_Name");
                rb.Faculty_Name=rs.getString("Faculty_Name");
                rb.Contact_No=rs.getString("Contact_No");
                rb.Department=rs.getString("Department");
                us.add(rb);
            }
            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();

        } finally {
            //finally block used to close resources
            try {
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException se2) {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException se) {
                se.printStackTrace();
            }
        }
        return us;
    }
     
       public static List<ReturBook> getAllReturBookById(ReturBook reb) {
        Connection conn = null;
        java.sql.Statement stmt = null;
        List<ReturBook> us = new ArrayList<ReturBook>();
        try {
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, USER, pass);
            stmt = conn.createStatement();
            String sql;

            sql =  "Select * from return_book where Return_Book_Id=('"+reb.Return_Book_Id+"')";
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) 
            {
           // DBConnection db = new DBConnection();
    ReturBook rb= new ReturBook();

                rb.Return_Book_Id=rs.getInt("Return_Book_Id");
                rb.Issue_Book_Id=rs.getInt("Issue_Book_Id");
                rb.Book_Id_1=rs.getInt("Book_Id_1");
                rb.Book_Id_2=rs.getInt("Book_Id_2");
                rb.Book_Id_3=rs.getInt("Book_Id_3");
                rb.Reference_No_1= rs.getString("Reference_No_1");
                rb.Reference_No_2= rs.getString("Reference_No_2");
                rb.Reference_No_3= rs.getString("Reference_No_3");
                rb.Book_Name_1= rs.getString("Book_Name_1");
                rb.Book_Name_2= rs.getString("Book_Name_2");
                rb.Book_Name_3= rs.getString("Book_Name_3");
                rb.Book_Language_1= rs.getString("Book_Language_1");
                rb.Book_Language_2= rs.getString("Book_Language_2");
                rb.Book_Language_3= rs.getString("Book_Language_3");
                rb.I_B_Quantity_1=rs.getString("I_B_Quantity_1");
                rb.I_B_Quantity_2=rs.getString("I_B_Quantity_2");
                rb.I_B_Quantity_3=rs.getString("I_B_Quantity_3");
                rb.L_B_Quantity_1=rs.getString("l_B_Quantity_1");
                rb.L_B_Quantity_2=rs.getString("L_B_Quantity_2");
                rb.L_B_Quantity_3=rs.getString("l_B_Quantity_3");
                rb.R_B_Quantity_1=rs.getString("R_B_Quantity_1");
                rb.R_B_Quantity_2=rs.getString("R_B_Quantity_2");
                rb.R_B_Quantity_3=rs.getString("R_B_Quantity_3");
                rb.T_B_Quantity_1=rs.getString("T_B_Quantity_1");
                rb.T_B_Quantity_2=rs.getString("T_B_Quantity_2");
                rb.T_B_Quantity_3=rs.getString("T_B_Quantity_3");
                rb.Issue_Date= rs.getString("Issue_Date");
                rb.Return_Date= rs.getString("Return_Date");
                rb.C_Return_Date= rs.getString("C_Return_Date");
                rb.Over_Date=rs.getString("Over_date");
                rb.Fine_Charge=rs.getString("Fine_Charge");
                rb.Fine_Amount=rs.getString("Fine_Amount");
                rb.S_Id= rs.getInt("S_Id");
                rb.F_Id= rs.getInt("F_Id");
                rb.Student_Name=rs.getString("Student_Name");
                rb.Faculty_Name=rs.getString("Faculty_Name");
                rb.Contact_No=rs.getString("Contact_No");
                rb.Department=rs.getString("Department");
                us.add(rb);
            }
            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException se) {
            //Handle errors for JDBC
            se.printStackTrace();
        } catch (Exception e) {
            //Handle errors for Class.forName
            e.printStackTrace();

        } finally {
            //finally block used to close resources
            try {
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException se2) {
            }// nothing we can do
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException se) {
                se.printStackTrace();
            }
        }
        return us;
    }
    
       
}
    



