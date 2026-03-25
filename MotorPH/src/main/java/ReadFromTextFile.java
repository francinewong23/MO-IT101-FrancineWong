
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Fran
 */
public class ReadFromTextFile {
    public static void main(String[] args) throws IOException {
        // Path to the input file (Step 2.2)
        String filePath = "employee_data.txt";
        File file = new File(filePath);

        // Step 6.2: Validate if the file exists and is readable
        if (!file.exists() || !file.canRead()) {
            System.out.println("Error: The file 'employee_data.txt' was not found or is not readable.");
            return;
        }

        // Step 3.1: Use BufferedReader to read the file efficiently
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            System.out.println("========================================");
            System.out.println("       MOTORPH AUTOMATED PAYROLL        ");
            System.out.println("========================================");

            while ((line = reader.readLine()) != null) {
                // Step 3.2: Parse name and gross salary (split by comma)
                String[] data = line.split(",");
                if (data.length == 2) {
                    String name = data[0].trim();
                    double gross = Double.parseDouble(data[1].trim());

                    // Step 3.4b: Ensure salary values are positive
                    if (gross > 0) {
                        processEmployee(name, gross);
                    } else {
                        System.out.println("Skipping " + name + ": Invalid salary amount.");
                    }
                }
            }
            System.out.println("========================================");
        } catch (NumberFormatException e) {
            System.out.println("Error processing file: " + e.getMessage());
        }
    }

    // Integrated Payroll Logic from Task 9 (Step 4)
    public static void processEmployee(String name, double gross) {
        double sss = gross * 0.045;
        double philhealth = gross * 0.025;
        double pagibig = 100.00;
        double tax = gross * 0.15;
        double totalDeductions = sss + philhealth + pagibig + tax;
        double netPay = gross - totalDeductions;

        // Step 5: Display Summary for each employee
        System.out.println("Employee: " + name);
        System.out.println(" Gross Salary     : PHP " + String.format("%.2f", gross));
        System.out.println(" Total Deductions : PHP " + String.format("%.2f", totalDeductions));
        System.out.println(" NET PAY          : PHP " + String.format("%.2f", netPay));
        System.out.println("----------------------------------------");
}
}