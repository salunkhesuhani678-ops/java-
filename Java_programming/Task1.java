import javax.swing.*;
import java.awt.event.*;

class MarvellousLogin implements ActionListener
{
    //characteristic
    JFrame fobj;
    JButton bobj;
    JTextField tobj,nobj;
    JLabel Userlabel ,Passlabel,Resultlabel;

    public MarvellousLogin(String title,int width,int height)
    {
        fobj = new JFrame("Fil From");
        
        Userlabel = new JLabel ("Mobile No");
        Userlabel.setBounds(50,50,100,30);

        tobj = new JTextField();
        tobj.setBounds(150,50,250,30);

        Passlabel = new JLabel("Email ID");
        Passlabel.setBounds(50,100,100,30);
    
        nobj = new JTextField();
        nobj.setBounds(150,100,250,30);
       
       bobj = new JButton("Submit");
       bobj.setBounds(150,150,100,30);

       Resultlabel = new JLabel("");
       Resultlabel.setBounds(150,200,250,30);


       fobj.add(bobj);
       fobj.add(tobj);
       fobj.add(nobj);
       fobj.add(Userlabel);
       fobj.add(Passlabel);
       fobj.add(Resultlabel);

       bobj.addActionListener(this);

       fobj.setLayout(null);
       fobj.setSize(width,height);
        
        fobj.setVisible(true);
        fobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public void actionPerformed(ActionEvent aobj)
    {     
        Resultlabel.setText("Submit your From");
    }
}

class Task1
{
    public static void main(String A[])
    {
    MarvellousLogin mobj = new MarvellousLogin("Login",500,300);
    }
}