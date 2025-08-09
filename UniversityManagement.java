import javax.swing.*;
import java.awt.*;
public class UniversityManagement extends Thread {

    JFrame jfrm;
    public UniversityManagement()
    {

        ImageIcon ii=new ImageIcon(ClassLoader.getSystemResource("icons/univBackground.jpg"));
        jfrm=new JFrame("University Management System");

        for(int i=0;i<=500;i++)
        {
        jfrm.setSize(2*i,800);
        jfrm.setLocation(200, 100);
        }

        JLabel jlab=new JLabel(ii);
        jfrm.add(jlab);

        jfrm.setVisible(true);

        this.start();
    }

    public void run(){
        try{
            Thread.sleep(5000);
            jfrm.setVisible(false);
            new Login();
        }
        catch(Exception e)
        {

        }
    }

    public static void main(String[] args)
    {
        new UniversityManagement();
    }
}



// javac -cp "lib/jcalendar-tz-1.3.3-4.jar;lib/mysql-connector-j-9.4.0.jar;lib/rs2xml.jar" *.java
// java -cp ".;lib/jcalendar-tz-1.3.3-4.jar;lib/mysql-connector-j-9.4.0.jar;lib/rs2xml.jar" FileName