package CRUD;

import java.sql.*;
import java.util.Scanner;

public class emmp_jdbc_app {
    /**
     * @param args
     * @throws SQLException
     */
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://localhost:3306/jdbc";
        String uname = "root";
        String pwd = "Arul@2025";
        Connection con = DriverManager.getConnection(url, uname, pwd);
        
        //input 
        Scanner sc=new Scanner(System.in);
        
        //Test the connection
        if(con != null) {
        	System.out.println("connected sucessfully");
        }
        else {
        	System.out.println("no connetion found");
        	}
        
        
        
        while(true) {
        	System.out.println("1.Add Employee");
        	System.out.println("2.View All Employees");
        	System.out.println("3.Update Employee");
        	System.out.println("4.Delete Employee");
        	System.out.println("5.Exit");
        	
        	System.out.println("Enter Choice : ");
        	int choice =sc.nextInt();
        	
        	switch(choice) {
        	case 1:
        		addEmployee();
        		break;
        		
        	case 2:
        		 viewEmployees();
        		 break;
        		 
        	case 3:
        		updateEmployee();
        		break;
        		
        	case 4:
        		deleteEmployee();
        		break;
        		
        	case 5:
        		System.out.println("Exiting...");
        		System.exit(0);
        		
        	default:
        		System.out.println("Invalid choice...! Please try again");
        		 
        	}
        }
    }

public static void addEmployee() {
	Scanner s=new Scanner(System.in); 

	//
	System.out.println("Enter Name: ");
	String name=s.nextLine();
	
	System.out.println("Enter Department : ");
	String department=s.nextLine();
	
	System.out.println("Enter Salary : ");
	double salary=s.nextDouble();
	
	String sql = "insert into emp(emp_name,department,salary) values(?,?,?)";
	
	
	try {
		String url = "jdbc:mysql://localhost:3306/jdbc";
		String uname = "root";
		String pwd = "Arul@2025";
		
		
		Connection con = DriverManager.getConnection(url, uname, pwd);
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setString(1,name);
		ps.setString(2,department);
		ps.setDouble(3,salary);
		
		
		int rows = ps.executeUpdate();
		if(rows > 0) {
			System.out.println("Employee Added successful");
		} else {
			System.out.println("Failed to add Employee");
		}
		
		con.close();
		
		} catch (SQLException e) {
			e.printStackTrace();
		}
	
	}
	
public static void viewEmployees() {
		try {
			String url = "jdbc:mysql://localhost:3306/jdbc";
			String uname = "root";
			String pwd = "Arul@2025";
			String sql = "select * from emp";

			Connection con = DriverManager.getConnection(url, uname, pwd);
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(sql);
			
			while(rs.next()){
				System.out.println(rs.getInt("emp_id") + " " + rs.getString("emp_name") + " " + rs.getString("department") + " " +rs.getDouble("salary"));
			}
			
			con.close();
		
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}	
	
public static void updateEmployee() {
			try {
				String url = "jdbc:mysql://localhost:3306/jdbc";
				String uname = "root";
				String pwd = "Arul@2025";
				
				Scanner s=new Scanner(System.in); 
								
				System.out.println("Enter Employee ID to update : ");
				int id=s.nextInt();
				
				System.out.println("Enter new Name: ");
				String name=s.next();
				
				System.out.println("Enter new Department : ");
				String department=s.next();
				
				System.out.println("Enter new Salary : ");
				double salary=s.nextDouble();

				
				String sql="update emp set emp_name=?,department=?,salary=? " + "where emp_id=?";
				
				Connection con = DriverManager.getConnection(url, uname, pwd);
				PreparedStatement ps = con.prepareStatement(sql);
				
				ps.setString(1,name);
				ps.setString(2,department);
				ps.setDouble(3,salary);
				ps.setInt(4,id);
				int rows = ps.executeUpdate();
				if (rows>0) {
					System.out.println("Employee updated successfully");
				}else {
					System.out.println("No employee found with the emp_id:"+id);
				}
				
				con.close();
				
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

public static void deleteEmployee() {
	try {
		String url = "jdbc:mysql://localhost:3306/jdbc";
		String uname = "root";
		String pwd = "Arul@2025";
		String sql = "delete from emp where emp_id=? ";
		
		Scanner s=new Scanner(System.in); 
		
		System.out.println("Enter Employee ID to delete : ");
		int id=s.nextInt();

		Connection con = DriverManager.getConnection(url, uname, pwd);
		PreparedStatement ps = con.prepareStatement(sql);
		
		ps.setInt(1,id);
	    int rows = ps.executeUpdate();
	    
	    
		if (rows>0) {
			System.out.println("Employee Deleted successfully");
		}else {
			System.out.println("No employee found with the emp_id:"+id);
		}

		con.close();
	
	} catch (SQLException e) {
		e.printStackTrace();
	}

}


	}
	
	 
	
	
	
	
	
	
	
	
