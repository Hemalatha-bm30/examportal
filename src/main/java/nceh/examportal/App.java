package nceh.examportal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.mysql.cj.MysqlConnection;

import nceh.utilities.MySqlConnection;

public class App implements stdResult
{
	Scanner sc=new Scanner(System.in);
    public static void main( String[] args ) throws ClassNotFoundException, SQLException
    {
      String url="jdbc:mysql://localhost:3306/nceh";
      String user="root";
      String password="root";
      Class.forName("com.mysql.cj.jdbc.Driver");
      
      Connection con=DriverManager.getConnection(url,user,password);
      System.out.println("Connected");
      
      App ap=new App();
      
      ap.add();
      ap.addExamDetails();
      ap.delete();
      ap.result();
      ap.update();
      ap.dsp();
     
      
          
    }
	@Override
	public void add() throws ClassNotFoundException, SQLException {

		Connection con=MySqlConnection.getConnection();
		String sqlinsert="insert into student values(?,?,?)";
		for (int i=1;i<=2;i++) {
			System.out.println("Enter the Student details:");	
			System.out.println("Enter the Student usn:");
			String usn=sc.next();
			System.out.println("Enter the studet name:");
			String name=sc.next();
			System.out.println("Enter the studet branch:");
			String branch=sc.next();

			PreparedStatement st=con.prepareStatement(sqlinsert);
			st.setString(1, usn);
			st.setString(2, name);
			st.setString(3,branch);
			st.executeUpdate();

		}

		
	}
	
	
	
	@Override
	public void addExamDetails() throws ClassNotFoundException, SQLException {
		Connection con=MySqlConnection.getConnection();

		String sqlinsert1="insert into exam values(?,?,?,?,?,?)";
		for (int i=1;i<=2;i++) {
			System.out.println("Enter the exam details:");
			System.out.println("Enter the studet examid:");
			int examId=sc.nextInt();
			System.out.println("Enter the student usn:");
			String usn1=sc.next();
			System.out.println("Enter the marks of java:");
			int java=sc.nextInt();
			System.out.println("Enter the marks of python:");
			int python=sc.nextInt();
			System.out.println("Enter the marks of c:");
			int c=sc.nextInt();
			int total = java+python+c;
			

			PreparedStatement st1=con.prepareStatement(sqlinsert1);
			st1.setInt(1,examId);
			st1.setString(2,usn1);
			st1.setInt(3,java);
			st1.setInt(4,python);
			st1.setInt(5,c);
			st1.setInt(6, total);
			st1.executeUpdate();

		}
	}
		

	@Override
	public void delete() throws ClassNotFoundException, SQLException {
	String deleteq="delete from student where usn=?";
	Connection con=MySqlConnection.getConnection();
	PreparedStatement stdelete=con.prepareStatement(deleteq);
	System.out.println("Enter the usn: ");
	String susn=sc.next();
	stdelete.setString(1,susn) ;
	stdelete.executeUpdate();
	System.out.println("Student Record is deleted");
		
	}
	@Override
	public void result() throws ClassNotFoundException, SQLException {
		String select="select * from exam where usn=?";
		Connection con=MySqlConnection.getConnection();
		PreparedStatement stdselect=con.prepareStatement(select);
		System.out.println("Enter the usn ");
		String susn=sc.next();
		stdselect.setString(1,susn) ;
	ResultSet res=	stdselect.executeQuery();
	while(res.next())
	{
		String stdusn=res.getString(1);
		String stdname=res.getString(2);
  		String stdbranch=res.getString(3);
  		System.out.println(stdusn+ " "+ stdname +" "+ stdbranch);
		
	}
	}
	@Override
	public void update() throws ClassNotFoundException, SQLException {
		
		String update="update exam set usn=?, python=?, java=?, c=?, total=? where examid=?";
		try{
			Connection con=MySqlConnection.getConnection();
		PreparedStatement stdupdate=con.prepareStatement(update);
		
		System.out.println("Enter the id ");
		int examid=sc.nextInt();
		System.out.println("Enter the usn ");
		String usn=sc.next();
		System.out.println("Enter the python ");
		int python=sc.nextInt();
		System.out.println("Enter the java ");
		int java=sc.nextInt();
		System.out.println("Enter the c ");
		int c=sc.nextInt();
		int total = java+python+c;
		
		
		stdupdate.setInt(1, examid);
		stdupdate.setString(2, usn);
		stdupdate.setInt(3,python) ;
		stdupdate.setInt(4,java) ;
		stdupdate.setInt(5,c) ;
		stdupdate.setInt(6, total);
		
		
		int rowsAffected = stdupdate.executeUpdate();
		
		System.out.println("Student Record is updated");
		}
		catch(SQLException e) {
			System.out.println("error:"+e.getMessage());
		}
		
	}
	@Override
	public void dsp() throws ClassNotFoundException, SQLException {
		String display="select * from exam";
		try{
			Connection con=MySqlConnection.getConnection();
		
		PreparedStatement stddisplay=con.prepareStatement(display);
		ResultSet res=	stddisplay.executeQuery();
		while(res.next())
		{
			int id=res.getInt(1);
			String stdusn=res.getString(2);
			int python=res.getInt(3);
	  		int java=res.getInt(4);
	  		int c=res.getInt(5);
	  		int total=res.getInt(6);
	  		System.out.println(id+" "+stdusn+" "+python+ " "+java+" "+c+" "+ total);
			
		}
		System.out.println("Thank you");
		}
		catch(SQLException e) {
			System.out.println("error:"+e.getMessage());
		}
		
	}

	
}
