import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Enter total number of subjects to calculate their marks
        System.out.println("Enter the number of subjects: ");
        int numsubjects = sc.nextInt();  // Input for number of Subjects

        int totalmarks = 0;

        for (int i = 1; i <= numsubjects; i++) {
            // Input the marks of each subject
            System.out.println("Enter marks for subject " + i + "(out of 100):");
            int marks = sc.nextInt();

            // Input validation of marks which ensures that the mark is between 1 and 100
            while(marks < 0 || marks > 100){
                System.out.println("Invalid marks");
                System.out.println("Enter marks for subject" + i + "out of 100");
                marks = sc.nextInt();

            }
            totalmarks += marks;
        }
        System.out.println("Student Results:");
        System.out.println("Total marks obtained in all subjects: " + totalmarks);

        // Calculate Average percentage

        int Averagepercentage = totalmarks / numsubjects;
        System.out.println("Average marks obtained in all subjects: " + Averagepercentage);

        // Calculate Grade for Each Student

        if(Averagepercentage >= 90){
            System.out.println("Grade is: A+");
        }
        else if(Averagepercentage >= 80){
            System.out.println("Grade is: A-");
        }
        else if(Averagepercentage >= 70){
            System.out.println("Grade is: B+");
        }
        else if(Averagepercentage >= 60){
            System.out.println("Grade is: B-");
        }
        else if(Averagepercentage >= 50){
            System.out.println("Grade is: C+");
        }
        else if(Averagepercentage >= 40){
            System.out.println("Grade is: C-");
        }
        else if(Averagepercentage >= 33){
            System.out.println("Grade is: D+");
        }
        else
            System.out.println("Grade is: F");
    }



}
