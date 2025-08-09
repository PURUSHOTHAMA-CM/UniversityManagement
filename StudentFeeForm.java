import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;



public class StudentFeeForm {

    public StudentFeeForm()
    {

        JFrame jfrm=new JFrame("Student Fees");
        jfrm.setSize(900,800);
        jfrm.getContentPane().setBackground(Color.gray);
        jfrm.setLocation(350,50);
        jfrm.setLayout(null);
        jfrm.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        
        JLabel heading =new JLabel("Student Fee Details");
        heading.setBounds(310, 30, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD,30));
        jfrm.add(heading);

        JLabel roll=new JLabel("Roll Number");
        roll.setBounds(50,100,150,30);
        roll.setFont(new Font("serif",Font.PLAIN,20));
        jfrm.add(roll);

        Choice ch=new Choice();
        ch.setBounds(200, 100, 150, 30);

        try{
            Connections c=new Connections();
            ResultSet rs=c.s.executeQuery("select * from student");
            while(rs.next())
            {
                ch.add(rs.getString(3));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        jfrm.add(ch);

        // name
        JLabel sname =new JLabel("Student Name");
        sname.setBounds(50, 150, 150, 30);
        sname.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(sname);

        JLabel name=new JLabel();
        name.setBounds(200, 150, 150, 30);
        name.setForeground(Color.RED);
        name.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(name);

        // Father name
        JLabel fname =new JLabel("Father Name");
        fname.setBounds(50, 200, 150, 30);
        fname.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(fname);

        JLabel fatherName=new JLabel();
        fatherName.setBounds(200, 200, 150, 30);
        fatherName.setForeground(Color.RED);
        fatherName.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(fatherName);


        try{
            String query="select * from student where rollno='"+ch.getSelectedItem()+"'";
            Connections c=new Connections();
            ResultSet rs=c.s.executeQuery(query);

            while(rs.next())
            {
                name.setText(rs.getString(1));
                fatherName.setText(rs.getString(2));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }



        ch.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie)
            {
                 try
                 {
                        String query="select * from student where rollno='"+ch.getSelectedItem()+"'";
                        Connections c=new Connections();
                        ResultSet rs=c.s.executeQuery(query);

                        while(rs.next())
                        {
                            name.setText(rs.getString(1));
                            fatherName.setText(rs.getString(2));
                        }
                }
                catch(Exception e)
                {
                    e.printStackTrace();
                }
            }
        });

        // course
        JLabel course =new JLabel("Course");
        course.setBounds(50, 250, 150, 30);
        course.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(course);
        String[] coursesAvailable= {"BTech","BBA","BCA","BSc"};

        JComboBox<String> courses=new JComboBox<>(coursesAvailable);
        courses.setBounds(200, 250, 150, 30);
        courses.setForeground(Color.blue);
        jfrm.add(courses);


        // semester
        JLabel sem =new JLabel("Semester: ");
        sem.setBounds(50, 300, 150, 30);
        sem.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(sem);

        String[] sems={"sem1","sem2","sem3","sem4","sem5","sem6","sem7","sem8"};

        JComboBox<String> semester=new JComboBox<>(sems);
        semester.setBounds(200, 300, 150, 30);
        semester.setBackground(Color.white);
        jfrm.add(semester);

        JLabel total =new JLabel("Total: ");
        total.setBounds(50, 350, 150, 30);
        total.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(total);

        JLabel fees =new JLabel();
        fees.setBounds(200, 350, 150, 30);
        fees.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(fees);

        try{
            Connections c=new Connections();

            ResultSet rs=c.s.executeQuery("select * from feestructure where course='"+courses.getSelectedItem()+"'");
            while(rs.next())
            {
                fees.setText(rs.getString(""+semester.getSelectedItem()));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        courses.addItemListener(new ItemListener()
        {
            public void itemStateChanged(ItemEvent ae)
            {
                try
                {
                    String query="select * from feestructure where course='"+courses.getSelectedItem()+"'";
                    Connections c=new Connections();
    
                    ResultSet rs=c.s.executeQuery(query);

                    while(rs.next())
                    {
                        fees.setText(rs.getString(""+semester.getSelectedItem()));
                    }
                }
                catch(Exception e)
                {
                    e.printStackTrace();
                }
            }
        });

        semester.addItemListener(new ItemListener()
        {
            public void itemStateChanged(ItemEvent ae)
            {
                try
                {
                    String query="select * from feestructure where course='"+courses.getSelectedItem()+"'";
                    Connections c=new Connections();
    
                    ResultSet rs=c.s.executeQuery(query);

                    while(rs.next())
                    {
                        fees.setText(rs.getString(""+semester.getSelectedItem()));
                    }
                }
                catch(Exception e)
                {
                    e.printStackTrace();
                }
            }
        });

        JButton pay=new JButton("Pay");
        pay.setBounds(190, 500, 120, 30);
        pay.setBackground(Color.blue);
        pay.setForeground(Color.white);
        jfrm.add(pay);

        pay.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                try{
                    String query="insert into feepaid values('"+ch.getSelectedItem()+"','"+courses.getSelectedItem()+"','"+semester.getSelectedItem()+"','"+fees.getText()+"')";

                    Connections c=new Connections();
                    c.s.executeUpdate(query);

                    JOptionPane.showMessageDialog(null,"Fees Paid successfully");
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
        new StudentFeeForm();
    }
}