/*
 * Problem: D. Positions in array
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219774/problem/D
 * Language: Java 21
 */

import java.util.Scanner;

public class D_position_in_array {
    
    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);
        int n=s.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]= s.nextInt();

        }

        for(int i=0;i<n;i++){
            if(arr[i]<=10){ System.out.println("A[" + i + "] = " + arr[i] );}
            
        }

    }
}
