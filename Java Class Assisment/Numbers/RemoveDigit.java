import java.util.Scanner;
class RemoveDigit{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int digit=sc.nextInt();

		String str=Integer.toString(n);
		str=str.replace(String.valueOf(digit),"");
		System.out.println(str);
	}
}