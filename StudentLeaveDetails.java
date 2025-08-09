import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;
public class StudentLeaveDetails {


    public StudentLeaveDetails()
    {
        JFrame jfrm=new JFrame("Student Leave Details");
        jfrm.setLayout(null);
        jfrm.setSize(900,800);
        jfrm.getContentPane().setBackground(Color.gray);
        jfrm.setLocation(350, 50);
        jfrm.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

        JLabel heading =new JLabel("Search Leave Details");
        heading.setBounds(310, 30, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD,30));
        jfrm.add(heading);

        JLabel roll=new JLabel("Roll Number");
        roll.setBounds(50, 100, 150, 30);
        roll.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(roll);

        Choice ch=new Choice();
        ch.setBounds(200,100,150,30);
        jfrm.add(ch);

        try{
            Connections c=new Connections();
            ResultSet rs=c.s.executeQuery("Select * from studentleave");
            while(rs.next())
            {
                ch.add(rs.getString("rollno"));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

         JTable jtable=new JTable();

         JButton search=new JButton("Search");
        search.setBounds(50,150,150,30);
        search.setBackground(Color.blue);
        search.setForeground(Color.white);
        jfrm.add(search);

        search.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                String rollno=(String)ch.getSelectedItem();
                String query="select * from studentleave where rollno='"+rollno+"'";
                try{
                    Connections c=new Connections();
                    ResultSet rs=c.s.executeQuery(query);
                    jtable.setModel(DbUtils.resultSetToTableModel(rs));
                }
                catch(Exception e)
                {
                    e.printStackTrace();
                }
            }
        });

       

        try{
            Connections c=new Connections();
            ResultSet rs=c.s.executeQuery("Select * from studentleave");
            jtable.setModel(DbUtils.resultSetToTableModel(rs));
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        JScrollPane jscroll=new JScrollPane(jtable);
        jscroll.setBounds(10, 200, 900, 600);
        jscroll.setBackground(Color.white);
        jfrm.add(jscroll);


        jfrm.setVisible(true);

    }


    public static void main(String[] args) {
        new StudentLeaveDetails();
    }
}