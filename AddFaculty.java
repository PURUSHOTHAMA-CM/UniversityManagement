import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import com.toedter.calendar.JDateChooser;



public class AddFaculty {

    public AddFaculty()
    {
        JFrame jfrm=new JFrame("Add Faculty");
        jfrm.setSize(900,800);
        jfrm.getContentPane().setBackground(Color.gray);
        jfrm.setLocation(350,50);
        jfrm.setLayout(null);
        jfrm.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        
        JLabel heading =new JLabel("New Faculty Details");
        heading.setBounds(310, 30, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD,30));
        jfrm.add(heading);


        // name
        JLabel fname =new JLabel("Faculty Name");
        fname.setBounds(50, 150, 150, 30);
        fname.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(fname);

        JTextField name=new JTextField(25);
        name.setBounds(300, 150, 150, 30);
        jfrm.add(name);

        // Father name
        JLabel pname =new JLabel("Father Name");
        pname.setBounds(50, 250, 150, 30);
        pname.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(pname);

        JTextField fatherName=new JTextField(25);
        fatherName.setBounds(300, 250, 150, 30);
        jfrm.add(fatherName);
        
        // Rollno
        JLabel empId =new JLabel("Employee ID");
        empId.setBounds(50, 300, 150, 30);
        empId.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(empId);

        JLabel eId =new JLabel("1202"+(int)(Math.random()*10000)+"");
        eId.setBounds(300, 300, 150, 30);
        eId.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(eId);
        
        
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

        JTextField facAddress=new JTextField(25);
        facAddress.setBounds(300, 450, 150, 30);
        jfrm.add(facAddress);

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
        JLabel qualification =new JLabel("Qualification");
        qualification.setBounds(50, 600, 150, 30);
        qualification.setFont(new Font("serif", Font.BOLD,20));
        jfrm.add(qualification);
        String[] QualificationOptions= {"","BEd","MEd","MCA","Msc"};

        JComboBox<String> Tqualif=new JComboBox<>(QualificationOptions);
        Tqualif.setBounds(300, 600, 150, 30);
        Tqualif.setForeground(Color.blue);
        jfrm.add(Tqualif);

         // Branch
        JLabel branch =new JLabel("Department");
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
                String fname=name.getText();
                String father=fatherName.getText();
                String employeeId=eId.getText();
                String dob=((JTextField)dcdob.getDateEditor().getUiComponent()).getText();
                String address=facAddress.getText();
                String phone=phnum.getText();
                String email=mail.getText();
                String branch=(String)branches.getSelectedItem();
                String qualify=(String)Tqualif.getSelectedItem();

                try{
                    String query="insert into faculty values('"+fname+"','"+father+"','"+employeeId+"','"+dob+"','"+address+"','"+phone+"','"+email+"','"+qualify+"','"+branch+"')";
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
        new AddFaculty();
    }
}
