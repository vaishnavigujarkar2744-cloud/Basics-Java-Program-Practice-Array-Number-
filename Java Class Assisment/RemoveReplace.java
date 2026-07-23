import java.util.Scanner;
class RemoveReplace{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the numbers : ");
		int n=sc.nextInt();
		String num=String.valueOf(n);
        
        System.out.println("enter number to remove");
		int removeDigit=sc.nextInt();
		String removeStrDigit=String.valueOf(removeDigit);

		System.out.println("enter number to replace");
		int replaceDigit=sc.nextInt();
		String replaceString=String.valueOf(replaceDigit);
		num=num.replace(removeStrDigit,replaceString);

		System.out.println(Integer.parseInt(num));

	}
}