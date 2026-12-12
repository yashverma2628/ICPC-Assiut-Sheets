/*
 * Problem: S. Search In Matrix
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219774/problem/S
 * Language: Java 21
 */

import java.util.Scanner;

public class S_search_in_matrix{

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        int n= s.nextInt();
        int m = s.nextInt();
        
        int[][] arr = new int[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
            arr[i][j]= s.nextInt();
        }
    }
        
       int t=s.nextInt();

    boolean found = false;
    for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
            if(arr[i][j]==t){found=true; break;}
        }
    }

    if(!found){System.out.println("will take number");}
    else{System.out.println("will not take number");}

        
       
    }
}