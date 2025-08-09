import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class FeeStructure {

    public FeeStructure()
    {
        JFrame jfrm=new JFrame("Fee Structure");
        jfrm.setSize(900,800);
        jfrm.setLocation(350,50);
        jfrm.setLayout(null);
        jfrm.getContentPane().setBackground(Color.gray);
        jfrm.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

        JLabel heading=new JLabel("University Fee Structure");
        heading.setBounds(310, 30, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD,30));
        jfrm.add(heading);

        JTable table=new JTable();
        table.setFont(new Font("serif",Font.PLAIN,18));
    
        

        try{
            Connections c=new Connections();
            ResultSet rs=c.s.executeQuery("select * from feestructure");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        JScrollPane jscroll=new JScrollPane(table);
        jscroll.setBounds(180,100,600,400);
        jfrm.add(jscroll);

        jfrm.setVisible(true);
    }


    public static void main(String[] args) {
        new FeeStructure();
    }
}