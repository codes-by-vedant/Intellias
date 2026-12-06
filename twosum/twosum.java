import java.util.*;
import java.util.Scanner;

public class twosum{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        int arr[]=new int[5];
        System.out.println("Enter 5 Numbers:");
        for(int i=0; i<5; i++){
        arr[i]=sc.nextInt(); 
        }

        System.out.println("Enter Target:");
        int target=sc.nextInt();

        boolean found=false;


        for(int i=0; i<5; i++){
            for(int j=i+1; j<5; j++){
                if(arr[i]+arr[j]==target){
                    System.out.println(arr[i]+ "+" +arr[j]+ "="+target);
                    found=true;
                }
            }
            if(!found){
                System.out.println("No pair found");
            }
        }
        
            sc.close();
        }
    }



