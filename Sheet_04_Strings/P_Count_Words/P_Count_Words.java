/*
 * Problem: P. Count Words
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/P
 * Language: Java 21
 */

import java.util.Scanner;
 
public class sP {
 
    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);
        
        String str = s.nextLine();
        int i=0;
        boolean word =false;
        int count=0;
        while(i<str.length()){
 
            char ch = str.charAt(i);
            boolean isword = ((ch!='!' && ch!='?' && ch!=',' && ch!='.' && ch!=' '));
            if(isword){
                
                if(!word){
                   
                    count++;
                    word = true;
                }
                
            }

            else {
                    
                    word=false;
                }
            i++;
        
 
 
    }
    System.out.println(count);
}
}