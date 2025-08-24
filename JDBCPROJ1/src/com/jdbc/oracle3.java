package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class oracle3 {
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
    // select count(*) as count_records from employee;
     String query="select count(*) as count_records from employee";
     System.out.println(query);
     //send and execute SQL query in DB s/w
       if(st!=null)
         rs=st.executeQuery(query);
     //process the ResultSetobj
     if(rs!=null){
     if(rs.next()){
      // System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3));
    	 int count=rs.getInt("count_records");
    	 System.out.println(count);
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

