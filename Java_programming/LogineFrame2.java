import javax.swing.*;
import java.awt.event.*;

class MarvollusLogine
{
    public MarvollusLogine (String title,int width,int height)
    {
        JFrame fobj = new JFrame(title);
        fobj.setSize(width,height);
        fobj.setVisible(true);
        fobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
}

class LogineFrame2
{
    public static void main(String A[])
    {
    MarvollusLogine mobj = new MarvollusLogine("Logine",500,300);
    }
}