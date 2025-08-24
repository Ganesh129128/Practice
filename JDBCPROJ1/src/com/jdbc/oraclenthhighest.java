package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class oraclenthhighest {

	public static void main(String[] args) {
		Scanner sc=null;
	    Connection con=null;
	     Statement st=null;
	     ResultSet rs=null;
	  try{    
	     

	      Class.forName("oracle.jdbc.driver.OracleDriver");
	    //establish the connection
	     con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","Ganesh");
	      //create statement OBJ
	       if(con!=null)
	        st=con.createStatement();
	    //prepare SQL query 
	    // select * from emp where ssal=(select max(ssal) from emp);;
	     String query="SELECT * FROM EMP WHERE SSAL=(SELECT MAX(SSAL) FROM EMP)";
	     System.out.println(query);
	     //send and execute SQL query in DB s/w
	       if(st!=null)
	         rs=st.executeQuery(query);
	     //process the ResultSetobj
	     if(rs!=null){
	     if(rs.next()){
	      System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getDouble(3));
	       }//if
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
