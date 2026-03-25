/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Fran
 */
public class ComputeDeductions {

    /**
     *
     * @param args
     */
    public static void main(String[] args) {
        
        String employeeName = "Manuel Garcia III";
        double grossSemiMonthlySalary = 45000.00; // Half of 90k

        // Validation: Ensure salary is a positive number (Step 5.2)
        if (grossSemiMonthlySalary <= 0) {
            System.out.println("Error: Gross salary must be a positive value.");
        } else {
            // Step 2: Call the computeNetPay method
            double netPay = computeNetPay(grossSemiMonthlySalary);

            // Step 4: Display results (Step 4.1)
            displayPayrollSummary(employeeName, grossSemiMonthlySalary, netPay);
        }
    }


    // Method to compute SSS deduction
    public static double computeSSS(double gross) {
        return gross * 0.045; // Example: 4.5% SSS rate
    }

    // Method to compute PhilHealth deduction
    public static double computePhilHealth(double gross) {
        return gross * 0.025; // Example: 2.5% PhilHealth rate
    }

    // Method to compute Pag-IBIG deduction
    public static double computePagIbig(double gross) {
        return 100.00; // Fixed Pag-IBIG amount
    }

    // Method to compute Income Tax deduction
    public static double computeIncomeTax(double gross) {
        return gross * 0.15; // Example: 15% Tax rate
    }


    public static double computeNetPay(double gross) {
        // Obtain each deduction using method calls (Requirement 3.3)
        double sss = computeSSS(gross);
        double philhealth = computePhilHealth(gross);
        double pagibig = computePagIbig(gross);
        double tax = computeIncomeTax(gross);

        double totalDeductions = sss + philhealth + pagibig + tax;
        return gross - totalDeductions;
    }

   
    public static void displayPayrollSummary(String name, double gross, double net) {
        // Redoing calculations just for the display breakdown
        double sss = computeSSS(gross);
        double philhealth = computePhilHealth(gross);
        double pagibig = computePagIbig(gross);
        double tax = computeIncomeTax(gross);
        double totalDeductions = sss + philhealth + pagibig + tax;

        System.out.println("========================================");
        System.out.println("       MOTORPH PAYROLL SUMMARY          ");
        System.out.println("========================================");
        System.out.println("Employee Name    : " + name);
        System.out.println("Gross Salary     : PHP " + String.format("%.2f", gross));
        System.out.println("----------------------------------------");
        System.out.println("DEDUCTIONS:");
        System.out.println(" SSS             : PHP " + String.format("%.2f", sss));
        System.out.println(" PhilHealth      : PHP " + String.format("%.2f", philhealth));
        System.out.println(" Pag-IBIG        : PHP " + String.format("%.2f", pagibig));
        System.out.println(" Income Tax      : PHP " + String.format("%.2f", tax));
        System.out.println("----------------------------------------");
        System.out.println("Total Deductions : PHP " + String.format("%.2f", totalDeductions));
        System.out.println("NET PAY          : PHP " + String.format("%.2f", net));
        System.out.println("========================================");
}
} 
