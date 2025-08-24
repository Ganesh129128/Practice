package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class oracle1 {

	public static void main(String[] args) {
		Scanner sc=null;
	     Connection con=null;
	      Statement st=null;
	      ResultSet rs=null;
	   try{    
	      //read inputs from user
	     sc=new Scanner(System.in);
	    int count=0;
	     String pattern="";
	   if(sc!=null){
	       System.out.println("enter the number of chars:");
	         count=sc.nextInt();
	          if(count<1){
	           System.out.println("chars not found");
	           }
	         char[] nums=new char[count];
	         for(int i=0;i<count;i++){
	           nums[i]='_';  
	         }
	         pattern=new String(nums);
	           pattern="'"+pattern+"'";
	          }
	           
	     //load jdbc driver
	       Class.forName("oracle.jdbc.driver.OracleDriver");
	     //establish the connection
	      con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","Ganesh");
	       //create statement obj
	        if(con!=null)
	         st=con.createStatement();
	     //prepare sql query 
	     // select * from employee where empname like '____';;
	      String query=" select * from employee where empname like"+pattern;
	      System.out.println(query);
	      //send and execute sql query in db s/w
	        if(st!=null)
	          rs=st.executeQuery(query);
	      //process the resultsetobj
	      boolean flag=false;
	      if(rs!=null){
	      while(rs.next()!=false){
	        flag=true;
	        System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3));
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
	 
