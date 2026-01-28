import java.util.*;
import java.io.*;
import java.net.*;


class AdditionSever3
{
    public static void main(String a[]) throws Exception
    {
      System .out.println("Server is running");
      ServerSocket ssobj = new ServerSocket(2100);
      System.out.println("Server is waiting at portno 2100");
      Socket sobj = ssobj.accept();
      System.out.println("client request arrives and accepted by the server");
      DataInputStream diobj = new DataInputStream(sobj.getInputStream());
      DataOutputStream doobj = new DataOutputStream(sobj.getOutputStream());

      int no1 = 0,no2 = 0;

      no1 = diobj.readInt();
      no2 = diobj.readInt();

      int sum = no1 + no2;

      doobj.writeInt(sum);


       sobj.close();
       ssobj.close();
       System.out.println("server Application trminated...");
    }
}