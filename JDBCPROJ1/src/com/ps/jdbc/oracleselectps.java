package com.ps.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class oracleselectps {
	private static final String SELECT_QUERY="SELECT * FROM STUDENT";

	public static void main(String[] args) {
		//Scanner sc=null;
	     Connection con=null;
	     PreparedStatement ps=null;
	      ResultSet rs=null;
	   try{    
	     //load jdbc driver
	       Class.forName("oracle.jdbc.driver.OracleDriver");
	     //establish the connection
	      con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","JDBC","Ganesh");
	       //create statement obj
	        if(con!=null)
	        ps=con.prepareStatement(SELECT_QUERY);
	      //send and execute sql query in db s/w
	        if(ps!=null)
	          rs=ps.executeQuery();
	      //process the resultsetobj
	      boolean flag=false;
	      if(rs!=null){
	      while(rs.next()!=false){
	        flag=true;
	        System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getFloat(4));
	       }
	       if(!flag)
	          System.out.println("No records found");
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
//	         try{
//	         if(sc!=null)
//	             sc.close();
//	         }
//	         catch(Exception s){
//	           s.printStackTrace();
//	         }
	}//finally

	}

}
