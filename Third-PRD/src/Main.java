
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String studentId;
        String studentName;
        String courseName = "";
        String academicResult;
        String grade;
        String attendanceStatus;
        String feeStatus;
        String semesterStatus;

        int age;
        int courseChoice;
        int javaMarks;
        int sqlMarks;
        int aptitudeMarks;
        int totalMarks;

        double average;
        double attendance;
        double semesterFee = 0;
        double feePaid;
        double feeBalance;

        System.out.println("==================================================");
        System.out.println("                 CAMPUSTRACK");
        System.out.println("==================================================");
        System.out.println("        Simple Student Result Management System");
        System.out.println("--------------------------------------------------");

        System.out.print("Enter student ID: ");
        studentId = sc.next();

        sc.nextLine();

        System.out.print("Enter student name: ");
        studentName = sc.nextLine();

        System.out.print("Enter age: ");
        age = sc.nextInt();

        while (age < 16 || age > 30) {
            System.out.println("Invalid age. Enter a value between 16 and 30.");
            System.out.print("Enter age: ");
            age = sc.nextInt();
        }

        System.out.println();
        System.out.println("Select Course");
        System.out.println("1. BCA");
        System.out.println("2. B.Sc Computer Science");
        System.out.println("3. B.E/B.Tech");

        System.out.print("Enter course choice: ");
        courseChoice = sc.nextInt();

        while (courseChoice < 1 || courseChoice > 3) {
            System.out.println("Invalid course choice. Enter a value from 1 to 3.");
            System.out.print("Enter course choice: ");
            courseChoice = sc.nextInt();
        }

        switch (courseChoice) {
            case 1:
                courseName = "BCA";
                semesterFee = 30000;
                break;

            case 2:
                courseName = "B.Sc Computer Science";
                semesterFee = 35000;
                break;

            case 3:
                courseName = "B.E/B.Tech";
                semesterFee = 50000;
                break;
        }

        System.out.print("Enter Java marks: ");
        javaMarks = sc.nextInt();

        while (javaMarks < 0 || javaMarks > 100) {
            System.out.println("Invalid marks. Enter a value between 0 and 100.");
            System.out.print("Enter Java marks: ");
            javaMarks = sc.nextInt();
        }

        System.out.print("Enter SQL marks: ");
        sqlMarks = sc.nextInt();

        while (sqlMarks < 0 || sqlMarks > 100) {
            System.out.println("Invalid marks. Enter a value between 0 and 100.");
            System.out.print("Enter SQL marks: ");
            sqlMarks = sc.nextInt();
        }

        System.out.print("Enter Aptitude marks: ");
        aptitudeMarks = sc.nextInt();

        while (aptitudeMarks < 0 || aptitudeMarks > 100) {
            System.out.println("Invalid marks. Enter a value between 0 and 100.");
            System.out.print("Enter Aptitude marks: ");
            aptitudeMarks = sc.nextInt();
        }

        totalMarks = javaMarks + sqlMarks + aptitudeMarks;
        average = totalMarks / 3.0;

        if (javaMarks >= 35 && sqlMarks >= 35 && aptitudeMarks >= 35) {
            academicResult = "PASSED";
        } else {
            academicResult = "FAILED";
        }

        if (academicResult.equals("FAILED")) {
            grade = "F";
        } else if (average >= 75) {
            grade = "A";
        } else if (average >= 60) {
            grade = "B";
        } else if (average >= 50) {
            grade = "C";
        } else {
            grade = "D";
        }

        System.out.print("Enter attendance percentage: ");
        attendance = sc.nextDouble();

        while (attendance < 0 || attendance > 100) {
            System.out.println("Invalid attendance. Enter a value between 0 and 100.");
            System.out.print("Enter attendance percentage: ");
            attendance = sc.nextDouble();
        }

        attendanceStatus = attendance >= 75 ? "SUFFICIENT" : "SHORTAGE";

        System.out.print("Enter fee paid: ");
        feePaid = sc.nextDouble();

        while (feePaid < 0 || feePaid > semesterFee) {
            System.out.println("Invalid fee amount. Enter a value between 0 and the semester fee.");
            System.out.print("Enter fee paid: ");
            feePaid = sc.nextDouble();
        }

        feeBalance = semesterFee - feePaid;
        feeStatus = feeBalance == 0 ? "CLEARED" : "PENDING";

        semesterStatus = academicResult.equals("PASSED")
                && attendance >= 75
                && feeBalance == 0
                        ? "SEMESTER CLEARED"
                        : "SEMESTER NOT CLEARED";

        System.out.println();
        System.out.println("==================================================");
        System.out.println("              STUDENT SEMESTER REPORT");
        System.out.println("==================================================");
        System.out.println("Student ID          : " + studentId);
        System.out.println("Student Name        : " + studentName);
        System.out.println("Age                 : " + age);
        System.out.println("Course              : " + courseName);

        System.out.println();
        System.out.println("--------------- ACADEMIC DETAILS -----------------");
        System.out.println("Java Marks          : " + javaMarks);
        System.out.println("SQL Marks           : " + sqlMarks);
        System.out.println("Aptitude Marks      : " + aptitudeMarks);
        System.out.println("Total Marks         : " + totalMarks + "/300");
        System.out.printf("Average             : %.2f%n", average);
        System.out.println("Academic Result     : " + academicResult);
        System.out.println("Grade               : " + grade);

        System.out.println();
        System.out.println("--------------- ATTENDANCE DETAILS ---------------");
        System.out.printf("Attendance          : %.2f%%%n", attendance);
        System.out.println("Attendance Status   : " + attendanceStatus);

        System.out.println();
        System.out.println("------------------ FEE DETAILS --------------------");
        System.out.printf("Semester Fee        : ₹%.2f%n", semesterFee);
        System.out.printf("Fee Paid            : ₹%.2f%n", feePaid);
        System.out.printf("Fee Balance         : ₹%.2f%n", feeBalance);
        System.out.println("Fee Status          : " + feeStatus);

        System.out.println();
        System.out.println("---------------- FINAL STATUS ---------------------");
        System.out.println("Semester Status     : " + semesterStatus);

        if (semesterStatus.equals("SEMESTER NOT CLEARED")) {
            System.out.println();
            System.out.println("Reasons:");

            if (javaMarks < 35) {
                System.out.println("- Java marks are below 35.");
            }

            if (sqlMarks < 35) {
                System.out.println("- SQL marks are below 35.");
            }

            if (aptitudeMarks < 35) {
                System.out.println("- Aptitude marks are below 35.");
            }

            if (attendance < 75) {
                System.out.println("- Attendance is below 75%.");
            }

            if (feeBalance > 0) {
                System.out.println("- Semester fee is pending.");
            }
        }

        System.out.println("==================================================");

        sc.close();
    }
}
