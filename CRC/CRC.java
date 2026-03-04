import java.util.*;
import java.io.*;
public class CRC{
    public static void main(String args[])
    {
         Scanner sc=new Scanner(System.in);
         System.out.println("eneter the data");
         String data=sc.next();
          System.out.println("eneter the polynomial");
         String poly=sc.next();


         String encoded=data+CRC1(data,poly,true);
          System.out.println("encoded data"+encoded);

          System.out.println("eneter the string u got");
         String received=sc.next();

           String decoded=CRC1(received,poly,false);



           int r=Integer.parseInt(decoded,2);
           if(r==0)
           {
            System.out.println("no eror");
           }
           else
           {
             System.out.println("eror");
           }
    }
    public static String CRC1(String data,String poly,boolean en)
    {
        StringBuffer rem=new StringBuffer(data);
        if(en)
        {
            for(int i=0;i<poly.length()-1;i++)
            {
                rem.append("0");
            }
        }
       
       for(int i=0;i<rem.length()-poly.length()+1;i++)
       {
        if(rem.charAt(i)=='1')
        {
            for(int j=0;j<poly.length()-1;j++)
            {
                rem.setCharAt(i+j,rem.charAt(i+j)==poly.charAt(j)?'0':'1');
            }
        }

       }
       return rem.substring(rem.length()-poly.length()+1);
    }






        
    
}