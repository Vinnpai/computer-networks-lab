import java.util.*;
import java.io.*;
import java.net.*;

public class TCPClient{
    public static void main(String args[])throws Exception
    {
        Socket sock=new Socket("127.0.0.1",3300);

        System.out.println("enetr filename");
        BufferedReader sc=new BufferedReader(new InputStreamReader(System.in));
        String fn=sc.readLine();
  
        OutputStream ostream=sock.getOutputStream();
        PrintWriter pwrite=new PrintWriter(ostream,true);
        pwrite.println(fn);

        InputStream istream=sock.getInputStream();
        BufferedReader sc1=new BufferedReader(new InputStreamReader(istream));
        String str;

        while((str=sc1.readLine())!=null)
        {
            System.out.print(str);
        }

       sc.close();
       sc1.close();
       pwrite.close();
       sock.close(); 
    }
}  
        