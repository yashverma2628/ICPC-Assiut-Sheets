/*
 * Problem: N. Max Subsequence
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/N
 * Language: Java 21
 */

import java.util.Scanner;
 
public class sn {
 
    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        String str = s.next();
        int i=0;
        
        int count=0;
        for( i=1;i<n;i++){

            if(str.charAt(i)!=str.charAt(i-1)){
                count++;
            }


        }
    System.out.println(count+1);
}
}