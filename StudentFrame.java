package school;
public class StudentFrame extends SimpleTableFrame {
 public StudentFrame(){super("Student Management",new String[]{"Name","Student ID","Class","Contact"},DataStore.students);}
}