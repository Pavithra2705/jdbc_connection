/*package jdbc_challenge;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class jdbc_challenge {
     public static void main(String args[]) {
    	 Scanner sc=new Scanner(System.in);
    	
    	 String url="jdbc:mysql://localhost:3306/vehicle_entity";
    	 String username="root";
    	 String password="root";
    	 try {
    		 Connection conn=DriverManager.getConnection(url,username,password);
    		 System.out.println("connection successfull");
    		 System.out.println("1.insert");
        	 System.out.println("2.get vehicles");
        	 System.out.println("3.get vehicle by id");
        	 System.out.println("4.get vehicles by make");
        	 System.out.println("5.update vehicles");
        	 System.out.println("6.delete vehicles");
        	 System.out.println("0:exit");
        	 System.out.println("enter a choice");
        	 int ch=sc.nextInt();
        	while(ch!=0) {
        		 
        		 switch(ch) {
        		 case 1:
        			 String query="INSERT INTO VEHICLE VALUES (?,?,?,?)";
        			 PreparedStatement ps=conn.prepareStatement(query);
        			 System.out.println("enter id");
        			 int id=sc.nextInt();
        			 System.out.println("enter year");
        			 int year=sc.nextInt();
        			 System.out.println("enter model");
        			 String model=sc.next();
        			 System.out.println("enter make");
        			 String make=sc.next();
        			 ps.setInt(1,id);
        			 ps.setInt(2, year);
        			 ps.setString(3,model);
        			 ps.setString(4, make);
        			 int row=ps.executeUpdate();
     	            System.out.println(row);
     	           ps.close();
     	            break;
     	            
        		 case 2:
        			 Statement st=conn.createStatement();
        			 String query2="SELECT * FROM VEHICLE";
        			 ResultSet rs=st.executeQuery(query2);
        			 while(rs.next()) {
        				 System.out.println("ID:"+rs.getInt(1)+"year:"+rs.getInt(2)+"model:"+rs.getString(3)+"make:"+rs.getString(4));
        			 }
        			 break;
        		 case 3:
        			 String query3="SELECT * FROM VEHICLE WHERE ID=?";
        			 PreparedStatement ps3=conn.prepareStatement(query3);
        			 System.out.println("enter id:");
        			 int id3=sc.nextInt();
        			 ps3.setInt(1, id3);
        			 ResultSet rs3=ps3.executeQuery();
        			 while(rs3.next()) {
        				 System.out.println("ID:"+rs3.getInt(1)+" year:"+rs3.getInt(2)+" model:"+rs3.getString(3)+" make:"+rs3.getString(4));
        			 }
        			 break;
        		 case 4:
        			 String query4="SELECT * FROM VEHICLE WHERE MAKE=?";
        			 PreparedStatement ps4=conn.prepareStatement(query4);
        			 System.out.println("enter make:");
        			 String make4=sc.next();
        			 ps4.setString(1, make4);
        			 ResultSet rs4=ps4.executeQuery();
        			 while(rs4.next()) {
        				 System.out.println("ID:"+rs4.getInt(1)+" year:"+rs4.getInt(2)+" model:"+rs4.getString(3)+" make:"+rs4.getString(4));
        			 }
        			 break;
        		 case 5:
        			 String query5="UPDATE VEHICLE SET PRODYEAR=? WHERE ID=?";
        			 PreparedStatement ps5=conn.prepareStatement(query5);
        			 System.out.println("enter prodyear:");
        			 int pdy5=sc.nextInt();
        			 System.out.println("enter id:");
        			 int id5=sc.nextInt();
                     ps5.setInt(1,pdy5);
        			 ps5.setInt(2,id5);
        			 int row5=ps5.executeUpdate();
      	            System.out.println(row5);
      	           ps5.close();
      	            break;
      	            
        		 case 6:
        			 String query6="DELETE FROM VEHICLE WHERE ID = ?";
        			 PreparedStatement ps6=conn.prepareStatement(query6);
        			 System.out.println("enter id:");
        			 int id6=sc.nextInt();
                     ps6.setInt(1,id6);
        			 int row6=ps6.executeUpdate();
      	            System.out.println(row6);
      	           ps6.close();
      	            break;
        			 
        			 
        			 
        			 
        			 
        			
        			 
        			 
        			 
        			 
        			 
        			 
        			 
        		 
        			 
        		 }
        	System.out.println("enter a choice:");
        	 ch=sc.nextInt();
        	 
    	 }}
    	 catch(SQLException e) {
    		 System.out.println("Connection failed:"+e.getMessage());
    	 }
    	 
    	 
     }
}*/
package jdbc_challenge;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class jdbc_challenge {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/vehicle_entity";
        String username = "root";
        String password = "root";

        try {
            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("Connection Successful");

            int ch = -1;

            while (ch != 0) {

                System.out.println("\n===== VEHICLE MENU =====");
                System.out.println("1. Insert Vehicle");
                System.out.println("2. Get All Vehicles");
                System.out.println("3. Get Vehicle by ID");
                System.out.println("4. Get Vehicles by Make");
                System.out.println("5. Update Vehicle Production Year");
                System.out.println("6. Delete Vehicle");
                System.out.println("0. Exit");
                System.out.print("Enter your choice: ");

                ch = sc.nextInt();

                switch (ch) {

                case 1:

                    String query1 = "INSERT INTO VEHICLE VALUES (?,?,?,?)";

                    PreparedStatement ps1 = conn.prepareStatement(query1);

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Production Year: ");
                    int year = sc.nextInt();

                    System.out.print("Enter Model: ");
                    String model = sc.next();

                    System.out.print("Enter Make: ");
                    String make = sc.next();

                    ps1.setInt(1, id);
                    ps1.setInt(2, year);
                    ps1.setString(3, model);
                    ps1.setString(4, make);

                    int row1 = ps1.executeUpdate();

                    if (row1 > 0)
                        System.out.println("Vehicle inserted successfully.");
                    else
                        System.out.println("Insertion failed.");

                    ps1.close();
                    break;

                case 2:

                    String query2 = "SELECT * FROM VEHICLE";

                    Statement st = conn.createStatement();

                    ResultSet rs = st.executeQuery(query2);

                    while (rs.next()) {

                        System.out.println(
                                "ID: " + rs.getInt(1) +
                                "  Year: " + rs.getInt(2) +
                                "  Model: " + rs.getString(3) +
                                "  Make: " + rs.getString(4));
                    }

                    rs.close();
                    st.close();
                    break;

                case 3:

                    String query3 = "SELECT * FROM VEHICLE WHERE ID=?";

                    PreparedStatement ps3 = conn.prepareStatement(query3);

                    System.out.print("Enter ID: ");
                    int id3 = sc.nextInt();

                    ps3.setInt(1, id3);

                    ResultSet rs3 = ps3.executeQuery();

                    if (rs3.next()) {

                        System.out.println(
                                "ID: " + rs3.getInt(1) +
                                "  Year: " + rs3.getInt(2) +
                                "  Model: " + rs3.getString(3) +
                                "  Make: " + rs3.getString(4));
                    } else {
                        System.out.println("Vehicle not found.");
                    }

                    rs3.close();
                    ps3.close();
                    break;

                case 4:

                    String query4 = "SELECT * FROM VEHICLE WHERE MAKE=?";

                    PreparedStatement ps4 = conn.prepareStatement(query4);

                    System.out.print("Enter Make: ");
                    String make4 = sc.next();

                    ps4.setString(1, make4);

                    ResultSet rs4 = ps4.executeQuery();

                    boolean found = false;

                    while (rs4.next()) {

                        found = true;

                        System.out.println(
                                "ID: " + rs4.getInt(1) +
                                "  Year: " + rs4.getInt(2) +
                                "  Model: " + rs4.getString(3) +
                                "  Make: " + rs4.getString(4));
                    }

                    if (!found)
                        System.out.println("No vehicles found.");

                    rs4.close();
                    ps4.close();
                    break;

                case 5:

                    String query5 = "UPDATE VEHICLE SET PRODYEAR=? WHERE ID=?";

                    PreparedStatement ps5 = conn.prepareStatement(query5);

                    System.out.print("Enter New Production Year: ");
                    int year5 = sc.nextInt();

                    System.out.print("Enter Vehicle ID: ");
                    int id5 = sc.nextInt();

                    ps5.setInt(1, year5);
                    ps5.setInt(2, id5);

                    int row5 = ps5.executeUpdate();

                    if (row5 > 0)
                        System.out.println("Vehicle updated successfully.");
                    else
                        System.out.println("Vehicle not found.");

                    ps5.close();
                    break;

                case 6:

                    String query6 = "DELETE FROM VEHICLE WHERE ID=?";

                    PreparedStatement ps6 = conn.prepareStatement(query6);

                    System.out.print("Enter Vehicle ID: ");
                    int id6 = sc.nextInt();

                    ps6.setInt(1, id6);

                    int row6 = ps6.executeUpdate();

                    if (row6 > 0)
                        System.out.println("Vehicle deleted successfully.");
                    else
                        System.out.println("Vehicle not found.");

                    ps6.close();
                    break;

                case 0:

                    System.out.println("Exiting...");
                    break;

                default:

                    System.out.println("Invalid Choice.");
                }
            }

            conn.close();
            sc.close();

        } catch (SQLException e) {

            System.out.println("Connection Failed: " + e.getMessage());
        }
    }
}