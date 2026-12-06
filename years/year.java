import java.util.*;
import java.util.Scanner;
public class year{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Year:");
        int a=sc.nextInt();
        

        if(a%400==0 || a%4==0 && a%100!=0){
            System.out.println("It is a leap year");
            }else{
                System.out.println("It is not a leap year");
            }
            sc.close();
        }
    }



