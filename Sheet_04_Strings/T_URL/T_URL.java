/*
 * Problem: T. URL
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/T
 * Language: Java 21
 */
import java.util.Scanner;

public class st {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String str = s.nextLine();
        boolean qmark=false;
        boolean username = false;
        boolean test = false;
        StringBuilder sb = new StringBuilder(str);

         for (int i = 0; i < str.length(); i++) {


            if(str.charAt(i)=='?' && !qmark){ qmark=true;  sb.delete(0, i+1); }}
        
        for (int i = 0; i < sb.length(); i++) {


            

            if(qmark && sb.charAt(i)=='='){ sb.setCharAt(i, ':'); sb.insert(i+1, ' '); }
             if(qmark && sb.charAt(i)=='&'){ sb.setCharAt(i, '\n');  }
           
            

        }
        System.out.println(sb);
    }
}
