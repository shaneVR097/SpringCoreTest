package com;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) 
    {
        ApplicationContext context = new AnnotationConfigApplicationContext(DatabaseConnections.class);
        
        EmployeeDataBaseOperations operations = context.getBean(EmployeeDataBaseOperations.class);
        
        Scanner sc = new Scanner(System.in);
        int choice;
        
        do {
            System.out.println("\n=== Employee Database Operations ===");
            System.out.println("1. Insert Employee Details");
            System.out.println("2. Get All Employees");
            System.out.println("3. Get Employee By ID");
            System.out.println("4. Update Salary By Department No");
            System.out.println("5. Delete Employee By ID");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            
            choice = sc.nextInt();
            
            switch(choice) {
                case 1:
                    operations.insertEmployeeDetails();
                    break;
                    
                case 2:
                    operations.getAllEmployees();
                    break;
                    
                case 3:
                    operations.getEmployeeById();
                    break;
                    
                case 4:
                    operations.updateSalaryByDeptNo();
                    break;
                    
                case 5:
                    operations.deleteEmployeeById();
                    break;
                    
                case 6:
                    System.out.println("Exiting application. Goodbye!");
                    break;
                    
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            
        } while(choice != 6);
        
        sc.close();
    }
}