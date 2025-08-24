package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class oracleloginapp {

	public static void main(String[] args) {
		Scanner sc=null;
	    Connection con=null;
	     Statement st=null;
	     ResultSet rs=null;
	  try{    
	     //read inputs
		  sc=new Scanner(System.in);
		  String uname=null,password=null;
		  if(sc!=null) {
			  System.out.println("enter username");
			  uname=sc.nextLine();
			  System.out.println("enter password");
			  password=sc.nextLine();
		  }
		  uname="'"+uname+"'";
		  password="'"+password+"'";
	      Class.forName("oracle.jdbc.driver.OracleDriver");
	    //establish the connection
	     con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","Ganesh");
	      //create statement OBJ
	       if(con!=null)
	        st=con.createStatement();
	    //prepare SQL query 
	    // SELECT * FROM USERSLIST WHERE UNAME='GANESH' AND PASSWORD='Ganesh@2004';;
	     String query="SELECT COUNT(*) FROM USERSLIST WHERE UNAME=+"+uname+" AND PASSWORD="+password;
	     System.out.println(query);
	     //send and execute SQL query in DB s/w
	       if(st!=null)
	         rs=st.executeQuery(query);
	     //process the ResultSetobj
	     if(rs!=null){
	    	 rs.next();
	    	 int count=0;
	    	  count=rs.getInt(1);
	    	 if(count==0) {
	    		 System.out.println("invalid creditials");
	    	 }else {
	    		 System.out.println("valid creditials");
	    	 }
	     }//if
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
	       if(rs!=null)
	            rs.close();
	        }
	        catch(SQLException se){
	          se.printStackTrace();
	        }
	        try{
	        if(st!=null)
	            st.close();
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
