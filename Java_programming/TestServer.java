import javax.swing.*;
import java.awt.event.*;

class Server implements ActionListener
{
    //characteristic
    JFrame fobj;
    JButton bobj;
    JTextField tobj;
    JPasswordField pobj;
    JLabel Userlabel ,Resultlabel;

    public Server(String title,int width,int height)
    {
        fobj = new JFrame("Server");
        
        Userlabel = new JLabel ("Message");
        Userlabel.setBounds(50,50,100,30);

        tobj = new JTextField();
        tobj.setBounds(150,50,150,30);

    
        bobj = new JButton("SEND");
        bobj.setBounds(150,150,100,30);

        Resultlabel = new JLabel();
        Resultlabel.setBounds(150,200,250,30);


       fobj.add(bobj);
       fobj.add(tobj);
       fobj.add(Userlabel);
       fobj.add(Resultlabel);

       bobj.addActionListener(this);

       fobj.setLayout(null);
       fobj.setSize(width,height);
        
        fobj.setVisible(true);
        fobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public void actionPerformed(ActionEvent aobj)
    {
        String message = tobj.getText();
      
        Resultlabel.setText(" Client Recevied "+ message);
    }

class TestServer 
{
    public static void main(String A[])
    {
      Server mobj = new Server("Login",500,300);
    }
}
}
