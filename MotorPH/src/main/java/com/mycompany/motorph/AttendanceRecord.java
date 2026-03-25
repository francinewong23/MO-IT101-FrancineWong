package com.mycompany.motorph;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Fran
 */
public class AttendanceRecord {
    // 1. Appropriate variables and data types (Step 2.1)
    public double timeIn;      // Use double for decimals (e.g., 8.5 for 8:30)
    public double timeOut;
    public double breakTime;   // Fixed value for the hour break
    public double totalHours;  // The calculated result

    // 2. Constructor to initialize the shift
    public AttendanceRecord(double in, double out, double breakHr) {
        this.timeIn = in;
        this.timeOut = out;
        this.breakTime = breakHr;
    }

    // 3. Calculation Method using Arithmetic Operators (Step 2.2)
    public void calculateTotalHours() {
        // Logic: (Out - In) - Break = Total
        // Example: (17.0 - 8.0) - 1.0 = 8.0 hours
        this.totalHours = (timeOut - timeIn) - breakTime;
    }
}
