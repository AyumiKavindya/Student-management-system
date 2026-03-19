package studentdatabaseapp;
import java.util.Scanner;

public class Student {
    private String firstName;
    private String lastName;
    private int gradeYear;
    private String studentID;
    private String courses ="";
    private int tuitionBalance=0;
    private static int costOfCourse = 600;
    private static int id = 1000;
    
    
    //constructor: prmpts user to enter student's name and yuear
    public Student(){
        Scanner in = new Scanner(System.in);
        
        System.out.print("Enter student first name: ");
        this.firstName = in.nextLine();
        
        System.out.print("Enter student last name: ");
        this.lastName = in.nextLine();
        
        System.out.print("1 - Fresher\n2 - Sophomore\n3 - Junior\n4 - Senior\nEnter student class level:");
        this.gradeYear = in.nextInt();
        
        setStudentID();
        
        //System.out.println(firstName + " " + lastName + " " +gradeYear + " " + studentID ); 
    }             
    
    //generate an Id
    private void setStudentID(){
        //grade level + id
        id++;
        this.studentID = gradeYear + "" + id;
    }
    
    //enroll in courses
    public void enroll(){
        //get inside a loop user hits 0
        do{
        System.out.print("Enter course to enroll (Q to Quit): ");
        Scanner in = new Scanner(System.in);
        String course = in.nextLine();
        if(!course.equals("Q")){
            courses = courses + "\n " + course;
            tuitionBalance = tuitionBalance + costOfCourse;
        }
        else{
            //System.out.println("BREAK!");
            break; 
        }
        } while (1 != 0);
        //System.out.println("Enrolled in" + courses);
        //System.out.println("Tution Balance: " + tutionBalance);
    }
    
    
    //view balance
    public void viewBalance(){
        System.out.println("Your balance is: $" + tuitionBalance);
    }

    //pay tution
    public void payTuition(){
        viewBalance();
        System.out.print("Enter your payment: $");
        Scanner in = new Scanner(System.in);
        int payment = in.nextInt();
        tuitionBalance = tuitionBalance - payment;
        System.out.println("Thank you for your payment of $" + payment);
        viewBalance();
    }

    //show status Student
    public String toString(){
        return "Name: " + firstName + " " + lastName +
                "\nGrade Level: " + gradeYear +
                "\nStudent ID: " + studentID +
                "\nCourses Enrolled: "+ courses +
                "\nBalance: $" + tuitionBalance;
    }
}    

