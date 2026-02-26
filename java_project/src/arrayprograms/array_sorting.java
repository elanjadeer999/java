package arrayprograms;

import java.util.Scanner;

public class array_sorting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("enter the array size");
int size= sc.nextInt();
int[]arr=new int[size];
 System.out.println("enter the array elements-");
 for(int i=0;i<size;i++)
 {
	 arr[i]=sc.nextInt();
 }
 
 for(int i=0;i<size-1;i++) {
	 for(int j=i+1;j<size;j++)
	 {
		 if(arr[i]>arr[j]) {
			 int temp=arr[i];
			 arr[i]=arr[j];
			 arr[j]=temp;
			
		 }
	 }
 }
 System.out.println("the array in ascending order id-");
 for(int i=0;i<size;i++) {
	 System.out.println(arr[i]+" ");
 }
 System.out.println("the smallest element is -"+arr[0]);
 System.out.println("the largest elemnt is-"+arr[size-1]);
 sc.close();
	}

}
