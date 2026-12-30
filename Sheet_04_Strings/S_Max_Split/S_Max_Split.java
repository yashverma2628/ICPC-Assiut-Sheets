/*
 * Problem: S. Max Split
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/S
 * Language: Java 21
 */
import java.util.Scanner;

public class ss {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String str = s.next();
        
        int balanced = 0;
        int count = 0;
        int start = 0;
        StringBuilder output = new StringBuilder();


        
        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) == 'L' ) {
                balanced++;
            } else {
                balanced--;
            }
            
            
            if (balanced == 0) {
                count++;
                output.append(str, start, i + 1).append('\n');
                start = i + 1;
            }
        }
        
        System.out.println(count);
        System.out.print(output);
    }
}
