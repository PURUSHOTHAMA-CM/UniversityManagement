import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import com.toedter.calendar.JDateChooser;



public class AddStudent {

    public AddStudent()
    {
        JFrame jfrm=new JFrame("Add Student");
        jfrm.setSize(900,800);
        jfrm.getContentPane().setBackground(Color.gray);
        jfrm.setLocation(350,50);
        jfrm.setLayout(null);
        jfrm.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        
        JLabel heading =new JLabel("New Student Details");
        heading.setBounds(310, 30, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD,30));
        jfrm.add(heading);


        // name
        JLabel sname =new JLabel("Student Name");
        sname.setBounds(50, 150, 150, 30);
        sname.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(sname);

        JTextField name=new JTextField(25);
        name.setBounds(300, 150, 150, 30);
        jfrm.add(name);

        // Father name
        JLabel fname =new JLabel("Father Name");
        fname.setBounds(50, 250, 150, 30);
        fname.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(fname);

        JTextField fatherName=new JTextField(25);
        fatherName.setBounds(300, 250, 150, 30);
        jfrm.add(fatherName);
        
        // Rollno
        JLabel rollNo =new JLabel("Roll Number");
        rollNo.setBounds(50, 300, 150, 30);
        rollNo.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(rollNo);

        JLabel rNo =new JLabel("2025"+(int)(Math.random()*10000)+"");
        rNo.setBounds(300, 300, 150, 30);
        rNo.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(rNo);
        
        
        JLabel dob =new JLabel("Date Of Birth");
        dob.setBounds(50, 400, 150, 30);
        dob.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(dob);

        JDateChooser dcdob=new JDateChooser();
        dcdob.setBounds(300,400,150,30);
        jfrm.add(dcdob);

         // Address
        JLabel address =new JLabel("Address");
        address.setBounds(50, 450, 150, 30);
        address.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(address);

        JTextField studAddress=new JTextField(25);
        studAddress.setBounds(300, 450, 150, 30);
        jfrm.add(studAddress);

         // Phone
        JLabel phone =new JLabel("Phone");
        phone.setBounds(50, 500, 150, 30);
        phone.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(phone);

        JTextField phnum=new JTextField(25);
        phnum.setBounds(300, 500, 150, 30);
        jfrm.add(phnum);

         // Email
        JLabel email =new JLabel("Email");
        email.setBounds(50, 550, 150, 30);
        email.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(email);

        JTextField mail=new JTextField(25);
        mail.setBounds(300, 550, 150, 30);
        jfrm.add(mail);

         // Course
        JLabel course =new JLabel("Course");
        course.setBounds(50, 600, 150, 30);
        course.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(course);
        String[] coursesAvailable= {"","BTech","BBA","BCA","BSc"};

        JComboBox<String> courses=new JComboBox<>(coursesAvailable);
        courses.setBounds(300, 600, 150, 30);
        courses.setForeground(Color.blue);
        jfrm.add(courses);

         // Branch
        JLabel branch =new JLabel("Branch");
        branch.setBounds(50, 640, 150, 30);
        branch.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(branch);

        String[] branchesAvailable= {"","CSE","ISE","MECH","E&C","CIVIL"};

        JComboBox<String> branches=new JComboBox<>(branchesAvailable);
        branches.setBounds(300, 640, 150, 30);
        branches.setForeground(Color.blue);
        jfrm.add(branches);


        JButton submit=new JButton("submit");
        submit.setBounds(160,700,100,30);
        submit.setBackground(Color.blue);
        submit.setForeground(Color.white);
        jfrm.add(submit);

        submit.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent ae)
            {
                String sname=name.getText();
                String father=fatherName.getText();
                String roll=rNo.getText();
                String dob=((JTextField)dcdob.getDateEditor().getUiComponent()).getText();
                String address=studAddress.getText();
                String phone=phnum.getText();
                String email=mail.getText();
                String branch=(String)branches.getSelectedItem();
                String course=(String)courses.getSelectedItem();

                try{
                    String query="insert into student values('"+sname+"','"+father+"','"+roll+"','"+dob+"','"+address+"','"+phone+"','"+email+"','"+course+"','"+branch+"')";
                    Connections c=new Connections();
                    c.s.executeUpdate(query);

                    JOptionPane.showMessageDialog(null, "student details inserted successfully");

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
        new AddStudent();
    }
}
