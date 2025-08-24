package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class oracledynamiquery {

	public static void main(String[] args) {
		Scanner sc=null;
		String query=null;
		Connection con=null;
		Statement st=null;
		ResultSet rs=null;
		try {
			//read inputs
			sc=new Scanner(System.in);
		if(sc!=null) {
			System.out.println("enter select or non-select sql query");
            query=sc.nextLine();			
		}//if
		Class.forName("oracle.jdbc.driver.OracleDriver");
	    //establish the connection
	     con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","Ganesh");
	      //create statement OBJ
	       if(con!=null)
	        st=con.createStatement();
	     //send and execute sql query
	       if(st!=null){
	    	   boolean flag=st.execute(query);
	    	   if(flag) {
	    		   System.out.println("select sql query executed ");
	    	   //get resultset obj
	    		 rs=st.getResultSet();
	    		 if(rs!=null) {
	    			 while(rs.next()) {
	    				System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getDouble(3));
	    			 }//while
	    		 }//if
	    	   }//if
	       else {
	    	   System.out.println("non select sql query is executes");
	    	   int count=st.getUpdateCount();
	    	   System.out.println(count+"no of records are executed");
	       }//else
		
	       }//if
		}//try
		catch(SQLException se) {
			if(se.getErrorCode()==1) {
				System.err.println("duplicates and empty values not inserted");
			}else if(se.getErrorCode()==12899) {
				System.err.println("given value is larger than col size");
			}else if(se.getErrorCode()>=900&& se.getErrorCode()<=100) {
				System.err.println("query syntax problem");
			}else {
				System.err.println("unknown problem");
				se.printStackTrace();
			}//else
		}//catch
		 catch(ClassNotFoundException ce){//to handle known exception
			    ce.printStackTrace();
			  }
			  catch(Exception e){//to handle unknown exception
			    e.printStackTrace();
			  }
		finally
		//close jdbc obj
		{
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

