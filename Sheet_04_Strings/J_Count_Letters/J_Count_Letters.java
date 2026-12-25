/*
 * Problem: J. Count Letters
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/J
 * Language: Java 21
 */
import java.util.Scanner;
public class sJ {

public static void main( String[] args){


Scanner s = new Scanner (System.in);

String n = s.next();


int[] arr2 = new int[26];

for(int i=0;i<n.length();i++){

    arr2[n.charAt(i)-'a']++;

}

for(int i=0;i<arr2.length;i++){

    if(arr2[i]!=0){
        char ch = (char)(i+97);
    System.out.println( ch + " : " +  arr2[i]);
    }
}



}

}


