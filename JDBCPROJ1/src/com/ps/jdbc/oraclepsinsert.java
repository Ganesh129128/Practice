package com.ps.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class oraclepsinsert {
	private static final String INSERT_STUDENT_QUERY="INSERT INTO STUDENT VALUES(?,?,?,?)";

	public static void main(String[] args) {
		Scanner sc=null;
		Connection con=null;
		PreparedStatement ps=null;
		 int count=0;
		try {
			//read inputs
			sc=new Scanner(System.in);
			if(sc!=null) {
	
				System.out.println("enter students count");
			    count=sc.nextInt();	
			}
			//register jdbc driver class
			//Class.forName("oracle.jdbc.driver.OracleDriver");
			//establish the counnection
			con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","JDBC","Ganesh");
			//crate preparedStatement object pre compiled sql query
			if(con!=null)
				ps=con.prepareStatement(INSERT_STUDENT_QUERY);
			//gather student details from enduser
			for(int i=1;i<=count;i++) {
				//read each student details
				System.out.println("enter"+i+" student details");
				System.out.println("eneter number");
				int sno=sc.nextInt();
				System.out.println("eneter sname");
			    String sname=sc.next();
				System.out.println("eneter sadd");
				String sadd=sc.next();
				System.out.println("eneter avg");
				float avg=sc.nextFloat();	
				//set each student values to query parameters
				ps.setInt(1, sno);
				ps.setString(2, sname);
				ps.setString(3, sadd);
				ps.setFloat(4, avg);
				int result=ps.executeUpdate();
				if(result==0) {
					System.out.println(i+"student record not inserted");
				}else {
					System.out.println(i+"student record is inserted");
				}
			}

		}//try
		 catch(SQLException se){//to handle known exception
			    se.printStackTrace();//give detail info about exception
			  }
			  catch(Exception e){//to handle unknown exception
			    e.printStackTrace();
			  }
			  finally{
			        try{
			        if(ps!=null)
			            ps.close();
			        }
			        catch(SQLException se){
			          se.printStackTrace();
			        }
			        try{
			        if(con!=null)
			            con.close();
			        }
			        catch(SQLException se){
			          se.printStackTrace();
			        }
			        try{
			        if(sc!=null)
			            sc.close();
			        }
			        catch(Exception s){
			          s.printStackTrace();
			        }
			}//finally

}
}
