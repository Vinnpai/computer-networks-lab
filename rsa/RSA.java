import java.util.*;
import java.io.*;
import java.math.*;
public class RSA{
 public static void main(String args[])
 {
    Scanner sc=new Scanner(System.in);
      Random r=new Random();
       BigInteger p,q,n,pminus,qminus,phi,e,d;

       p=BigInteger.probablePrime(512,r);
        q=BigInteger.probablePrime(512,r);
        n=p.multiply(q);

        pminus=p.subtract(BigInteger.ONE);
        qminus=q.subtract(BigInteger.ONE);
        phi=pminus.multiply(qminus);

        e=BigInteger.valueOf(65537);
        d=e.modInverse(phi);

        System.out.println("wnter the data");
        String received=sc.next();
        BigInteger data=new BigInteger(received.getBytes());

        BigInteger C=data.modPow(e,n);
         System.out.println("ciper after encryptuon"+C);

BigInteger D=C.modPow(d,n);
String dec=new String(D.toByteArray());
 System.out.println("ciper after deyptuon :"+dec);
 }
}
       