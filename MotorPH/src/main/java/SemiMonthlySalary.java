/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Fran
 */
public class SemiMonthlySalary {

    /**
     *
     * @param args
     */
    public static void main(String[] args)
    {
        String employeeName = "Manuel Garcia III";
        double hourlyRate = 535.71; // Manuel's approximate hourly rate (90k monthly)
        double totalHoursWorked = 80.0; // Example: 80 hours for a 2-week cutoff
        double semiMonthlySalary;

       
        // Check if hours worked is invalid (zero or negative)
        if (totalHoursWorked <= 0) {
            System.out.println("Error: Invalid hours worked (" + totalHoursWorked + "). Salary cannot be computed.");
            semiMonthlySalary = 0;
        } else {
         
            // Formula: Hours Worked * Hourly Rate
            semiMonthlySalary = totalHoursWorked * hourlyRate;

         
            System.out.println("========================================");
            System.out.println("     MOTORPH SEMI-MONTHLY PAYROLL       ");
            System.out.println("========================================");
            System.out.println("Employee Name        : " + employeeName);
            System.out.println("Hourly Rate          : PHP " + hourlyRate);
            System.out.println("Total Hours Worked   : " + totalHoursWorked);
            System.out.println("----------------------------------------");
            System.out.println("GROSS SEMI-MONTHLY PAY: PHP " + semiMonthlySalary);
            System.out.println("========================================");
            
            // Verification Message
            System.out.println("Log: Calculation completed successfully.");
    
        }
    }

} 
