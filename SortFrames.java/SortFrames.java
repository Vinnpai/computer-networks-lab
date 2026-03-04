import java.util.*;
import java.io.*;
import java.math.*;

public class SortFrames{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        ArrayList<int[]> frames=new ArrayList<>();
        Random r=new Random();

        System.out.println("enetr no of frames");
        int n=sc.nextInt();
        
        for(int i=0;i<n;i++)
        {
           System.out.println("wnetr the daata of frame"+(i+1));
           int data=sc.nextInt();
           int seqno=r.nextInt(500);
           int[] f={seqno,data};
           frames.add(f);

        }

        System.out.println("before sorting");
        for(int[] f: frames)
        {
            System.out.println(f[0]+":"+f[1]);         
        }

        Collections.sort(frames,(a,b)->Integer.compare(a[0],b[0]));

          System.out.println("after sorting");
        for(int[] f: frames)
        {
            System.out.println(f[0]+":"+f[1]);         
        }
    }
}  