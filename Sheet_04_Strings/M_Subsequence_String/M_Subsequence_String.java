/*
 * Problem: M. Subsequence String
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/M
 * Language: Java 21
 */
import java.util.Scanner;
public class sm {

public static void main( String[] args){


Scanner s = new Scanner (System.in);

String n = s.next();


boolean h = false;
boolean e = false;
boolean l1 = false;
boolean l2 = false;
boolean o = false;

for(int i=0;i<n.length();i++){

if(!h){
    if(n.charAt(i)=='h'){ h=true;}
}
else if(!e && h){
    if(n.charAt(i)=='e'){ e=true;}
}
else if(!l1 && h && e){
    if(n.charAt(i)=='l'){ l1=true;}
}
else if(!l2 && h && e && l1){
    if(n.charAt(i)=='l'){ l2=true;}
}
else if(!o && h && e && l1 && l2){
    if(n.charAt(i)=='o'){ o=true;}
}
    

}


if( h && e && l1 && l2 && o){System.out.println("YES");}
else {System.out.println("NO");}



}

}



