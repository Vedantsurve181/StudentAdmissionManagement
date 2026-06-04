package studentadmissionmanagement;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Enter Number of Students you want to Enroll : ");
        Scanner in = new Scanner(System.in);
        int numOfStudents = in.nextInt();
        student[] students = new student[numOfStudents];

        for(int n = 0 ;n < numOfStudents; n++) {
            students [n] = new student();
            students [n].enroll();
            students [n].payTution();
        }
        for(int n = 0 ;n < numOfStudents; n++){
            System.out.println(students[n].toString());
        }
    }
}
