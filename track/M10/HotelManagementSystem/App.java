package com.kodnest.HotelManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class App 
{
    public static void main( String[] args )
    {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        Statement stmt = null;
        Scanner sc = new Scanner(System.in);
        String dpath = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/hotel_db? user = root & password = Lahari@123";
        String sql ="";
        
        try {
        	Class.forName(dpath);
        	con = DriverManager.getConnection(url);
        	
        	System.out.println("===== HOTEL MANAGEMENT SYSTEM =====");
            
        	whileloop: while(true) {
        	  	System.out.println("1. Add Booking ");
            	System.out.println("2. View All Bookings ");
            	System.out.println("3. Search Booking ");
            	System.out.println("4. Update Booking ");
            	System.out.println("5. Delete Booking ");
            	System.out.println("6. Exit ");
            	
            	System.out.println("Enter your Choice: ");
            	int choice = sc.nextInt();
            	
            	switch(choice) {
            		case 1: {
            			     // Add Booking
            			     sql = "Insert into bookings(customer_name,room_number, room_type,number_of_days,total_amount) values(?,?,?,?,?)";
            			     ps = con.prepareStatement(sql);
            			     System.out.println("How many bookings do you want to add?: ");
            			     int count = sc.nextInt();
            			     for(int i=1;i<=count;i++) {
            			    	 
            			    	 sc.nextLine();
            			    	 System.out.println("Enter Customer " + i + " Name: ");	
                			     String name = sc.nextLine();
                			     System.out.println("Enter Room Number: ");
                			     int number = sc.nextInt();
                			     sc.nextLine();
                			     
                			     System.out.println("Enter Room Type: ");
                			     String roomType = sc.nextLine();
                			     
                			     System.out.println("Enter Number of Days: ");
                			     int noOfDays = sc.nextInt();
                			     
                			     System.out.println("Enter Total Amount : ");
                			     double totalAmount= sc.nextDouble();
                			     
                			     ps.setString(1, name);
                			     ps.setInt(2, number);
                			     ps.setString(3, roomType);
                			     ps.setInt(4,noOfDays);
                			     ps.setDouble(5, totalAmount);
                			     
                			     ps.addBatch();
                			     System.out.println();
                			     
            			     }
            			     
            			     int[] result = ps.executeBatch();
            			     ps.close();
            			     ps = null;
            			     System.out.println(result.length + " Bookings Added Successfully!");
            			     System.out.println();
            			     break;
            			     
            		}
            		case 2: {
            			      // View All Bookings
            			      sql = "select * from Bookings";
            			      stmt = con.createStatement();
            			      rs  = stmt.executeQuery(sql);
            			      System.out.println("Customer Booking Records: ");
            			      while(rs.next()) {
            			    	  System.out.println(rs.getInt(1)+" "+ rs.getString(2)+" "
            			                             +rs.getInt(3)+" "+rs.getString(4)+" "
            			    			             +rs.getInt(5)+" "+rs.getDouble(6));
            			      }
            			      System.out.println();
                              break;
          
            		}
            		case 3: {
            			      // Search Booking
            			      sql = "select * from Bookings where booking_id = ?";
            			      ps = con.prepareStatement(sql);
            			      System.out.println("Enter Booking Id to Search: ");
            			      int bid = sc.nextInt();
            			      ps.setInt(1, bid);
            			      rs =  ps.executeQuery();
            			      if(rs.next()) {
            			    	    System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "
            			    	            +rs.getInt(3)+" "+rs.getString(4)+" "
            			    	            +rs.getInt(5)+" "+rs.getDouble(6));
            			    	}
            			    	else {
            			    	    System.out.println("Booking Not Found!");
            			    	}
            			      System.out.println();
            			      ps.close();
             			      ps = null;
                              break;
            			      
            		}
            		case 4:{
            			    // Update Booking
            			     sql = "update bookings set customer_name = ? , room_number = ? , room_type = ? , number_of_days = ?, total_amount = ? where booking_id = ?";
            			     ps = con.prepareStatement(sql);
            			     System.out.println("Enter Booking Id to Update: ");
            			     int id = sc.nextInt();
            			     sc.nextLine();
            			     System.out.println("Enter Customer Name: ");
            			     String name = sc.nextLine();
            			     System.out.println("Enter Room Number: ");
            			     int number = sc.nextInt();
            			     sc.nextLine();
            			     System.out.println("Enter Room Type: ");
            			     String type = sc.nextLine();
            			     System.out.println("Enter Number of Days : ");
            			     int days = sc.nextInt();
            			     System.out.println("Enter Total Amount: ");
            			     double amount  = sc.nextDouble();
            			     
            			     ps.setString(1, name);
            			     ps.setInt(2, number);
            			     ps.setString(3, type);
            			     ps.setInt(4, days);
            			     ps.setDouble(5, amount);
            			     ps.setInt(6,id);
            			     
            			     int nora = ps.executeUpdate();
            			     if(nora > 0) {
            			    	    System.out.println(id + " Updated Successfully!");
            			    	}
            			    	else {
            			    	    System.out.println("Booking ID Not Found!");
            			    	}
            			     
            			     System.out.println();
            			     ps.close();
            			     ps = null;
            			     
            			     break;
            			     
            		}
            		case 5: {
            			     // Delete Booking
            			     sql = "delete from bookings where booking_id = ? ";
            			     ps = con.prepareStatement(sql);
            			     System.out.println("Enter Booking Id to Delete: ");
            			     int id = sc.nextInt();
            			     ps.setInt(1, id);
            			     int rows = ps.executeUpdate();

            			     if(rows > 0) {
            			         System.out.println(id + " Deleted Successfully!");
            			     }
            			     else {
            			         System.out.println("Booking ID Not Found!");
            			     }
            			     System.out.println();
            			     ps.close();
            			     ps = null;
            			     break;
            			     
            		}
            		case 6: {
            				   // Exit 
            			       System.out.println("Exit Succesfull.....");
            			       break whileloop;
            		}
            		
            		default : System.out.println("Invalid Operation: ");
            			    
            	}
        	}
        	
        	
        	
        }catch(Exception e) {
        	e.printStackTrace();
        }
        finally {
			try {
				if(rs != null) rs.close();
		        if(ps != null) ps.close();
		        if(stmt != null) stmt.close();
		        if(con != null) con.close();
		        if(sc != null) sc.close();
				
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
       
    }
}
