/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.motorph;

/**
 *
 * @author Fran
 */
public class MotorPH {

    public static void main(String[] args) {
        // 1. CAPTURING STATIC DATA (Manuel Garcia - Row 1 of CSV)
        Employee emp1 = new Employee("10001", "Garcia", "Manuel III", "10/11/1983", "44-4506057-3", 90000.00);
        
        emp1.lastName = "Garcia";
        emp1.firstName = "Manuel III";
        emp1.employeeId = "10001";
        emp1.sssNo = "44-4506057-3";
        emp1.tinNo = "442-605-657-000";
        emp1.philhealthNo = "820126853951";
        emp1.pagibigNo = "691295330870";
        emp1.status = "Regular";
        emp1.position = "Chief Executive Officer";
       
        // 3. DISPLAYING THE INFORMATION (Task #6 Reflection)
        System.out.println("==================================================");
        System.out.println("            MOTORPH EMPLOYEE LOGIN          ");
        System.out.println("==================================================");
        System.out.println("NAME         : " + emp1.lastName + ", " + emp1.firstName);
        System.out.println("ID NUMBER    : " + emp1.employeeId);
        System.out.println("POSITION     : " + emp1.position + " (" + emp1.status + ")");
        System.out.println("--------------------------------------------------");
        System.out.println("GOVERNMENT IDENTIFICATION:");
        System.out.println(" SSS #       : " + emp1.sssNo);
        System.out.println(" TIN #       : " + emp1.tinNo);
        System.out.println(" PhilHealth  : " + emp1.philhealthNo);
        System.out.println(" Pag-IBIG    : " + emp1.pagibigNo);
        System.out.println("==================================================");
  
        // 1. Load Employee (Static Data)
        Employee emp = new Employee("10001", "Garcia", "Manuel III", "10/11/1983", "44-4506057-3", 90000.00);

        // 2. Load Attendance (Logic Input: 8:00 AM to 5:00 PM)
        // 17.0 is 5 PM in military time
        AttendanceRecord record = new AttendanceRecord(8.0, 17.0, 1.0);
        
        // 3. Perform the calculation
        record.calculateTotalHours();

        // 4. Display the result with clear labels (Step 2.4)
        System.out.println("========================================");
        System.out.println("         MOTORPH ATTENDANCE LOG         ");
        System.out.println("========================================");
        System.out.println("Employee Name     : " + emp.firstName + " " + emp.lastName);
        System.out.println("Time In           : " + record.timeIn + "0 AM");
        System.out.println("Time Out          : " + (record.timeOut - 12) + "0 PM");
        System.out.println("Break Time        : " + record.breakTime + " hour");
        System.out.println("----------------------------------------");
        System.out.println("TOTAL HOURS WORKED: " + record.totalHours + " hours");
        System.out.println("----------------------------------------");

        // 5. Test and Verify (Step 3.3)
        if (record.totalHours == 8.0) {
            System.out.println("Test passed: Computation is correct");
        } else {
            System.out.println("Test failed: Check arithmetic logic");
        }
        System.out.println("========================================");
    }
}
    
    
 

    class Employee {

        String employeeId;
        String firstName;
        String lastName;
        String sssNo;
        String tinNo;
        String philhealthNo;
        String pagibigNo;
        String status;
        String position;

        public Employee(String string, String garcia, String manuel_III, String string1, String string2, double par) {

       
       
        }
    }

