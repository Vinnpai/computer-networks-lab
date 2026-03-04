import java.util.*;
import java.io.*;
public class Bellman{
    public static void main(String args[])
    {
         Scanner sc=new Scanner(System.in);
         System.out.println("enetr number of vertex");
         int n=sc.nextInt();
         int[][] cost=new int[n][n];
          System.out.println("enetr cost matrix");
          for(int i=0;i<n;i++)
          {
            for(int j=0;j<n;j++)
            {
                cost[i][j]=sc.nextInt();
            }
          }
           System.out.println("enetr source matrix");
           int source=sc.nextInt();
           bell(n,cost,source);
    }
    public static void bell(int n, int[][] cost,int source)
    {
        int[] dist=new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[source]=0;

        for(int i=0;i<n-1;i++)
        {
           for(int u=0;u<n;u++)
           {
              for(int v=0;v<n;v++)
              {
                if(dist[u]!=Integer.MAX_VALUE && dist[u]+cost[u][v]<dist[v]&& cost[u][v]!=0)
                {
                    dist[v]=dist[u]+cost[u][v];
                }
              }
           }
        }

        for(int u=0;u<n;u++)
           {
              for(int v=0;v<n;v++)
              {
                if(dist[u]!=Integer.MAX_VALUE && dist[u]+cost[u][v]<dist[v]&& cost[u][v]!=0)
                {
                    System.out.println("negative cycle deteected");
                    return;
                }
              }
           }
 
           for(int i=0;i<n;i++)
           {
            System.out.println(i+":"+dist[i]);
           }
    }


    }
