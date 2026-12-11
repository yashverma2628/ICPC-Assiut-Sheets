/*
 * Problem: S. Is Triangle
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/223338/problem/S
 * Language: Java 21
 */
import java.util.*;
import java.util.Scanner;

public class S_is_triangle{

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        int n= s.nextInt();
        int m= s.nextInt();
        int o= s.nextInt();

        if(n+m<=o || m+o<=n || o+n<=m){ System.out.println("Invalid"); return;}

        double S = (n+m+o)/2.0000;

        double root = S*(S-n)*(S-m)*(S-o);
        double area = Math.pow(root, 0.5);

        if(area>0){
            System.out.print("Valid");
            System.out.println();
        System.out.printf("%.6f\n", area);
        }
        else {System.out.println("Invalid");}

       
        
       
    }
}