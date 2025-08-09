import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class ExamDetails {

    public ExamDetails()
    {  
    JFrame jfrm=new JFrame("Results");
    jfrm.setSize(900,800);
    jfrm.setLocation(350,50);
    jfrm.setLayout(null);
    jfrm.getContentPane().setBackground(Color.gray);
    jfrm.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

    JLabel heading=new JLabel("Examination Results");
    heading.setBounds(310, 30, 500, 50);
    heading.setFont(new Font("serif", Font.BOLD,30));
    jfrm.add(heading);

    JLabel rollno=new JLabel(" Roll Number");
    rollno.setBounds(50, 100, 150, 30);
    rollno.setFont(new Font("serif", Font.BOLD,20));
    jfrm.add(rollno);

    JTextField rno=new JTextField(20);
    rno.setBounds(200, 100, 150, 30);
    jfrm.add(rno);

    JButton result=new JButton("Check Result");
    result.setBounds(120, 150, 120, 30);
    result.setBackground(Color.red);
    result.setForeground(Color.white);
    jfrm.add(result);

    JTable table=new JTable();
    table.setFont(new Font("serif",Font.PLAIN,18));
    
    JScrollPane jscroll=new JScrollPane(table);
    jscroll.setBounds(10,200,800,600);
    jfrm.add(jscroll);

    
            try{
                Connections c=new Connections();
                ResultSet rs=c.s.executeQuery("select * from student");
                table.setModel(DbUtils.resultSetToTableModel(rs));
                
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
            
            table.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent me)
                {
                    int row=table.getSelectedRow();
                    String search=table.getModel().getValueAt(row, 2).toString();
                    rno.setText(search);
                }
            });

    result.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent ae)
        {
            jfrm.setVisible(false);
            new Marks(rno.getText());

        }
    });

    jfrm.setVisible(true);

    }

    public static void main(String[] args) {
        new ExamDetails();
    }
}