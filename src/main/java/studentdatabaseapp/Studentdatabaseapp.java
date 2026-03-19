package studentdatabaseapp;
import java.util.Scanner;

public class Studentdatabaseapp {
    
    public static void main(String[] args){
        if (Login.login()) {
      //ask how many users we want to add
            System.out.println("Enter number of student to enroll: ");
      
            Scanner in = new Scanner(System.in);
            int numOfStudents = in.nextInt();
      
            Student[] students = new Student[numOfStudents];
      
      //create in number of students
            for (int n = 0; n < numOfStudents; n++){
                students[n] = new Student();
                students[n].enroll();
                students[n].payTuition();
            }
            System.out.println("\n===== STUDENT INFORMATION =====");
      
            for (int n = 0; n < numOfStudents; n++){
            System.out.print(students[n].toString());
            System.out.println("-------------------------------");
            }
            
            }else {
            System.out.println("Access Denied! Program Closed.");
           }
      
    }
}
