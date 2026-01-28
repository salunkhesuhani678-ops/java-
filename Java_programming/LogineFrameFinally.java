import javax.swing.*;
import java.awt.event.*;

class MarvellousLogin implements ActionListener
{
    //characteristic
    JFrame fobj;
    JButton bobj;
    JTextField tobj;
    JPasswordField pobj;
    JLabel Userlabel ,Passlabel ,Resultlabel;

    public MarvellousLogin(String title,int width,int height)
    {
        fobj = new JFrame("title");
        
        Userlabel = new JLabel ("User Name");
        Userlabel.setBounds(50,50,100,30);

        tobj = new JTextField();
        tobj.setBounds(150,50,150,30);

        Passlabel = new JLabel("Password");
        Passlabel.setBounds(50,100,100,30);
    
        pobj = new JPasswordField();
        pobj.setBounds(150,100,150,30);
       
       bobj = new JButton("Submit");
       bobj.setBounds(150,150,100,30);

       Resultlabel = new JLabel("");
       Resultlabel.setBounds(150,200,250,30);


       fobj.add(bobj);
       fobj.add(tobj);
       fobj.add(pobj);
       fobj.add(Passlabel);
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
        String uname = tobj.getText();
      String pass = pobj.getText();


      if((uname.equals("marvellous"))&&(pass.equals("marvellous123")))
      {
          Resultlabel.setText("login Succefully..");

      }
      else
      {
          Resultlabel.setText("login failed..");
      }
    }
}

class LogineFrameFinally
{
    public static void main(String A[])
    {
    MarvellousLogin mobj = new MarvellousLogin("Login",500,300);
    }
}