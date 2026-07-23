//find the missing number in an array
import java.util.*;
class MissingNum{
	public static void main(String[] args) {
		int[] arr={1,3,4,5};
		int n=5;

		HashSet<Integer> set=new HashSet<>();
		for(int i=0;i<=arr.length-1;i++){
			set.add(arr[i]);
		}
		for(int i=1;i<n;i++){
			if(!set.contains(i)){
				System.out.println("Missing number are: "+i);

		}
		}
	}
}