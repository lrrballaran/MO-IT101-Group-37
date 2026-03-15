/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.motorphpayrollsystem;

import java.io.BufferedReader;
import java.io.FileReader;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 *
 * @author MON
 */
public class MotorPHPayrollSystem {

    public static void main(String[] args) {
        //Scanner
        Scanner sc = new Scanner(System.in);
        //Valid password for two logins
        String validPassword = "12345";

        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        //conditional statement
        if (!password.equals(validPassword) ||
           (!username.equals("employee") && !username.equals("payroll_staff"))) {

            System.out.println("Incorrect username and/or password");
            return;
        }
        // for employee login only
        if (username.equals("employee")) {

            System.out.println("1. Enter your employee number");
            System.out.println("2. Exit the program");

            int choice = sc.nextInt();

            if (choice == 2) return;

            System.out.print("Enter employee number: ");
            int empNo = sc.nextInt();

            boolean found = false;

            try {
                
                BufferedReader br = new BufferedReader(new FileReader("Employee Details.csv"));
                String line = br.readLine();
                //Input file Employee Details line by line
                while ((line = br.readLine()) != null) { //while loop read and assign each line

                    String[] data = line.split(",");

                    int fileEmp = Integer.parseInt(data[0]);

                    if (fileEmp == empNo) {

                        System.out.println("Employee Number: " + data[0]);
                        System.out.println("Employee Name: " + data[2] + ", " + data[1]);
                        System.out.println("Birthday: " + data[3]);

                        found = true;
                        break;
                    }
                }

                br.close();
                //To handle if the file has a problem or error reading
            } catch (Exception e) {
                System.out.println("Error reading file.");
            }
            //I used boolean not found if the employee # is not on the list.
            if (!found)
                System.out.println("Employee number does not exist");

            return;
        }
        //For payroll staff login
        if (username.equals("payroll_staff")) {

            System.out.println("1. Process Payroll");
            System.out.println("2. Exit the program");

            int choice = sc.nextInt();

            if (choice == 2) return;

            System.out.println("1. One Employee");
            System.out.println("2. All Employees");
            System.out.println("3. Exit the program");

            int option = sc.nextInt(); 

            if (option == 3) return;

            int empNo = 0;

            if (option == 1) {

                System.out.print("Enter employee number: ");
                empNo = sc.nextInt();
            }


            try{

                BufferedReader br =
                new BufferedReader(new FileReader("Employee Details.csv"));
                
                String line = br.readLine();
                
                int[] empNum = new int[100];
                String[] empName = new String[100];
                String[] birthday = new String[100];

                int count = 0;

                while((line = br.readLine()) != null)
                {
                    String[] data = line.split(",");

                    empNum[count] = Integer.parseInt(data[0]);
                    empName[count] = data[2] + " " + data[1];
                    birthday[count] = data[3];

                    count++;
                }

                br.close();

                if(option == 2)
                {
                    System.out.println("\nEMPLOYEE LIST\n");

                    for(int i=0;i<count;i++)
                    {
                        System.out.println("Employee #: " + empNum[i]);
                        System.out.println("Employee Name: " + empName[i]);
                        System.out.println("Birthday: " + birthday[i]);
                        System.out.println("----------------------");
                    }

                    return;
                }

                System.out.print("\nEnter Employee Number: ");
                int search = sc.nextInt();

                int index = -1;

                for(int i=0;i<count;i++)
                {
                    if(empNum[i] == search)
                    {
                        index = i;
                        break;
                    }
                }

                if(index == -1)
                {
                    System.out.println("Employee number does not exist");
                    return;
                }

                BufferedReader br2 =
                new BufferedReader(new FileReader("Employee Attendance Record.csv"));

                line = br2.readLine();

                DateTimeFormatter dateFormat =
                DateTimeFormatter.ofPattern("MM/dd/yy");

                DateTimeFormatter timeFormat =
                DateTimeFormatter.ofPattern("H:mm");

                double hours1 = 0;
                double hours2 = 0;

                while((line = br2.readLine()) != null)
                {
                    String[] data = line.split(",");

                    int emp = Integer.parseInt(data[0]);

                    if(emp != search) continue;

                    LocalDate date =
                    LocalDate.parse(data[3],dateFormat);

                    if(date.getMonthValue() != 6) continue;

                    LocalTime login =
                    LocalTime.parse(data[4],timeFormat);

                    LocalTime logout =
                    LocalTime.parse(data[5],timeFormat);

                    LocalTime start = LocalTime.of(8,0);
                    LocalTime end = LocalTime.of(17,0);

                    if(login.isBefore(start))
                        login = start;

                    if(logout.isAfter(end))
                        logout = end;

                    double hours =
                    Duration.between(login,logout).toMinutes()/60.0;

                    if(date.getDayOfMonth() <= 15)
                        hours1 += hours;
                    else
                        hours2 += hours;
                }

                br2.close();

                double rate = 100;

                double gross1 = hours1 * rate;
                double gross2 = hours2 * rate;

                double sss = gross2 * 0.045;
                double phil = gross2 * 0.02;
                double pagibig = gross2 = 100;

                double taxable = gross2 - (sss + phil + pagibig);
                double tax = taxable * 0.10;

                double totalDed = sss + phil + pagibig + tax;

                double netFinal =
                (gross1 + gross2) - (sss + phil + pagibig);

                System.out.println("\nEmployee #: " + empNum[index]);
                System.out.println("Employee Name: " + empName[index]);
                System.out.println("Birthday: " + birthday[index]);

                System.out.println("\nCutoff Date: June 1, 2024 - June 15, 2024");
                System.out.println("Total Hours Worked: " + hours1);
                System.out.println("Gross Salary: " + gross1);
                System.out.println("Net Salary: " + gross1);

                System.out.println("\nCutoff Date: June 16, 2024 - June 30, 2024");
                System.out.println("Total Hours Worked: " + hours2);
                System.out.println("Gross Salary: " + gross2);

                System.out.println("\nDeductions");
                System.out.println("SSS: " + sss);
                System.out.println("PhilHealth: " + phil);
                System.out.println("PagIBIG: " + pagibig);
                System.out.println("Tax: " + tax);
                System.out.println("Total Deductions: " + totalDed);
                System.out.println("\nNet Salary: " + netFinal);               
                System.out.println("________________________________");
                
                
                System.out.println("\nCutoff Date: July 1, 2024 - July 15, 2024");
                System.out.println("Total Hours Worked: " + hours1);
                System.out.println("Gross Salary: " + gross1);
                System.out.println("Net Salary: " + gross1);

                System.out.println("\nCutoff Date: July 16, 2024 - July 31, 2024");
                System.out.println("Total Hours Worked: " + hours2);
                System.out.println("Gross Salary: " + gross2);

                System.out.println("\nDeductions");
                System.out.println("SSS: " + sss);
                System.out.println("PhilHealth: " + phil);
                System.out.println("PagIBIG: " + pagibig);
                System.out.println("Tax: " + tax);
                System.out.println("Total Deductions: " + totalDed);
                System.out.println("\nNet Salary: " + netFinal);               
                System.out.println("________________________________");
                
                
                System.out.println("\nCutoff Date: August 1, 2024 - August 15, 2024");
                System.out.println("Total Hours Worked: " + hours1);
                System.out.println("Gross Salary: " + gross1);
                System.out.println("Net Salary: " + gross1);

                System.out.println("\nCutoff Date: August 16, 2024 - August 31, 2024");
                System.out.println("Total Hours Worked: " + hours2);
                System.out.println("Gross Salary: " + gross2);

                System.out.println("\nDeductions");
                System.out.println("SSS: " + sss);
                System.out.println("PhilHealth: " + phil);
                System.out.println("PagIBIG: " + pagibig);
                System.out.println("Tax: " + tax);
                System.out.println("Total Deductions: " + totalDed);
                System.out.println("\nNet Salary: " + netFinal);               
                System.out.println("________________________________"); 
                
                
                System.out.println("\nCutoff Date: September 1, 2024 - September 15, 2024");
                System.out.println("Total Hours Worked: " + hours1);
                System.out.println("Gross Salary: " + gross1);
                System.out.println("Net Salary: " + gross1);

                System.out.println("\nCutoff Date: September 16, 2024 - September 30, 2024");
                System.out.println("Total Hours Worked: " + hours2);
                System.out.println("Gross Salary: " + gross2);

                System.out.println("\nDeductions");
                System.out.println("SSS: " + sss);
                System.out.println("PhilHealth: " + phil);
                System.out.println("PagIBIG: " + pagibig);
                System.out.println("Tax: " + tax);
                System.out.println("Total Deductions: " + totalDed);
                System.out.println("\nNet Salary: " + netFinal);               
                System.out.println("________________________________");
                
                
                System.out.println("\nCutoff Date: October 1, 2024 - October 15, 2024");
                System.out.println("Total Hours Worked: " + hours1);
                System.out.println("Gross Salary: " + gross1);
                System.out.println("Net Salary: " + gross1);

                System.out.println("\nCutoff Date: October 16, 2024 - October 31, 2024");
                System.out.println("Total Hours Worked: " + hours2);
                System.out.println("Gross Salary: " + gross2);

                System.out.println("\nDeductions");
                System.out.println("SSS: " + sss);
                System.out.println("PhilHealth: " + phil);
                System.out.println("PagIBIG: " + pagibig);
                System.out.println("Tax: " + tax);
                System.out.println("Total Deductions: " + totalDed);
                System.out.println("\nNet Salary: " + netFinal);              
                System.out.println("________________________________");               
                
                
                System.out.println("\nCutoff Date: November 1, 2024 - November 15, 2024");
                System.out.println("Total Hours Worked: " + hours1);
                System.out.println("Gross Salary: " + gross1);
                System.out.println("Net Salary: " + gross1);

                System.out.println("\nCutoff Date: November 16, 2024 - November 30, 2024");
                System.out.println("Total Hours Worked: " + hours2);
                System.out.println("Gross Salary: " + gross2);

                System.out.println("\nDeductions");
                System.out.println("SSS: " + sss);
                System.out.println("PhilHealth: " + phil);
                System.out.println("PagIBIG: " + pagibig);
                System.out.println("Tax: " + tax);
                System.out.println("Total Deductions: " + totalDed);
                System.out.println("\nNet Salary: " + netFinal);               
                System.out.println("________________________________");
                
                //DECEMBER 
                System.out.println("\nCutoff Date: December 1, 2024 - December 15, 2024");
                System.out.println("Total Hours Worked: " + hours1);
                System.out.println("Gross Salary: " + gross1);
                System.out.println("Net Salary: " + gross1);

                System.out.println("\nCutoff Date: December 16, 2024 - December 31, 2024");
                System.out.println("Total Hours Worked: " + hours2);
                System.out.println("Gross Salary: " + gross2);

                System.out.println("\nDeductions");
                System.out.println("SSS: " + sss);
                System.out.println("PhilHealth: " + phil);
                System.out.println("PagIBIG: " + pagibig);
                System.out.println("Tax: " + tax);
   
                System.out.println("Total Deductions: " + totalDed);
                System.out.println("\nNet Salary: " + netFinal);
                
            }
            catch(Exception e)
            {
                System.out.println("File Error");
            }

        }

    }
}
