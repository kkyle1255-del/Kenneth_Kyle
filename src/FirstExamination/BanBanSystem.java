/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FirstExamination;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class BanBanSystem {
    
    class banbanSchool {
        String fullName;
        String address;
        int gradeLevel;
        String gender;
        int GWA;
        String remarks;
        
        public banbanSchool (String fullName, String address, int gradeLevel, String gender, int GWA, String remarks) {
            this.fullName = fullName;
            this.address = address;
            this.gradeLevel = gradeLevel;
            this.gender = gender;
            this.GWA = GWA;
            this.remarks = remarks;
        }
        
        public String toString() {
            return "\nStudent Name: " + fullName + "\nAddress: " + address + "\nGrade Level: " + gradeLevel + "\nGender: " + gender + "\nGWA: " + GWA + "\nRemarks: " + remarks;
        }
    }
    
    ArrayList<banbanSchool> banban = new ArrayList<>();
    
    public void addStudent(String fullName, String address, int gradeLevel, String gender, int GWA, String remarks) {
        banbanSchool BANBAN = new banbanSchool(fullName, address, gradeLevel, gender, GWA, remarks);
        if (banban == null) {
            banban.add(BANBAN);
        }
        else {
            banban.addLast(BANBAN);
        }
    }
    
    public void display() {
        System.out.println("\nList of students:");
        if (banban.isEmpty()) {
            System.out.println("\nThe list is empty. Please add a student to list the information.");
        }
        else {
            for (banbanSchool banny : banban) {
                System.out.println(banny);
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        BanBanSystem bannbann = new BanBanSystem();
        boolean choices = false;
        
        while (!choices) {
            System.out.println("       BanBan National Highschool Enroll System      \n");
            System.out.println("\n1. Add Student Information.");
            System.out.println("\n2. Display List.");
            System.out.println("\n0. Exit System.");
            System.out.println("\nSelect input: ");
            int choose = scn.nextInt();
            switch (choose) {
                case 0:
                    System.out.println("Exitting Program...");
                    System.exit(choose);
                    choices = false;
                case 1:
                    System.out.println("Full Name of a Student: ");
                    scn.nextLine();
                    String fullName = scn.nextLine();
                    System.out.println("Address: ");
                    String address = scn.nextLine();
                    System.out.println("Grade Level: ");
                    int gradeLevel = scn.nextInt();
                    System.out.println("Gender: ");
                    scn.nextLine();
                    String gender = scn.nextLine();
                    System.out.println("   Grading   ");
                    System.out.println("Math: ");
                    int math = scn.nextInt();
                    System.out.println("Science: ");
                    int science = scn.nextInt();
                    System.out.println("English: ");
                    int english = scn.nextInt();
                    System.out.println("Filipino: ");
                    int filipino = scn.nextInt();
                    System.out.println("Physical Education: ");
                    int PE = scn.nextInt();
                    System.out.println("Araling Panlipunan: ");
                    int aralpan = scn.nextInt();
                    scn.nextLine();
                    int GWA = (math + science + english + filipino + PE + aralpan)/6;
                    System.out.println("GWA: " + GWA);
                    String remarks;
                    if (GWA >= 75) {
                        remarks = "Passed";
                    }
                    else if (GWA <= 74) {
                        remarks = "Failed";
                    }
                    else {
                        remarks = "Unknown";
                    }
                    bannbann.addStudent(fullName, address, gradeLevel, gender, GWA, remarks);
                    break;
                case 2:
                    bannbann.display();
                    break;
                default:
                    System.out.println("Unknown Error. Please try again.");
                    break;
            }
        }
    }
}
