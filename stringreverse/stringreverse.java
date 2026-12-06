/* This is a Program to reverse a String */
import java.util.*;
import java.util.Scanner;
public class stringreverse{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String:");
        String s =sc.nextLine();
        
        String reverse="";

        for(int i=s.length()-1; i>=0; i--){
            reverse=reverse+s.charAt(i);
        }
        System.out.println("Reversed String is: "+reverse);
            sc.close();
        }
    }

