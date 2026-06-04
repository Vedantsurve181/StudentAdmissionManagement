package studentadmissionmanagement;

import java.util.Scanner;

public class student {
    private String firstname;
    private  String lastName;
    private int gradeYear;
    private String StudentId;
    private String course = "";
    private int tutionBalance=0;
    private static int costOfCourse=600;
    private static int id=1000;

    public student(){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Student's First Name");
        this.firstname= in.nextLine();

        System.out.println("Enter Student's Last Name");
        this.lastName=in.nextLine();

        System.out.println("1-FirstYear \n 2- SecondYear \n 3-ThirdYear \n Enter Student's Admission year");
        this.gradeYear =in.nextInt();

        setStudentId();
    }

    private void setStudentId(){
        id++;
        this.StudentId = gradeYear+ " " + id;
    }

    // enroll into course
    public void enroll(){
        do{
            System.out.println("Enter course to Enroll (Q to Quit): ");
            Scanner in = new Scanner(System.in);
            String courses=in.nextLine();
            if(!courses.equals("Q")){
                course = course + "\n" + courses;
                tutionBalance= tutionBalance+ costOfCourse;
            }
            else{break;}
        }
        while (1 != 0);
    }

    // view Balance
    public void viewBalance(){
        System.out.println("Your Balance is : $" + tutionBalance);
    }

    // Pay Tution(Fees)
    public void payTution(){
        viewBalance();
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Amount You want to pay $");
        int payment = in.nextInt();
        tutionBalance= tutionBalance - payment;
        System.out.println("Thankyou For Payment of $"+payment);
        viewBalance();
    }
    // Info of Student
    public String toString(){
        return "Name : "+firstname+" "+lastName+
                "\n Grade Level: " + gradeYear+
                "\nCourses Enrolled : "+course+
                "\nStudent ID : " + StudentId+
                "\nBalance : $"+ tutionBalance;
    }

}
