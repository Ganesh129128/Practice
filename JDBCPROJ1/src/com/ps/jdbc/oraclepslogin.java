package com.ps.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class oraclepslogin {
	private static final String LOGIN_QUERY="SELECT COUNT(*) FROM USERSLIST WHERE UNAME=? AND PASSWORD=?";

	public static void main(String[] args) {
		Scanner sc=null;
	    Connection con=null;
	     PreparedStatement ps=null;
	     ResultSet rs=null;
	     
	  try{  
		  sc=new Scanner(System.in);
		  String uname=null,password=null;
		  if(sc!=null) {
			  System.out.println("enter username");
			  uname=sc.nextLine();
			  System.out.println("enter password");
			  password=sc.nextLine();
		  }
	      Class.forName("oracle.jdbc.driver.OracleDriver");
	    //establish the connection
	     con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","Ganesh");
	      //create statement OBJ
	       if(con!=null)
	        ps=con.prepareStatement(LOGIN_QUERY);
	       //gather the values as parameter values
	       ps.setString(1, uname);
	       ps.setString(2, password);
	     //send and execute SQL query in DB s/w
	       //send and execute sql query in db s/w
	        if(ps!=null)
	          rs=ps.executeQuery();
	      //process the resultsetobj
	      if(rs!=null){
	      rs.next();
	        int count=rs.getInt(1);
	        if(count==0) {
	        	System.out.println("inavalid creditals");
	        }else {
	        	System.out.println("valid creditials");
	        }
	      }//if
	   }//try
	  catch(SQLException se){//to handle known exception
	    se.printStackTrace();//give detail info about exception
	  }
	  catch(Exception e){//to handle unknown exception
	    e.printStackTrace();
	  }
	  finally{
		  try{
		        if(rs!=null)
		            rs.close();
		        }
		        catch(SQLException se){
		          se.printStackTrace();
		        }
	      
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
