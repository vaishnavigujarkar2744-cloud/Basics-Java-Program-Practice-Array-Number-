import java.util.HashSet;

class Unique {
    public static void main(String[] args) {

        int arr[] = {2, 4, 5, 2, 6, 4, 7, 8, 7};

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }

        System.out.println("Unique elements are:");
        for (int x : set) {
            System.out.print(x + " ");
        }
    }
}