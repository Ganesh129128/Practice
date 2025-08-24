package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class oracleinsert {

	public static void main(String[] args) {
		Scanner sc=null;
	    Connection con=null;
	     Statement st=null;
	     int count=0;
	  try{ int sno=0;  
		  String sname=null;
		  double ssal=0.0;
		  sc=new Scanner(System.in);
		 if(sc!=null) {
			 System.out.println("enter sno");
		       sno=sc.nextInt();
		     System.out.println("enter sname");
	          sname=sc.next();
	        System.out.println("enter salary");
	        ssal=sc.nextDouble();
		  }
		  sname="'"+sname+"'";
	      Class.forName("oracle.jdbc.driver.OracleDriver");
	    //establish the connection
	     con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","Ganesh");
	      //create statement OBJ
	       if(con!=null)
	        st=con.createStatement();
	    //prepare SQL query 
	    //  INSERT INTO EMP VALUES(104,'shekhar',40000.00);
	     String query="INSERT INTO EMP VALUES"+"("+sno+","+sname+","+ssal+")";
	     System.out.println(query);
	     //send and execute SQL query in DB s/w
	       if(st!=null)
	         count=st.executeUpdate(query);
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

