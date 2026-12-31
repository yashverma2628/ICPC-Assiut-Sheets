/*
 * Problem: V. Replace Word
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/V
 * Language: Java 21
 */
import java.util.Scanner;

public class sv {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String str = s.next();
        
        
        StringBuilder sb = new StringBuilder(str);
        



        while ((sb.indexOf("EGYPT")!=-1)) {
          
            
            int index = sb.indexOf("EGYPT");
            if(index>=0){

                sb.replace(index, index+5, " ");}
        }

        
        
        System.out.println(sb);

        
       
        

       

        
        
    }
}

