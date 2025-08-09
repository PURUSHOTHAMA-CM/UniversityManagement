import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;

public class FacultyLeave {

public FacultyLeave()
{
    JFrame jfrm=new JFrame(" Faculty Leave application");
    jfrm.setSize(900,800);
    jfrm.setLocation(350,50);
    jfrm.setLayout(null);
    jfrm.getContentPane().setBackground(Color.gray);
    jfrm.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

    JLabel heading=new JLabel("Apply Leave");
    heading.setBounds(310, 30, 500, 50);
    heading.setFont(new Font("serif", Font.BOLD,30));
    jfrm.add(heading);


    JLabel empId=new JLabel(" Employee Id");
    empId.setBounds(50, 100, 150, 30);
    empId.setFont(new Font("serif", Font.BOLD,20));
    jfrm.add(empId);


    Choice ch=new Choice();
        ch.setBounds(200,100,150,30);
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

        JLabel leaveDate =new JLabel("Date");
        leaveDate.setBounds(50, 200, 150, 30);
        leaveDate.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(leaveDate);

        JDateChooser date=new JDateChooser();
        date.setBounds(200,200,150,30);
        jfrm.add(date);

        JLabel duration =new JLabel("Duration");
        duration.setBounds(50, 280, 150, 30);
        duration.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(duration);

        Choice du=new Choice();
        du.setBounds(200,280,150,30);
        du.add("Full Day");
        du.add("Half Day");
        jfrm.add(du);

        JButton submit=new JButton("Submit");
        submit.setBounds(80, 320, 120, 30);
        submit.setBackground(Color.blue);
        submit.setForeground(Color.white);
        jfrm.add(submit);

        submit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                String empId=ch.getSelectedItem();
                String lDate=((JTextField) date.getDateEditor().getUiComponent()).getText();
                String duration=du.getSelectedItem();

                String query="insert into facultyleave values('"+empId+"','"+lDate+"','"+duration+"')";

                try{
                    Connections c=new Connections();
                    c.s.executeUpdate(query);

                    JOptionPane.showMessageDialog(null,"leave confirmed");
                }
                catch(Exception e)
                {
                    e.printStackTrace();
                }

            }
        });

    jfrm.setVisible(true);
}


    public static void main(String[] args) {
        new FacultyLeave();
    }
}