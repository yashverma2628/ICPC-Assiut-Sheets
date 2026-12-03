/*
 * Problem: L. String Functions
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/L
 * Language: Java 21
 */
import java.util.Arrays;
import java.util.Scanner;
 
public class sL {
 
    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);
        
 
        int n = s.nextInt();
        int m = s.nextInt();
        
        StringBuilder st = new StringBuilder(s.next());
 
        while(m>0){
 
            String a = s.next();
            
            if(a.equals("substr")){
                    int l = s.nextInt();
                int r = s.nextInt();
                int p = Math.min(l, r);
                int q = Math.max(l, r);
                
                    String b = st.substring(p-1, q);
                    System.out.println(b);
                }
 
            else if(a.equals("pop_back")){ st.deleteCharAt(st.length()-1);}
 
            else if(a.equals("sort")){
                int l = s.nextInt();
                int r = s.nextInt();
                int p = Math.min(l, r);
                int q = Math.max(l, r);
                char[] arr = st.substring(p - 1, q).toCharArray();
                Arrays.sort(arr);
                st.replace(p - 1, q, new String(arr));
                
            }
 
            else if(a.equals("back")){ System.out.println(st.charAt(st.length()-1)); }
            
            else if(a.equals("front")){ System.out.println(st.charAt(0)); }  
            
            else if(a.equals("print")){  int pos = s.nextInt(); System.out.println(st.charAt(pos-1)); }  
            
            else if(a.equals("push_back")){  st.append(s.next().charAt(0)); } 
            
            else if(a.equals("reverse")){ 
                
                int l = s.nextInt();
                int r = s.nextInt();
                int p = Math.min(l, r);
                int q = Math.max(l, r);
                String sub = new StringBuilder(st.substring(p -1, q)).reverse().toString();
                st.replace(p -1, q, sub);
                
 
            }
            m--;
    }
 
      
        
 
 
    }
}