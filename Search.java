
public class Search {
    public static void main(String[] args) {

        int arr[] = {10, 30, 50, 20};
        int search = 40;

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == search) {
                System.out.println("Element found at index " + i);
                found = true;
                break;
            }
        }

        if (found == false) {
            System.out.println("Element not found");
        }
    }
}
