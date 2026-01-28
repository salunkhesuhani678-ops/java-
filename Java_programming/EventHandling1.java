import javax.swing.*;
import java.awt.event.*;

class EventHandling1
{
    public static void main(String A[])
    {
       JFrame fobj = new JFrame("PPA");

       JButton bobj = new JButton("+");
       JButton cobj = new JButton("-");
       JButton dobj = new JButton("*");
       JButton eobj = new JButton("%");

       bobj.setBounds(100,150,50,30);
       cobj.setBounds(150,150,50,30);
       dobj.setBounds(200,150,50,30);
       eobj.setBounds(250,150,50,30);
       bobj.addActionListener (new ActionListener(){
        public void actionPerformed(ActionEvent aobj)
        {
            System.out.println("Button clicked....");
        }
       });
    

       fobj.add(bobj);
       fobj.add(cobj);
       fobj.add(dobj);
       fobj.add(eobj);
       

       fobj.setSize(400,300);

       fobj.setLayout(null);
       
       fobj.setVisible(true);

       fobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}