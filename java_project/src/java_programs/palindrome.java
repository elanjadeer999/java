package java_programs;

public class palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int r,sum=0,temp;
int n= 456;
temp=n;
while(n>0) {
	r=n%10;
sum=(sum*10)+r;
n=n/10;
}
if(temp==sum)
	System.out.println("palindrome");
else
	System.out.println("not a  pallindrome");
	}

}
