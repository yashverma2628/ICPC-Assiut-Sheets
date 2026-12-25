/*
 * Problem: K. I Love strings
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/K
 * Language: Java 21
 */
import java.util.Scanner;
public class sk {

public static void main( String[] args){


Scanner s = new Scanner (System.in);


int p = s.nextInt();

for(int i=0;i<p;i++){


    String n = s.next();
    String m = s.next();

    for(int j=0;j<n.length()+m.length();j++){

        if(j<n.length()){
            System.out.print(n.charAt(j));
        }

         if(j<m.length()){
            System.out.print(m.charAt(j));
        }
    }

    System.out.println();

    }













}

}


