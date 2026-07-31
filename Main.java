import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        GradeTracker tracker = new GradeTracker();

        while(true){

            System.out.println("\n===== Student Grade Tracker =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Report");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");

            int choice = input.nextInt();
            input.nextLine();

            switch(choice){

                case 1:

                    System.out.print("Enter Student Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = input.nextDouble();
                    input.nextLine();

                    tracker.addStudent(name, marks);

                    System.out.println("Student Added Successfully!");

                    break;

                case 2:
                    tracker.displayReport();
                    break;
                case 3:

                    System.out.println("Thank You!");
                    return;

                default:

                    System.out.println("Invalid Choice");
            }

        }

    }

}