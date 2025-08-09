import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainPage {
    
    public MainPage()
    {
        JFrame jfrm=new JFrame("University Management");
        jfrm.setSize(1200,900);
        jfrm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon image=new ImageIcon(ClassLoader.getSystemResource("icons/mainpageimage.jpg"));
        Image i=image.getImage().getScaledInstance(1000,700,Image.SCALE_DEFAULT);
        ImageIcon ii=new ImageIcon(i);
        JLabel img=new JLabel(ii);
        jfrm.add(img);

        JMenuBar jmenu=new JMenuBar();
        jfrm.setJMenuBar(jmenu);

        //new info
        JMenu newInfo=new JMenu("New Info");
        newInfo.setBackground(Color.lightGray);
        newInfo.setForeground(Color.blue);
        jmenu.add(newInfo);

        JMenuItem facultyInfo=new JMenuItem("New Faculty Info");
        facultyInfo.setBackground(Color.white);
        newInfo.add(facultyInfo);

          facultyInfo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                new AddFaculty();
            }
        });
        
        JMenuItem studentInfo=new JMenuItem("New Student Info");
        studentInfo.setBackground(Color.white);
        newInfo.add(studentInfo);

        studentInfo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                new AddStudent();
            }
        });
       
    //    details
        JMenu details=new JMenu("Details");
        details.setBackground(Color.lightGray);
        details.setForeground(Color.blue);
        jmenu.add(details);

        JMenuItem facultyDetails=new JMenuItem("New Faculty Details");
        facultyDetails.setBackground(Color.white);
        details.add(facultyDetails);

        facultyDetails.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                new FacultyDetails();
            }
        });
        
        JMenuItem studentDetails=new JMenuItem("New Student Details");
        studentDetails.setBackground(Color.white);
        details.add(studentDetails);

        
        studentDetails.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                new StudentDetails();
            }
        });


        //   Apply leave
        JMenu applyLeave=new JMenu("Apply Leave");
        applyLeave.setBackground(Color.lightGray);
        applyLeave.setForeground(Color.blue);
        jmenu.add(applyLeave);

        JMenuItem facultyLeave=new JMenuItem("Apply Faculty Leave");
        facultyLeave.setBackground(Color.white);
        applyLeave.add(facultyLeave);

        facultyLeave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                new FacultyLeave();
            }
        });
        
        JMenuItem studentLeave=new JMenuItem("Apply Student Leave");
        studentLeave.setBackground(Color.white);
        applyLeave.add(studentLeave);

        studentLeave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                new StudentLeave();
            }
        });

        jfrm.setVisible(true);

    //  leave details
        JMenu leave=new JMenu("Leave Details");
        leave.setBackground(Color.lightGray);
        leave.setForeground(Color.blue);
        jmenu.add(leave);

        JMenuItem facultyOnLeave=new JMenuItem("Faculty On Leave");
        facultyOnLeave.setBackground(Color.white);
        leave.add(facultyOnLeave);

        facultyOnLeave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                new FacultyLeaveDetails();
            }
        });
        
        JMenuItem studentOnLeave=new JMenuItem("Student On Leave");
        studentOnLeave.setBackground(Color.white);
        leave.add(studentOnLeave);

        studentOnLeave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                new StudentLeaveDetails();
            }
        });

    //    Exams
        JMenu exams=new JMenu("Examination");
        exams.setBackground(Color.lightGray);
        exams.setForeground(Color.blue);
        jmenu.add(exams);

        JMenuItem results=new JMenuItem("Results");
        results.setBackground(Color.white);
        exams.add(results);

        results.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                new ExamDetails();
            }
        });
        
        JMenuItem entermarks=new JMenuItem("Enter Marks");
        entermarks.setBackground(Color.white);
        exams.add(entermarks);

        entermarks.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                new EnterMarks();
            }
        });

    //    Update info
        JMenu updateInfo=new JMenu("Update Info");
        updateInfo.setBackground(Color.lightGray);
        updateInfo.setForeground(Color.blue);
        jmenu.add(updateInfo);

        JMenuItem updateFacultyInfo=new JMenuItem("Faculty Info Update");
        updateFacultyInfo.setBackground(Color.white);
        updateInfo.add(updateFacultyInfo);

        updateFacultyInfo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                new UpdateFacultyInfo();
            }
        });
        
        JMenuItem updateStudentInfo=new JMenuItem("Student Info Update");
        updateStudentInfo.setBackground(Color.white);
        updateInfo.add(updateStudentInfo);

        updateStudentInfo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                new UpdateStudentInfo();
            }
        });

    //    fees
        JMenu fees=new JMenu("Fee Details");
        fees.setBackground(Color.lightGray);
        fees.setForeground(Color.blue);
        jmenu.add(fees);

        JMenuItem feeStructure=new JMenuItem("Fees Structure");
        feeStructure.setBackground(Color.white);
        fees.add(feeStructure);

        feeStructure.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                new FeeStructure();
            }
        });
        
        JMenuItem feeform=new JMenuItem("Student Fee Form");
        feeform.setBackground(Color.white);
        fees.add(feeform);

         feeform.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                new StudentFeeForm();
            }
        });

        

    //    Utility
        JMenu utility=new JMenu("Utility");
        utility.setBackground(Color.lightGray);
        utility.setForeground(Color.blue);
        jmenu.add(utility);

        JMenuItem notepad=new JMenuItem("Note Pad");
        notepad.setBackground(Color.white);
        utility.add(notepad);

        notepad.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                try{
                    Runtime.getRuntime().exec("notepad.exe");
                }
                catch(Exception e)
                {

                }
            }
        });
        
        JMenuItem calc=new JMenuItem("Calculator");
        calc.setBackground(Color.white);
        utility.add(calc);

        calc.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                try{
                    Runtime.getRuntime().exec("calc.exe");
                }
                catch(Exception e)
                {

                }
            }
        });

        jfrm.setVisible(true);
    }

    public static void main(String[] args) {
        new MainPage();
    }
}
