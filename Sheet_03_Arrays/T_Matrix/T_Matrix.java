/*
 * Problem: T. Matrix
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219774/problem/T
 * Language: Java 21
 */

import java.util.Scanner;

public class T_matrix{

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        int n= s.nextInt();
        
        
        int[][] arr = new int[n][n];
        int sum1=0;
        int sum2=0;

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
            arr[i][j]= s.nextInt();
             if(i==j){sum1 = sum1 + arr[i][j]; }
            if(i+j==n-1){sum2 = sum2 + arr[i][j];}
        }
    }
    
    System.out.println(Math.abs(sum1 - sum2));

        
       
    }
}