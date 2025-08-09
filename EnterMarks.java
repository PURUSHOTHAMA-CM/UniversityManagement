import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class EnterMarks {

    public EnterMarks()
    {
        JFrame jfrm=new JFrame("Marks Entry");
            jfrm.setSize(900,800);
        jfrm.setLocation(350,50);
        jfrm.setLayout(null);
        jfrm.getContentPane().setBackground(Color.gray);
        jfrm.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

        JLabel heading=new JLabel("Examinaion Marks");
        heading.setBounds(310, 30, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD,30));
        jfrm.add(heading);

        JLabel roll=new JLabel("Roll Number");
        roll.setBounds(50,100,150,30);
        roll.setFont(new Font("serif",Font.PLAIN,20));
        jfrm.add(roll);

        Choice ch=new Choice();
        ch.setBounds(200,100,150,30);
        jfrm.add(ch);

        try{
            String query="select * from student";
            Connections c=new Connections();
            ResultSet rs=c.s.executeQuery(query);

            while(rs.next())
            {
                ch.add(rs.getString("rollno"));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        // Semester

        JLabel sem=new JLabel("Semester");
        sem.setBounds(50,150,150,30);
        sem.setFont(new Font("serif",Font.PLAIN,20));
        jfrm.add(sem);

        String[] sems={"1st Sem","2nd Sem","3rd Sem","4th Sem","5th Sem","6th Sem","7th Sem","8th Sem"};

        JComboBox<String> semester=new JComboBox<>(sems);
        semester.setBounds(200, 150, 150, 30);
        semester.setBackground(Color.white);
        jfrm.add(semester);

        JLabel sub=new JLabel("Subject");
        sub.setBounds(50, 250, 150, 30);
        sub.setBackground(Color.white);
        sub.setFont(new Font("serif",Font.BOLD,30));
        jfrm.add(sub);

        JLabel marks=new JLabel("Marks");
        marks.setBounds(300, 250, 150, 30);
        marks.setFont(new Font("serif",Font.BOLD,30));
        marks.setBackground(Color.white);
        jfrm.add(marks);

        // 1st sub
        JTextField sub1=new JTextField(25);
        sub1.setBounds(50,300,150,30);
        jfrm.add(sub1);

        JTextField marks1=new JTextField(25);
        marks1.setBounds(300,300,150,30);
        jfrm.add(marks1);

        // 2nd sub
        JTextField sub2=new JTextField(25);
        sub2.setBounds(50,350,150,30);
        jfrm.add(sub2);

        JTextField marks2=new JTextField(25);
        marks2.setBounds(300,350,150,30);
        jfrm.add(marks2);

        // 3rd sub
        JTextField sub3=new JTextField(25);
        sub3.setBounds(50,400,150,30);
        jfrm.add(sub3);

        JTextField marks3=new JTextField(25);
        marks3.setBounds(300,400,150,30);
        jfrm.add(marks3);

        // 4th sub
        JTextField sub4=new JTextField(25);
        sub4.setBounds(50,450,150,30);
        jfrm.add(sub4);

        JTextField marks4=new JTextField(25);
        marks4.setBounds(300,450,150,30);
        jfrm.add(marks4);

        JButton upload=new JButton("Upload");
        upload.setBounds(190, 500, 120, 30);
        upload.setBackground(Color.blue);
        upload.setForeground(Color.white);
        jfrm.add(upload);

        upload.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                String query1="insert into subject values('"+ch.getSelectedItem()+"','"+semester.getSelectedItem()+"','"+sub1.getText()+"','"+sub2.getText()+"','"+sub3.getText()+"','"+sub4.getText()+"')";
                String query2="insert into marks values('"+ch.getSelectedItem()+"','"+semester.getSelectedItem()+"','"+marks1.getText()+"','"+marks2.getText()+"','"+marks3.getText()+"','"+marks4.getText()+"')";
                try{
                    Connections c=new Connections();
                    c.s.executeUpdate(query1);
                    c.s.executeUpdate(query2);

                   JOptionPane.showMessageDialog(null, "marks inserted successfully"); 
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
        new EnterMarks();
    }
    
}