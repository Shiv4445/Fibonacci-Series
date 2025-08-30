/**
 * @(#)FIBONICA_SERIES.java
 *
 *
 * @author 
 * @version 1.00 2025/8/30
 */

import java.util.Scanner;

public class FIBONICA_SERIES {

    public static void main(String args[]) {
    	int a,b,c;
    	int temp=0;
    	Scanner sc = new Scanner(System.in);
    	System.out.println("Enter your first number: ");
    	a = sc.nextInt();
    	System.out.println("Enter your second number: ");
    	b = sc.nextInt();
    	System.out.println("Enter your Nth number: ");
    	c = sc.nextInt();
    	temp=a+b;
    	for(int i=3;i<=c;i++)
    	{
    	
    	b=a;
    	a=temp;
    	temp=a+b;
    	System.out.println("Current value of Series is: "+temp);
    	}
    	System.out.println(c+"th value of Fiboncci series is:"+temp);
    	 
    }
    
}