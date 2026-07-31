import java.util.ArrayList;
public class GradeTracker{
    private ArrayList<Student> students;

    public GradeTracker()
    {
        students = new ArrayList<>();
    }
    public void addStudent(String name,double marks)
    {
        students.add(new Student(name,marks));
    }

    public void displayReport()
    {
        if(students.isEmpty())
        {
            System.out.println("No Students Available");
            return;
        }

        double total = 0;

        Student highest = students.get(0);
        Student lowest = students.get(0);

        for(Student s : students)
        {
            System.out.println(s.getName()+" : "+s.getMarks());

            total += s.getMarks();

            if(s.getMarks() > highest.getMarks())
            {
                highest = s;
            }

            if(s.getMarks() < lowest.getMarks())
            {
                lowest = s;
            }
        }

        double average = total / students.size();

        System.out.println("Average = " + average);
        System.out.println("Highest = " + highest.getName());
        System.out.println("Lowest = " + lowest.getName());
    }
}