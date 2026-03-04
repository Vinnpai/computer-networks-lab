import java.util.*;
import java.io.*;
import java.net.*;

public class UDPServer{
    public static void main(String args[]) throws Exception
    {
          DatagramSocket ser=new DatagramSocket(5454);
          byte[] rd=new byte[1024];
          byte[] sd=new byte[1024];
          System.out.println("server raedy");

          while(true)
          {
            DatagramPacket rp=new DatagramPacket(rd,rd.length);
            ser.receive(rp);

            String sentence=new String(rp.getData());
            System.out.println(sentence);
            String upper=sentence.toUpperCase();

            sd=upper.getBytes();
            InetAddress IPaddress=rp.getAddress();
            int port=rp.getPort();

            DatagramPacket sp=new DatagramPacket(sd,sd.length,IPaddress,port);
            ser.send(sp);

          }
    }
}