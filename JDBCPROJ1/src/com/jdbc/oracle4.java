package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class oracle4 {

	public static void main(String[] args) {
		Scanner sc=null;
	    Connection con=null;
	     Statement st=null;
	     int count=0;
	  try{    
		  double avg1=0.0,avg2=0.0;
		  sc=new Scanner(System.in);
		 if(sc!=null) {
		System.out.println("enter avg1");
	       avg1=sc.nextDouble();
	        System.out.println("enter avg2");
	        avg2=sc.nextDouble();
		  }
	      Class.forName("oracle.jdbc.driver.OracleDriver");
	    //establish the connection
	     con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","Ganesh");
	      //create statement OBJ
	       if(con!=null)
	        st=con.createStatement();
	    //prepare SQL query 
	    // DELETE FROM STUDENT WHERE AVG<=70 AND AVG>=30;
	     String query="DELETE FROM STUDENT WHERE AVG<="+avg1+" AND AVG>="+avg2;
	     System.out.println(query);
	     //send and execute SQL query in DB s/w
	       if(st!=null)
	         count=st.executeUpdate(query);
	        if(count==0) {
	        	System.out.println("records not found to delete");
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

