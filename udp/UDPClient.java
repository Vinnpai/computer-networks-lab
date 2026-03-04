import java.util.*;
import java.io.*;
import java.net.*;

public class UDPClient{
    public static void main(String args[]) throws Exception
    {
        BufferedReader sc=new BufferedReader(new InputStreamReader(System.in));

            DatagramSocket cli=new DatagramSocket();
          byte[] rd=new byte[1024];
          byte[] sd=new byte[1024];
          System.out.println("client raedy");

          System.out.println("enter fn");
          String fn=sc.readLine();

          sd=fn.getBytes();
          InetAddress IPAddress=InetAddress.getByName("localhost");

          DatagramPacket sp=new DatagramPacket(sd,sd.length,IPAddress,5454);
          cli.send(sp);
           DatagramPacket rp=new DatagramPacket(rd,rd.length);
          cli.receive(rp);

          String result=new String(rp.getData(),0,rp.getLength());

            System.out.println("client recieved "+result);

    }
}  