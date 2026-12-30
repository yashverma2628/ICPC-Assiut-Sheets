/*
 * Problem: Q. Reverse Words
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/Q
 * Language: Java 21
 */

import java.util.Scanner;
 
public class sQ {
 
    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);
        
        String str = s.nextLine();
        int i=0;
        boolean word =false;
        
        int start=0;
        int end =0;
       
        while(i<str.length()){

            char ch = str.charAt(i);
             boolean isword = ((ch<='z' && ch>='a') || (ch>='A' && ch<='Z'));

             if(isword){
                if(!word){
                word = true;
                start =i;
                
             } 
            
            }
            else {
               if (word) {
                    end = i - 1;
                    for (int j = end; j >= start; j--) {
                        System.out.print(str.charAt(j));
                    }
                    word = false;
                }
                System.out.print(ch);
            }

            
           
 i++;
    }
           
        if (word) {
            for (int j = str.length() - 1; j >= start; j--) {
                System.out.print(str.charAt(j));
            }
        }


}
}