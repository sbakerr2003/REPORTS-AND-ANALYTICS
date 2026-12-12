package school;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class Main {
    static final Color NAVY = new Color(24, 55, 91);
    static final Color BLUE = new Color(34, 112, 178);
    static final List<String[]> students = new ArrayList<>();
    static final List<String[]> teachers = new ArrayList<>();
    static final List<String[]> courses = new ArrayList<>();
    static final List<String[]> enrollments = new ArrayList<>();
    static final List<String[]> records = new ArrayList<>();

    JFrame frame;
    CardLayout cards;
    JPanel root, dashboard;
    JLabel studentStat, teacherStat, courseStat, enrollStat;
    DefaultTableModel studentModel, teacherModel, courseModel, enrollModel, recordModel;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().showLogin());
    }

    void showLogin() {
        frame = new JFrame("School Management System | Login");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(480, 360);
        frame.setLocationRelativeTo(null);

        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(new Color(239, 245, 251));
        JPanel box = new JPanel();
        box.setBorder(BorderFactory.createEmptyBorder(28, 34, 28, 34));
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBackground(Color.WHITE);

        JLabel title = new JLabel("SCHOOL MANAGEMENT");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setForeground(NAVY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel subtitle = new JLabel("Administrator Login");
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField user = new JTextField("admin", 18);
        JPasswordField pass = new JPasswordField(18);
        JButton login = new JButton("Login");
        login.setBackground(BLUE); login.setForeground(Color.WHITE);
        login.setFocusPainted(false);
        JLabel hint = new JLabel("Demo: admin / admin123");
        hint.setForeground(Color.GRAY);
        hint.setAlignmentX(Component.CENTER_ALIGNMENT);

        box.add(title); box.add(Box.createVerticalStrut(8)); box.add(subtitle);
        box.add(Box.createVerticalStrut(20)); box.add(new JLabel("Username"));
        box.add(user); box.add(Box.createVerticalStrut(10));
        box.add(new JLabel("Password")); box.add(pass);
        box.add(Box.createVerticalStrut(16)); box.add(login);
        box.add(Box.createVerticalStrut(10)); box.add(hint);
        outer.add(box);
        login.addActionListener(e -> {
            if (user.getText().trim().equals("admin") &&
                    new String(pass.getPassword()).equals("admin123")) {
                frame.dispose(); showApp();
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid username or password.",
                        "Login failed", JOptionPane.ERROR_MESSAGE);
            }
        });
        pass.addActionListener(e -> login.doClick());
        frame.setContentPane(outer);
        frame.setVisible(true);
    }

    void showApp() {
        frame = new JFrame("School Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1100, 720);
        frame.setLocationRelativeTo(null);
        cards = new CardLayout();
        root = new JPanel(cards);

        dashboard = new JPanel(new BorderLayout(15, 15));
        dashboard.setBorder(BorderFactory.createEmptyBorder(22, 22, 22, 22));
        dashboard.setBackground(new Color(245, 248, 252));
        JLabel welcome = new JLabel("Dashboard  |  Welcome, Administrator");
        welcome.setFont(new Font("SansSerif", Font.BOLD, 25));
        welcome.setForeground(NAVY);
        JPanel stats = new JPanel(new GridLayout(1, 4, 14, 14));
        stats.setOpaque(false);
        studentStat = statCard(stats, "Students");
        teacherStat = statCard(stats, "Teachers");
        courseStat = statCard(stats, "Courses");
        enrollStat = statCard(stats, "Enrollments");
        dashboard.add(welcome, BorderLayout.NORTH);
        dashboard.add(stats, BorderLayout.CENTER);
        JLabel info = new JLabel("<html><div style='padding:12px'>Use the navigation panel to manage records. " +
                "This educational demo stores data in memory; closing the app clears it.</div></html>");
        dashboard.add(info, BorderLayout.SOUTH);

        root.add(dashboard, "Dashboard");
        root.add(makeTablePage("Students", new String[]{"Name","Student ID","Class","Contact"}, students, "Student"), "Students");
        root.add(makeTablePage("Teachers", new String[]{"Name","Teacher ID","Subject","Contact"}, teachers, "Teacher"), "Teachers");
        root.add(makeTablePage("Courses", new String[]{"Course","Code","Teacher","Duration"}, courses, "Course"), "Courses");
        root.add(makeTablePage("Enrollments", new String[]{"Student","Course","Date"}, enrollments, "Enrollment"), "Enrollments");
        root.add(makeTablePage("Attendance & Grades", new String[]{"Student","Course","Attendance","Grade","Date"}, records, "Record"), "Attendance & Grades");

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(NAVY);
        sidebar.setBorder(BorderFactory.createEmptyBorder(18, 12, 18, 12));
        JLabel brand = new JLabel("<html><font color='white'><b>SCHOOL<br>MANAGER</b></font></html>");
        brand.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(brand); sidebar.add(Box.createVerticalStrut(24));
        String[] nav = {"Dashboard","Students","Teachers","Courses","Enrollments","Attendance & Grades"};
        for (String item : nav) {
            JButton b = new JButton(item);
            b.setMaximumSize(new Dimension(190, 42));
            b.setAlignmentX(Component.CENTER_ALIGNMENT);
            b.setFocusPainted(false);
            b.addActionListener(e -> cards.show(root, item));
            sidebar.add(b); sidebar.add(Box.createVerticalStrut(8));
        }
        sidebar.add(Box.createVerticalGlue());
        JButton export = new JButton("Export CSV Report");
        export.setAlignmentX(Component.CENTER_ALIGNMENT);
        export.addActionListener(e -> exportReport());
        sidebar.add(export);
        JButton logout = new JButton("Logout");
        logout.setAlignmentX(Component.CENTER_ALIGNMENT);
        logout.addActionListener(e -> { frame.dispose(); showLogin(); });
        sidebar.add(Box.createVerticalStrut(8)); sidebar.add(logout);

        frame.add(sidebar, BorderLayout.WEST);
        frame.add(root, BorderLayout.CENTER);
        updateStats();
        frame.setVisible(true);
    }

    JLabel statCard(JPanel parent, String label) {
        JPanel card = new JPanel(new BorderLayout(5, 5));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 230, 240)),
                BorderFactory.createEmptyBorder(18, 16, 18, 16)));
        JLabel name = new JLabel(label);
        JLabel value = new JLabel("0");
        value.setFont(new Font("SansSerif", Font.BOLD, 30));
        value.setForeground(BLUE);
        card.add(name, BorderLayout.NORTH); card.add(value, BorderLayout.CENTER);
        parent.add(card);
        return value;
    }

    JPanel makeTablePage(String title, String[] columns, List<String[]> data, String kind) {
        JPanel page = new JPanel(new BorderLayout(12, 12));
        page.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel heading = new JLabel(title);
        heading.setFont(new Font("SansSerif", Font.BOLD, 24));
        heading.setForeground(NAVY);
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable table = new JTable(model);
        table.setRowHeight(26);
        JScrollPane scroll = new JScrollPane(table);
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton add = new JButton("Add " + kind);
        JButton delete = new JButton("Delete Selected");
        top.add(add); top.add(delete);
        if (kind.equals("Student")) studentModel = model;
        if (kind.equals("Teacher")) teacherModel = model;
        if (kind.equals("Course")) courseModel = model;
        if (kind.equals("Enrollment")) enrollModel = model;
        if (kind.equals("Record")) recordModel = model;
        for (String[] row : data) model.addRow(row);

        add.addActionListener(e -> addEntry(kind, model, columns));
        delete.addActionListener(e -> {
            int selected = table.getSelectedRow();
            if (selected < 0) { JOptionPane.showMessageDialog(frame, "Select a row first."); return; }
            model.removeRow(selected);
            if (selected < data.size()) data.remove(selected);
            updateStats();
        });
        page.add(heading, BorderLayout.NORTH); page.add(top, BorderLayout.SOUTH);
        page.add(scroll, BorderLayout.CENTER);
        return page;
    }

    void addEntry(String kind, DefaultTableModel model, String[] columns) {
        JTextField[] fields = new JTextField[columns.length];
        JPanel form = new JPanel(new GridLayout(columns.length, 2, 8, 8));
        for (int i=0;i<columns.length;i++) {
            form.add(new JLabel(columns[i]));
            fields[i] = new JTextField();
            form.add(fields[i]);
        }
        if (JOptionPane.showConfirmDialog(frame, form, "Add " + kind,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) return;
        String[] row = new String[fields.length];
        for (int i=0;i<fields.length;i++) {
            row[i] = fields[i].getText().trim();
            if (row[i].isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill in every field.");
                return;
            }
        }
        model.addRow(row);
        List<String[]> target = switch(kind) {
            case "Student" -> students;
            case "Teacher" -> teachers;
            case "Course" -> courses;
            case "Enrollment" -> enrollments;
            default -> records;
        };
        target.add(row);
        updateStats();
    }

    void updateStats() {
        if (studentStat != null) studentStat.setText(String.valueOf(students.size()));
        if (teacherStat != null) teacherStat.setText(String.valueOf(teachers.size()));
        if (courseStat != null) courseStat.setText(String.valueOf(courses.size()));
        if (enrollStat != null) enrollStat.setText(String.valueOf(enrollments.size()));
    }

    void exportReport() {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("school-report.csv"));
        if (chooser.showSaveDialog(frame) != JFileChooser.APPROVE_OPTION) return;
        try (PrintWriter out = new PrintWriter(chooser.getSelectedFile())) {
            out.println("Category,Count");
            out.println("Students," + students.size());
            out.println("Teachers," + teachers.size());
            out.println("Courses," + courses.size());
            out.println("Enrollments," + enrollments.size());
            out.println("Attendance and grade records," + records.size());
            JOptionPane.showMessageDialog(frame, "Report exported successfully.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Could not export report: " + ex.getMessage());
        }
    }
}
