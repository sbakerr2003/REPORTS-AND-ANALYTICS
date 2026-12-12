package school;
import javax.swing.*;import java.awt.*;
public class LoginFrame extends JFrame {
 JTextField username=new JTextField(16); JPasswordField password=new JPasswordField(16);
 public LoginFrame(){
  setTitle("School Management - Login");setSize(420,300);setLocationRelativeTo(null);setDefaultCloseOperation(EXIT_ON_CLOSE);
  JPanel p=new JPanel(new GridLayout(5,1,8,8));p.setBorder(BorderFactory.createEmptyBorder(25,35,25,35));
  p.add(new JLabel("SCHOOL MANAGEMENT SYSTEM",SwingConstants.CENTER));p.add(new JLabel("Username"));p.add(username);p.add(new JLabel("Password"));p.add(password);
  JButton login=new JButton("Login");p.add(login);add(p); 
  login.addActionListener(e->{if(username.getText().equals("admin")&&new String(password.getPassword()).equals("admin123")){dispose();new DashboardFrame().setVisible(true);}else JOptionPane.showMessageDialog(this,"Invalid login");});
  password.addActionListener(e->login.doClick());
 }
}