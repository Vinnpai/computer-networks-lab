import java.util.*;
import java.io.*;
public class leakyBucket{
    public static void main(String args[])
    {
         Scanner sc=new Scanner(System.in);
         System.out.println("eneter the buc cap");
         int bucket_capacity=sc.nextInt();
          System.out.println("eneter the output rate");
           int output_rate=sc.nextInt();
             System.out.println("eneter no of pavkets");
           int n=sc.nextInt();
           int[] buff=new int[n];

             System.out.println("eneter packets");
             for(int i=0;i<n;i++)
             {
                buff[i]=sc.nextInt();
             }

             int current_buc=0;
             int sent,received;

             System.out.println("Time\tpacketsize\taccepted\tsent\tremaining");
           for(int i=0;i<n;i++)
           {
             if(buff[i]!=0)
             {
                if(buff[i]+current_buc<bucket_capacity)
                {
                    received=buff[i];
                    current_buc+=buff[i];
                }
                else
                {
                    received=-1;
                }
             }
             else
             {
                received=0;
                
             }


             if(current_buc!=0)
             {
                if(current_buc<output_rate)
                {
                    sent=current_buc;
                    current_buc=0;
                }
                else{
                    sent=output_rate;
                    current_buc-=sent;
                }
               
             }
             else
             {
                sent=0;
             }
    if(received==-1)
    {
        System.out.println((i+1)+"\t"+buff[i]+"\tDropped\t\t"+sent+"\t"+current_buc);
    }
    else{
        System.out.println((i+1)+"\t"+buff[i]+"\t"+received+"\t\t"+sent+"\t"+current_buc);
    }



           }
    }
}