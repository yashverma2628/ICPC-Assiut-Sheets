/*
 * Problem: X. Comparison
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/X
 * Language: Java 21
 */
import java.util.Arrays;
import java.util.Scanner;

public class sx {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
       
        String str = s.next(); 
        
        
        StringBuilder sb = new StringBuilder(str);
        String min = str;
       
        for(int i=1;i<str.length();i++){

           String one = sb.substring(0, i);
        //    System.out.println(one);
           String two = sb.substring(i, str.length());
        //    System.out.println(two);
           char[] onee = one.toCharArray();
           char[] twoo = two.toCharArray();
           
           Arrays.sort(onee);
           Arrays.sort(twoo);
           String three = String.valueOf(onee);
        //    System.out.println(three);
           String four =  String.valueOf(twoo);
        //    System.out.println(four);
           String five = three + four;
        //    System.out.println(five);
           
            if(five.compareTo(min)<=0){
                min = five;
            }
           
        } 
        System.out.println(min);
        
    }
}

