package school;
import javax.swing.*;import java.awt.*;
public class DashboardFrame extends JFrame {
 public DashboardFrame(){
  setTitle("School Management System - Dashboard");setSize(900,600);setLocationRelativeTo(null);setDefaultCloseOperation(EXIT_ON_CLOSE);
  JPanel top=new JPanel();top.setBackground(new Color(25,57,91));JLabel title=new JLabel("School Management Dashboard");title.setForeground(Color.WHITE);title.setFont(new Font("Arial",Font.BOLD,24));top.add(title);
  JPanel menu=new JPanel(new GridLayout(3,3,12,12));menu.setBorder(BorderFactory.createEmptyBorder(25,25,25,25));
  addButton(menu,"Students",()->new StudentFrame().setVisible(true));addButton(menu,"Teachers",()->new TeacherFrame().setVisible(true));
  addButton(menu,"Courses",()->new CourseFrame().setVisible(true));addButton(menu,"Enrollments",()->new EnrollmentFrame().setVisible(true));
  addButton(menu,"Attendance",()->new AttendanceFrame().setVisible(true));addButton(menu,"Grades",()->new GradeFrame().setVisible(true));
  addButton(menu,"Reports",()->new ReportsFrame().setVisible(true));addButton(menu,"Logout",()->{dispose();new LoginFrame().setVisible(true);});
  add(top,BorderLayout.NORTH);add(menu,BorderLayout.CENTER);
 }
 void addButton(JPanel p,String text,Runnable action){JButton b=new JButton(text);b.setFont(new Font("Arial",Font.BOLD,16));b.addActionListener(e->action.run());p.add(b);}
}