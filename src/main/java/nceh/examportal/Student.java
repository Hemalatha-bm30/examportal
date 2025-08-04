package nceh.examportal;

import java.net.ConnectException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import nceh.utilities.MySqlConnection;

public class Student {
	Scanner sc = new Scanner(System.in);
	
	void addStudent() throws ClassNotFoundException, SQLException

	{

		Connection con=MySqlConnection.getConnection();
		String sqlinsert="insert into student values(?,?,?)";
		for (int i=0;i<=2;i++) {
			System.out.println("Enter the Student details:");	
			System.out.println("Enter the Student usn:");
			String usn=sc.next();
			System.out.println("Enter the studet name:");
			String name=sc.next();
			System.out.println("Enter the studet branch:/n");
			String branch=sc.next();

			PreparedStatement st=con.prepareStatement(sqlinsert);
			st.setString(1, usn);
			st.setString(2, name);
			st.setString(3,branch);
			st.executeUpdate();

		}

	}

	void addExamDetails() throws ClassNotFoundException, SQLException

	{

		Connection con=MySqlConnection.getConnection();

		String sqlinsert1="insert into exam values(?,?,?,?,?)";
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
			int total = java+python;
			System.out.println("total marks of student:"+total);

			PreparedStatement st1=con.prepareStatement(sqlinsert1);
			st1.setInt(1,examId);
			st1.setString(2,usn1);
			st1.setInt(3,java);
			st1.setInt(4,python);
			st1.setInt(5,c);
			st1.executeUpdate();

		}

	}

	void getResult() throws ClassNotFoundException, SQLException

	{

		Connection con=MySqlConnection.getConnection();

		String sql="select* from exam where usn=?";
		System.out.println("Enter the student usn:");
		String usn=sc.next();
		PreparedStatement st=con.prepareStatement(sql);
		st.setString(1, usn);
		ResultSet res=st.executeQuery();
		while(res.next()) {
			int examId=res.getInt(1);
			String name=res.getString(2);
			int java=res.getInt(3);
			int python=res.getInt(4);
			int total=java+python;
			System.out.println("Exam Id:"+examId+"\n"+"USN:"+usn  +"\n"+"JAVA:"+java  +"\n"+"PYTHON:"+python +"" +"\n"+"Total:"  );
		}
	}
}
