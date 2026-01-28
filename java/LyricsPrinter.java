public class LyricsPrinter
{
    public static void PrintLyrics() throws InterruptedException
    {
        String[] Lyrics = {
            "Haathon ko sambhale mere haathon mein",
            "Kaise Haathon ko sambhale mere Haathon mein",
            "Jab tak neend na aaye ,Inn Lakeeron mein..",
            "Baatein ho........",
            "Haaye"
        
        };
        double[] delays = {1.0,0.1,1.12,0.9,0.8};
        System.out.println("Arz kya hai......\n");
        Thread.sleep(1400);

        for(int i = 0 ; i < Lyrics.length; i++)
        {
          String line = Lyrics[i];
          
          for(char ch:line.toCharArray())
          {
             System.out.print(ch);
             Thread.sleep(100);
          
          }
          System.out.println();
          Thread.sleep((long)(delays[i]*1000));

        }
    }

    public static void main (String [] args)
    {
        try
        {
            PrintLyrics();
        }
        catch(InterruptedException e)
        {
          e.printStackTrace();
        }
    }
}
