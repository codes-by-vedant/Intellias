import java.util.*;
import java.util.Scanner;
public class greater{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter First Number:");
        int a=sc.nextInt();
        System.out.println("Enter Second Number:");
        int b=sc.nextInt();
        System.out.println("Enter Third Number:");
        int c=sc.nextInt();

        if(a>b && a>c){
            System.out.println("Number "+ a +"is greater than number amongst all");
             }else if (b>a && b>c){
            System.out.println("Number "+ b +"is greater than number amongst all");
            }else{
                System.out.println("Number "+ c +"is greater than number amongst all");
            }
            sc.close();
        }
    }



