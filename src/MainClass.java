import java.util.Scanner;

public class MainClass {
    public static void main(String[] args) {
        
    
    Scanner sc = new Scanner(System.in);
    StudentService ss = new StudentService();

    int choice;
 
    do {
        System.out.println("\n====STUDENT MANAGEMENT SYSTEM====");
        System.out.println("1. Add Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Exit");
        System.out.println("Enter Your choice: ");
        choice = sc.nextInt();

        switch (choice) {
            case 1:
            System.out.println("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Your Name: ");
            String name = sc.nextLine();
            System.out.println("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter Course: ");
            String course = sc.nextLine();

            Student s =  new Student(id, name, age, course);
            ss.addStudent(s);
            break;
    
            case 2:
            ss.displayAllStudents();
            break;

            case 3:
            System.out.println("Exiting... Thank You!");
            break;

                
                
        
            default:
            System.out.println("PLEASE TRY AGAIN...");
                break;
        }

        }while (choice !=3); 
            
        sc.close();
    }
    
}
