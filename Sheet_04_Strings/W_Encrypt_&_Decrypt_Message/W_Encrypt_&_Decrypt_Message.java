/*
 * Problem: W. Encrypt & Decrypt Message
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/W
 * Language: Java 21
 */
import java.util.Scanner;

public class sw {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n=s.nextInt();
        String str = s.next(); 
        
        
        StringBuilder sb = new StringBuilder(str);

        String Key = "PgEfTYaWGHjDAmxQqFLRpCJBownyUKZXkbvzIdshurMilNSVOtec#@_!=.+-*/";
        
        String Original = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

        for(int i=0;i<str.length();i++){

            if(n==1){

                char ch = str.charAt(i);
                int index = Original.indexOf(ch);
                    System.out.print(Key.charAt(index));

            }
            else {
                char chh = str.charAt(i);
                int index = Key.indexOf(chh);
                System.out.print(Original.charAt(index));   
            }

           
        } 
        
    }
}

