import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;


public class UpdateStudentInfo {
    
    public UpdateStudentInfo()
    {
        JFrame jfrm=new JFrame("Update Info");
        jfrm.setSize(900,800);
        jfrm.getContentPane().setBackground(Color.gray);
        jfrm.setLocation(350,50);
        jfrm.setLayout(null);
        jfrm.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        
        JLabel heading =new JLabel("Update Student Info");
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


        // name
        JLabel sname =new JLabel("Student Name");
        sname.setBounds(50, 150, 150, 30);
        sname.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(sname);

        JLabel name=new JLabel();
        name.setBounds(300, 150, 150, 30);
        jfrm.add(name);

        // Father name
        JLabel fname =new JLabel("Father Name");
        fname.setBounds(50, 200, 150, 30);
        fname.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(fname);

        JLabel fatherName=new JLabel();
        fatherName.setBounds(300, 200, 150, 30);
        jfrm.add(fatherName);
        
        // Rollno
        JLabel rollNo =new JLabel("Roll Number");
        rollNo.setBounds(50, 250, 150, 30);
        rollNo.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(rollNo);

        JLabel rNo =new JLabel();
        rNo.setBounds(300, 250, 150, 30);
        rNo.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(rNo);
        
        
        JLabel dob =new JLabel("Date Of Birth");
        dob.setBounds(50, 300, 150, 30);
        dob.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(dob);

        JLabel dcdob=new JLabel();
        dcdob.setBounds(300,300,150,30);
        jfrm.add(dcdob);

         // Address
        JLabel address =new JLabel("Address");
        address.setBounds(50, 350, 150, 30);
        address.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(address);

        JTextField studAddress=new JTextField(25);
        studAddress.setBounds(300, 350, 150, 30);
        jfrm.add(studAddress);

         // Phone
        JLabel phone =new JLabel("Phone");
        phone.setBounds(50, 400, 150, 30);
        phone.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(phone);

        JTextField phnum=new JTextField(25);
        phnum.setBounds(300, 400, 150, 30);
        jfrm.add(phnum);

         // Email
        JLabel email =new JLabel("Email");
        email.setBounds(50, 450, 150, 30);
        email.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(email);

        JTextField mail=new JTextField(25);
        mail.setBounds(300, 450, 150, 30);
        jfrm.add(mail);

         // Course
        JLabel course =new JLabel("Course");
        course.setBounds(50, 500, 150, 30);
        course.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(course);

        JLabel courses=new JLabel();
        courses.setBounds(300, 500, 150, 30);
        courses.setForeground(Color.blue);
        jfrm.add(courses);

         // Branch
        JLabel branch =new JLabel("Branch");
        branch.setBounds(50, 550, 150, 30);
        branch.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(branch);

        JLabel branches=new JLabel();
        branches.setBounds(300, 550, 150, 30);
        branches.setForeground(Color.blue);
        jfrm.add(branches);


        try{

            String query="select * from student where rollno='"+ch.getSelectedItem()+"'";
            Connections c=new Connections();
            ResultSet rs=c.s.executeQuery(query);

            while(rs.next())
            {
                name.setText(rs.getString(1));
                fatherName.setText(rs.getString(2));
                rNo.setText(rs.getString(3));
                dcdob.setText(rs.getString(4));
                courses.setText(rs.getString(8));
                branches.setText(rs.getString(9));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        JButton edit=new JButton("Update");
        edit.setBounds(100,700,120,30);
        edit.setBackground(Color.blue);
        jfrm.add(edit);

        edit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                try{
                    String query="update student set address='"+studAddress.getText()+"',phone='"+phnum.getText()+"',email='"+mail.getText()+"' where rollno='"+ch.getSelectedItem()+"'";
                    Connections c=new Connections();
                    c.s.executeUpdate(query);

                    JOptionPane.showMessageDialog(null,"Student Info Updated Successfully");
                }
                catch(Exception e)
                {
                    e.printStackTrace();
                }
            }
        });

        ch.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie)
            {
                try{

            String query="select * from student where rollno='"+ch.getSelectedItem()+"'";
            Connections c=new Connections();
            ResultSet rs=c.s.executeQuery(query);

            while(rs.next())
            {
                name.setText(rs.getString(1));
                fatherName.setText(rs.getString(2));
                rNo.setText(rs.getString(3));
                dcdob.setText(rs.getString(4));
                courses.setText(rs.getString(8));
                branches.setText(rs.getString(9));
            }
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
        new UpdateStudentInfo();
    }
}
