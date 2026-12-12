package school;
import javax.swing.*;import java.awt.*;import java.io.*;
public class ReportsFrame extends JFrame {
 public ReportsFrame(){setTitle("Reports & Analytics");setSize(500,350);setLocationRelativeTo(null);
  JPanel p=new JPanel(new GridLayout(0,1,10,10));p.setBorder(BorderFactory.createEmptyBorder(25,30,25,30));
  p.add(new JLabel("Current in-memory summary",SwingConstants.CENTER));
  p.add(new JLabel("Students: "+DataStore.students.size()));p.add(new JLabel("Teachers: "+DataStore.teachers.size()));
  p.add(new JLabel("Courses: "+DataStore.courses.size()));p.add(new JLabel("Enrollments: "+DataStore.enrollments.size()));
  p.add(new JLabel("Attendance entries: "+DataStore.attendance.size()));p.add(new JLabel("Grade entries: "+DataStore.grades.size()));
  JButton export=new JButton("Export summary CSV");p.add(export);add(p);
  export.addActionListener(e->{JFileChooser c=new JFileChooser();c.setSelectedFile(new File("school-summary.csv"));if(c.showSaveDialog(this)==JFileChooser.APPROVE_OPTION)try(PrintWriter w=new PrintWriter(c.getSelectedFile())){w.println("Section,Count");w.println("Students,"+DataStore.students.size());w.println("Teachers,"+DataStore.teachers.size());w.println("Courses,"+DataStore.courses.size());w.println("Enrollments,"+DataStore.enrollments.size());w.println("Attendance,"+DataStore.attendance.size());w.println("Grades,"+DataStore.grades.size());JOptionPane.showMessageDialog(this,"CSV exported.");}catch(Exception ex){JOptionPane.showMessageDialog(this,ex.getMessage());}});
 }
}