package AssigmentLinearAndBinarySearching;

import java.util.Scanner;

public class BinarySearch {
    public static <T extends Comparable<T>> int binarySearch(T[] data, T target) {

        int low = 0;
        int high = data.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (target.compareTo(data[mid]) == 0) {
                return mid;
            }

            else if (target.compareTo(data[mid]) > 0) {
                low = mid + 1;
            }

            else {
                high = mid - 1;
            }
        }

        return -1;
    }
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Integer[] ports = {
                21, 22, 25, 53, 80,
                110, 143, 443, 3306
        };

        System.out.print("Enter port number: ");
        Integer target = input.nextInt();

        int result = binarySearch(ports, target);

        if (result != -1) {

            System.out.println("\nPort found!");
            System.out.println("Port Number: " + target);
            System.out.println("Position: " + (result + 1));

        }

        else {
            System.out.println("Port not found");
        }

    }
}
