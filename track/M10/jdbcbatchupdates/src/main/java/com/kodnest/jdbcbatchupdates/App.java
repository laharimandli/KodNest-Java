package com.kodnest.jdbcbatchupdates;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class App 
{
    public static void main( String[] args )
    {
    	Connection con = null;
    	PreparedStatement ps = null;
    	Scanner sc = new Scanner(System.in);
    	String dpath = "com.mysql.cj.jdbc.Driver";
    	String url = "jdbc:mysql://localhost:3306/kodnest? user = root & password = Lahari@123 ";
    	String sql = "Insert into department values(?,?,?,?)";
    	
    	try {
    		Class.forName(dpath);
    		con = DriverManager.getConnection(url);
    		ps = con.prepareStatement(sql);
    		
    		whileLoop : while(true) {
    			System.out.println("Enter 1 to aInsert or 2 to Exit");
    			int choice = sc.nextInt();
    			switch(choice) {
    			case 1: {
    				System.out.println("Enter deptId, deptName, deptLoc, noOfEmployees to Insert: ");
					int id = sc.nextInt();
					String name = sc.next();
					String loc = sc.next();
					int noe = sc.nextInt();
					
					ps.setInt(1, id);
					ps.setString(2, name);
					ps.setString(3, loc);
					ps.setInt(4, noe);
					
					ps.addBatch(); // to add all records to batch
					break;
    			}
    			
    			case 2: {
    				break whileLoop;
    			}
    			
    			default : System.out.println("Invalid Choice....");
    			
    			} // end of swich
    		} // end of while 
    		
    		int res[] = ps.executeBatch(); // return array of Integers 
    		for(int i: res) {
    			System.out.println(i + " row(s) Inserted ");
    		}
    		
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	
    	finally {
    		try {
    			if(con != null) con.close();
    			if(ps != null) ps.close();
    			if(sc != null) sc.close();
    			
    		}catch(Exception e) {
    			e.printStackTrace();
    		}
    	}
    	
        
    }
}
