package school;
import javax.swing.*;import javax.swing.table.*;import java.awt.*;import java.util.*;
public class SimpleTableFrame extends JFrame {
 protected DefaultTableModel model; protected JTable table; protected java.util.List<String[]> backing;
 public SimpleTableFrame(String title,String[] cols,java.util.List<String[]> data){
  setTitle(title);setSize(760,480);setLocationRelativeTo(null);backing=data;
  model=new DefaultTableModel(cols,0){public boolean isCellEditable(int r,int c){return false;}};
  for(String[] row:data)model.addRow(row);table=new JTable(model);table.setRowHeight(25);
  JButton add=new JButton("Add"),del=new JButton("Delete selected");
  JPanel buttons=new JPanel();buttons.add(add);buttons.add(del);add(new JScrollPane(table),BorderLayout.CENTER);add(buttons,BorderLayout.SOUTH);
  add.addActionListener(e->addRow());del.addActionListener(e->{int r=table.getSelectedRow();if(r>=0){model.removeRow(r);if(r<backing.size())backing.remove(r);}else JOptionPane.showMessageDialog(this,"Select a row.");});
 }
 protected void addRow(){int n=model.getColumnCount();JTextField[] f=new JTextField[n];JPanel p=new JPanel(new GridLayout(n,2,6,6));for(int i=0;i<n;i++){p.add(new JLabel(model.getColumnName(i)));f[i]=new JTextField();p.add(f[i]);}
 if(JOptionPane.showConfirmDialog(this,p,"Enter details",JOptionPane.OK_CANCEL_OPTION)!=JOptionPane.OK_OPTION)return;
 String[] row=new String[n];for(int i=0;i<n;i++){row[i]=f[i].getText().trim();if(row[i].isEmpty()){JOptionPane.showMessageDialog(this,"All fields are required.");return;}}
 model.addRow(row);backing.add(row);
 }
}