/*
 * Problem: C. Replacement
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219774/problem/C
 * Language: Java 21
 */

import java.util.Scanner;

public class C_replacement {
    
    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);
        int n=s.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]= s.nextInt();

        }

        for(int i=0;i<n;i++){
            if(arr[i]<0){arr[i] = 2; System.out.print(arr[i] + " ");}
            else if(arr[i]>0){arr[i] = 1; System.out.print(arr[i] + " ");}
            else {System.out.print(arr[i] + " ");}
        }

    }
}
