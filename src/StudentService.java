import java.util.ArrayList;
import java.util.List;

public class StudentService {
    
    private List<Student> slist = new ArrayList<>();

    public void addStudent(Student std){
        slist.add(std);
        System.out.println("Student Added SuccessFully!!");

    }

    public void displayAllStudents(){
        if (slist.isEmpty()) {
            System.out.println("No Students found!");
        }else{
            System.out.println("===Student Details===");

            for(Student s : slist){
                s.displayStudent();
            }
        }
    }
}
