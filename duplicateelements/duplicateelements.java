/* This is a Program to find duplicate elements in a String */
import java.util.*;
import java.util.Scanner;
public class duplicateelements{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int[]arr=new int[5];
        System.out.println("Enter a 5 elements:");
        for(int i=0; i<5; i++){
            arr[i]=sc.nextInt();
        }

        for(int i=0; i<5; i++){
            for(int j=i+1; j<5; j++){
                if(arr[i]==arr[j]){
                    System.out.println(arr[i]);
                }
            }
            
        }
            sc.close();
        }
    }

