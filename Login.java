import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionListener;
import java.sql.*;

class Login{
    public Login()
    {
        JFrame jfrm=new JFrame("University Login");
        jfrm.setSize(600,300);
        jfrm.getContentPane().setBackground(Color.gray);
        jfrm.setLocation(200,150);
        jfrm.setLayout(null);
        jfrm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        

        JLabel usrname=new JLabel("Username");
        usrname.setBounds(40,20,100,20);
        jfrm.add(usrname);
        JTextField userField=new JTextField(20); 
        userField.setBounds(100,20, 100,20);
        jfrm.add(userField);
      
        JLabel passwd=new JLabel("Password");
        passwd.setBounds(40,80,100,20);
        jfrm.add(passwd);

        JPasswordField userPass=new JPasswordField(20); 
        userPass.setBounds(100,80, 100,20);
        jfrm.add(userPass);

        JButton login=new JButton("Login");
        login.setBounds(40, 160, 120, 35);
        login.setBackground(Color.blue);
        login.setForeground(Color.white);
        login.setFont(new Font("serif",Font.BOLD , 18));
        jfrm.add(login);

        login.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                String username=userField.getText();
                String password=new String(userPass.getPassword());

                String query="select * from login where username='"+username+"' and password='"+password+"' ";

                try{
                    Connections c=new Connections();
                   ResultSet result= c.s.executeQuery(query);

                   if(result.next())
                   {
                    jfrm.setVisible(false);
                    new MainPage();
                   }
                   else{
                    JOptionPane.showMessageDialog(null,"Invalid username or password");
                   }
                   c.s.close();
                }
                catch(Exception e)
                {
                    e.printStackTrace();
                }
            }
        });

        JButton cancel=new JButton("Cancel");
        cancel.setBounds(200, 160, 120, 35);
        cancel.setBackground(Color.red);
        cancel.setForeground(Color.white);
        cancel.setFont(new Font("serif",Font.BOLD , 18));
        jfrm.add(cancel);

        ImageIcon image=new ImageIcon(ClassLoader.getSystemResource("icons/userIcon.jpg"));
        Image i=image.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon ii=new ImageIcon(i);
        JLabel img=new JLabel(ii);
        img.setBounds(350,20,200,200);
        jfrm.add(img);

        cancel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                jfrm.setVisible(false);
            }
        });

        jfrm.setVisible(true);
    }

    public static void main(String[] args)
    {
        new Login();
    }
}