import javax.swing.*;
import java.awt.*;

public class LyricsPrinterGUI extends JFrame
{
    private JTextArea textArea;
    public LyricsPrinterGUI()
    {
      setTitle("Lyrics Typing Effect");
      setSize(600,400);
      setLocationRelativeTo(null);

      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      textArea = new JTextArea();
      textArea.setFont(new Font("consolas",Font.PLAIN,16));
      textArea.setEditable(false);
      textArea.setLineWrap(true);
      textArea.setWrapStyleWord(true);
      

      JScrollPane scrollPane = new JScrollPane(textArea);
      add(scrollPane);
      setVisible(true);
       
       new Thread(() ->{
         try
         {
            PrintLyrics();
         }
         catch(InterruptedException e)
         {
            e.printStackTrace();
         }    
       }).start();
    }
   
    public static void PrintLyrics() throws InterruptedException
    {
        String[] Lyrics = {
            "Haathon ko sambhale mere haathon mein...",
            "Kaise Haathon ko sambhale mere Haathon mein...",
            "Jab tak neend na aaye ,Inn Lakeeron mein...",
            "Baatein ho......",
            "Haaye.."
        
        };
        double[] delays = {1.0,0.1,1.12,0.9,0.8};
        LyricsPrinterGUI obj = new LyricsPrinterGUI();
        obj.appendText("Arz kya hai ?......\n");
        Thread.sleep(1400);

        for(int i = 0 ; i < Lyrics.length; i++)
        {
          String line = Lyrics[i];
          
          for(char ch:line.toCharArray())
          {
             obj.appendText(String.valueOf(ch));
             Thread.sleep(100);
          
          }
          obj.appendText("\n");
          Thread.sleep((long)(delays[i]*1000));

        }
    }
     
     private void appendText(String text)
     {
        SwingUtilities.invokeLater(() -> textArea.append(text));
     }

    public static void main (String [] args)
    {
        new LyricsPrinterGUI();
    
    }

}
