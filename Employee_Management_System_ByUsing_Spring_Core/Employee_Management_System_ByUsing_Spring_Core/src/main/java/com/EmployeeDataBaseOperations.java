package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class EmployeeDataBaseOperations {

    @Autowired
    DatabaseConnections databaseConnections;
    
    @Autowired
    @Qualifier("scannerBean1")
    Scanner sc;

    public void insertEmployeeDetails() {
        try {
            Connection con = databaseConnections.mysqlDbConnection();
            System.out.println("Connection Established");

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Name:");
            String name = sc.nextLine();

            System.out.println("Enter Salary:");
            double salary = sc.nextDouble();

            System.out.println("Enter Dept No:");
            int deptno = sc.nextInt();

            String query = "INSERT INTO emp(id,name,salary,deptno) VALUES (?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setDouble(3, salary);
            ps.setInt(4, deptno);
            int res = ps.executeUpdate();
            System.out.println("Data insertion is "+((res!=0)?"successful":"failed")+" !!");

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        
    }
    
    public void getAllEmployees() {
        try {
            Connection con = databaseConnections.mysqlDbConnection();
            System.out.println("Connection Established");

            String query = "SELECT * FROM emp";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            
            System.out.println("\n=== All Employee Details ===");
            System.out.println("ID\tName\tSalary\tDept No");
            System.out.println("-------------------------------");            
            boolean hr = false;
            while (rs.next()) {
                hr= true;
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double salary = rs.getDouble("salary");
                int deptno = rs.getInt("deptno");   
                System.out.println(id+"\t"+name+"\t"+salary+"\t"+deptno);
            }
            if (!hr) 
                System.out.println("No employee records found !!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void getEmployeeById() {
        try {
            Connection con = databaseConnections.mysqlDbConnection();
            System.out.println("Connection Established");
            
            System.out.println("Enter Employee ID to search:");
            int searchId = sc.nextInt();
            
            String query = "SELECT * FROM emp WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, searchId);
            
            ResultSet rs = ps.executeQuery();
            
            System.out.println("\n=== Employee Details for ID: " + searchId + " ===");
            System.out.println("ID\tName\tSalary\tDept No");
            System.out.println("-------------------------------");
            if (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double salary = rs.getDouble("salary");
                int deptno = rs.getInt("deptno");
                System.out.println(id+"\t"+name+"\t"+salary+"\t"+deptno);
            } else 
                System.out.println("Employee with ID " + searchId + " not found !!");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void updateSalaryByDeptNo() {
        try {
            Connection con = databaseConnections.mysqlDbConnection();
            System.out.println("Connection Established");
            
            System.out.println("Enter Dept-No. to update salary:");
            int deptno = sc.nextInt();
            
            System.out.println("Enter new salary:");
            double newSalary = sc.nextDouble();
            
            String query = "UPDATE emp SET salary = ? WHERE deptno = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setDouble(1, newSalary);
            ps.setInt(2, deptno);
            
            int res = ps.executeUpdate();
            System.out.println((res!=0) ? ("Salary Update successfull for deptno-"+deptno) : ("Dept-no. Not found or No Employees in that Dept !!"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void deleteEmployeeById() {
        try {
            Connection con = databaseConnections.mysqlDbConnection();
            System.out.println("Connection Established");
            
            System.out.println("Enter Employee ID to delete:");
            int deleteId = sc.nextInt();
            
            // First check if employee exists
            String checkQuery = "SELECT * FROM emp WHERE id = ?";
            PreparedStatement checkPs = con.prepareStatement(checkQuery);
            checkPs.setInt(1, deleteId);
            ResultSet rs = checkPs.executeQuery();
            
            if (rs.next()) {
                System.out.println("Employee found: " + rs.getString("name"));
	            String deleteQuery = "DELETE FROM emp WHERE id = ?";
	            PreparedStatement deletePs = con.prepareStatement(deleteQuery);
	            deletePs.setInt(1, deleteId);
	            
	            int res = deletePs.executeUpdate();
	            System.out.println((res!=0) ? ("Employee with ID " + deleteId + " deleted successfully !!") : ("Deletion failed !!"));	
            } else {
                System.out.println("Employee with ID " + deleteId + " not found.");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}