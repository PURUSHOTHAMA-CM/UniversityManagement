import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;


public class Marks {

    String rollno;
    Marks(String rollno)
    {
        this.rollno=rollno;


    JFrame jfrm=new JFrame("Java University");
    jfrm.setSize(900,800);
    jfrm.setLocation(350,50);
    jfrm.setLayout(null);
    jfrm.getContentPane().setBackground(Color.white);
    jfrm.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

    JLabel heading=new JLabel("Examination Results");
    heading.setBounds(310, 30, 500, 50);
    heading.setFont(new Font("serif", Font.BOLD,30));
    jfrm.add(heading);

    JLabel roll=new JLabel("Roll Number: "+rollno);
    roll.setBounds(300, 100, 500, 50);
    roll.setFont(new Font("serif", Font.BOLD,30));
    jfrm.add(roll);

    JLabel sem=new JLabel();
    sem.setBounds(350, 150, 500, 50);
    sem.setFont(new Font("serif", Font.BOLD,30));
    jfrm.add(sem);

    JLabel sub1=new JLabel();
    sub1.setBounds(50, 250, 500, 50);
    sub1.setFont(new Font("serif", Font.BOLD,30));
    jfrm.add(sub1);

    JLabel marks1=new JLabel();
    marks1.setBounds(450, 250, 500, 50);
    marks1.setForeground(Color.blue);
    marks1.setFont(new Font("serif", Font.BOLD,30));
    jfrm.add(marks1);

    JLabel sub2=new JLabel();
    sub2.setBounds(50, 300, 500, 50);
    sub2.setFont(new Font("serif", Font.BOLD,30));
    jfrm.add(sub2);

    JLabel marks2=new JLabel();
    marks2.setBounds(450, 300, 500, 50);
    marks2.setForeground(Color.blue);
    marks2.setFont(new Font("serif", Font.BOLD,30));
    jfrm.add(marks2);

    JLabel sub3=new JLabel();
    sub3.setBounds(50, 350, 500, 50);
    sub3.setFont(new Font("serif", Font.BOLD,30));
    jfrm.add(sub3);

    JLabel marks3=new JLabel();
    marks3.setBounds(450, 350, 500, 50);
    marks3.setForeground(Color.blue);
    marks3.setFont(new Font("serif", Font.BOLD,30));
    jfrm.add(marks3);

    JLabel sub4=new JLabel();
    sub4.setBounds(50, 400, 500, 50);
    sub4.setFont(new Font("serif", Font.BOLD,30));
    jfrm.add(sub4);

    JLabel marks4=new JLabel();
    marks4.setBounds(450, 400, 500, 50);
    marks4.setForeground(Color.blue);
    marks4.setFont(new Font("serif", Font.BOLD,30));
    jfrm.add(marks4);

    try{
        Connections c=new Connections();
        ResultSet rs1=c.s.executeQuery("select * from subject where rollno='"+rollno+"'");
        while(rs1.next())
        {
            sem.setText(rs1.getString(2));
            sub1.setText(rs1.getString(3));
            sub2.setText(rs1.getString(4));
            sub3.setText(rs1.getString(5));
            sub4.setText(rs1.getString(6));
        }
    }
    catch(Exception e)
    {
        e.printStackTrace();
    }

    try{
        Connections c=new Connections();
        ResultSet rs2=c.s.executeQuery("select * from marks where rollno='"+rollno+"'");
        while(rs2.next())
        {
            marks1.setText(rs2.getString(3));
            marks2.setText(rs2.getString(4));
            marks3.setText(rs2.getString(5));
            marks4.setText(rs2.getString(6));
        }
    }
    catch(Exception e)
    {
        e.printStackTrace();
    }

    

    jfrm.setVisible(true);
    }


    public static void main(String[] args) {
        new Marks("");
    }
}