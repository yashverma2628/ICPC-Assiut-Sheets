/*
 * Problem: U. New Words
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/U
 * Language: Java 21
 */
import java.util.Scanner;

public class su {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String str = s.next();
        
        
        StringBuilder sb = new StringBuilder(str);
        int[] arr = new int[5];


        
        for (int i = 0; i < str.length(); i++) {

           if(sb.charAt(i)=='e' || sb.charAt(i)=='E'){arr[0]++; }
           else if(sb.charAt(i)=='g' || sb.charAt(i)=='G'){arr[1]++; }
           else if(sb.charAt(i)=='y' || sb.charAt(i)=='Y'){arr[2]++; }
           else if(sb.charAt(i)=='p' || sb.charAt(i)=='P'){arr[3]++; }
           else if(sb.charAt(i)=='t' || sb.charAt(i)=='T'){arr[4]++; }
        }

        
        int min = Math.min(arr[0],Math.min(arr[1], Math.min(arr[2], Math.min(arr[3], arr[4]))));
        

         System.out.println(min);

        
        
    }
}
