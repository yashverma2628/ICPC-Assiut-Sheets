/*
 * Problem: R. Permutation with arrays
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219774/problem/R
 * Language: Java 21
 */

import java.util.Scanner;

public class R_permutations_with_array{

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        int n= s.nextInt();
        
        int[] arr = new int[n];
        int[] arr2 = new int[n];

        for(int i=0;i<n;i++){
            arr[i]= s.nextInt();
        }
          for(int i=0;i<n;i++){
            arr2[i]= s.nextInt();
        }

       boolean swapped;
        for(int i=0;i<n-1;i++){
            swapped = false;
            for(int j=0;j<n-1-i;j++){

               if(arr2[j]>arr2[j+1]){ 

                int temp = arr2[j];
                arr2[j] = arr2[j+1];
                arr2[j+1] = temp;
                swapped = true;
               }
                
            }
            if(!swapped){break;}     
           
        }

        

            
        for(int i=0;i<n-1;i++){
            swapped = false;
            for(int j=0;j<n-1-i;j++){

               if(arr[j]>arr[j+1]){ 

                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;
                swapped = true;
               }
                
            }
            if(!swapped){break;}     
           
        }



        boolean valid=true;
        for(int i=0;i<n;i++){

            if(arr[i]!=arr2[i]){ valid = false ; break;}
        }
        if(valid){ System.out.println("yes");}
        else { System.out.println("no");}


        
       
    }
}