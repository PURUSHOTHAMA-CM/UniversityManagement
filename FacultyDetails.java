import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;
public class FacultyDetails {


    public FacultyDetails()
    {
        JFrame jfrm=new JFrame("Faculty Details");
        jfrm.setLayout(null);
        jfrm.setSize(900,800);
        jfrm.getContentPane().setBackground(Color.gray);
        jfrm.setLocation(350, 50);
        jfrm.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

        JLabel heading =new JLabel("Search Faculty Details");
        heading.setBounds(310, 30, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD,30));
        jfrm.add(heading);


        Choice ch=new Choice();
        ch.setBounds(50,100,150,30);
        jfrm.add(ch);

        try{
            Connections c=new Connections();
            ResultSet rs=c.s.executeQuery("Select * from faculty");
            while(rs.next())
            {
                ch.add(rs.getString("empId"));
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
                String empid=(String)ch.getSelectedItem();
                String query="select * from faculty where empId='"+empid+"'";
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
            ResultSet rs=c.s.executeQuery("Select * from faculty");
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
        new FacultyDetails();
    }
}