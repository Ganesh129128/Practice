package com.ps.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class oracleupdateps {
          private static final String UPDATE_QUERY="update student set sname=?,sadd=? where sid=?";
	public static void main(String[] args) {
		Scanner sc=null;
	    Connection con=null;
	     PreparedStatement ps=null;
	     int count=0;
	  try{    
		  String sname=null;
		  String sadd=null;
		  int sno=0;
		  sc=new Scanner(System.in);
		 if(sc!=null) {
			 System.out.println("enter sno");
		       sno=sc.nextInt();
		System.out.println("enter sname");
	       sname=sc.next();
	        System.out.println("enter sadd");
	        sadd=sc.next();
		  }
	      Class.forName("oracle.jdbc.driver.OracleDriver");
	    //establish the connection
	     con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","JDBC","Ganesh");
	      //create statement OBJ
	       if(con!=null)
	        ps=con.prepareStatement(UPDATE_QUERY);
	       //gather the values as parameter values
	       ps.setString(1, sname);
	       ps.setString(2, sadd);
	       ps.setInt(3, sno);
	     //send and execute SQL query in DB s/w
	       if(ps!=null)
	         count=ps.executeUpdate();
	        if(count==0) {
	        	System.out.println("records not found to update");
	        }else {
	        	System.out.println(count+"no of records are affected");
	        }
	    
	   }//try
	  catch(SQLException se){//to handle known exception
	    se.printStackTrace();//give detail info about exception
	  }
	  catch(ClassNotFoundException ce){//to handle known exception
	    ce.printStackTrace();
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
