import java.util.*;
import java.io.*;
import java.net.*;

public class TCPServer{
    public static void main(String args[])throws Exception
    {
        ServerSocket sersoc=new ServerSocket(3300);
        System.out.println("serevr ready");
        Socket sock=sersoc.accept();
        System.out.println("connection succesful");

        InputStream istream=sock.getInputStream();
        BufferedReader sc=new BufferedReader(new InputStreamReader(istream));
        String fn=sc.readLine();

          BufferedReader sc1=new BufferedReader(new FileReader(fn));
        OutputStream ostream=sock.getOutputStream();
        PrintWriter pwrite=new PrintWriter(ostream,true);
        String str;

        while((str=sc1.readLine())!=null)
        {
            pwrite.println(str);
        }


        sc.close();
        sc1.close();
        sersoc.close();
        sock.close();
        pwrite.close();
    }
}