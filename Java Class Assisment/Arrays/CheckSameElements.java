/*// check whether the two array contains a same number
import java.util.Scanner;
import java.util.Arrays;
class CheckSameElements{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] arr1={3,4,5,6,7};
		int[] arr2={3,7,9,2,1};

		if(arr1.length!=arr2.length){
			System.out.println("Arrays are not same");
			return;
		}
		Arrays.sort(arr1);
		Arrays.sort(arr2);

		if(Arrays.equals(arr1,arr2)){
			System.out.println("Arrays contain same number");
		}else{
			System.out.println("Arrays not contain same number");
		}
	}
}*/
import java.util.Scanner;
class CheckSameElements{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] arr1={3,4,5,6,7};
		int[] arr2={3,7,9,2,1};

		for(int i=0;i<=arr1.length-1;i++){
			for(int j=0;j<=arr2.length-1;j++){
				if(arr1[i]==arr2[j]){
					System.out.println("common elements are : " +arr1[i]);
				}
			}
		}
	}
}