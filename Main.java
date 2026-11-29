import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // 1.Write a Java program to test if the first and the last element of an array of integers are same. The length of the array must be greater than or equal to 2 Test Data:
        //array = 50, -20, 0, 30, 40, 60, 10
        //Sample Output: false

        System.out.print("Enter the size of the array of integers: ");
        int size = in.nextInt();

        if (size < 2) {
            System.out.println("Size must be greater than or equal to 2");
        } else {
            int[] nums = new int[size];

            for (int i = 0; i < size; i++) {
                System.out.print("Enter number #" + (i + 1) + ": ");
                int num = in.nextInt();
                nums[i] = num;
            }

            System.out.println("First and last elements are equal? " + (nums[0] == nums[size - 1]));
        }

        // 2.Write a Java program to find the numbers greater than the average of the numbers of a given array.
        //Original Array:
        //[1, 4, 17, 7, 25, 3, 100]
        //Expected Output:
        //The average of the said array is: 22.0 The numbers in the said array that are greater than the average are: 25 100

        int[] arr = {1, 4, 17, 7, 25, 3, 100};

        int sum = 0;
        for (int num : arr) {
            sum += num;
        }

        double avg = (double) sum / arr.length;

        List<Integer> numbersGreaterThanAvg = new ArrayList<>();
        for (int num : arr) {
            if (num > avg) {
                numbersGreaterThanAvg.add(num);
            }
        }

        System.out.println("The average of the said array is: " + avg);
        System.out.println("The numbers in the said array that are greater than the average are: " + numbersGreaterThanAvg);

        // 3.Write a Java program to get the larger value between first and last element of an array of integers.
        //Original Array:
        //[20, 30, 40]
        //Sample Output:
        //Larger value between first and last element: 40

        int[] arr2 = {20, 30, 40};

        int firstValue = arr2[0];
        int lastValue = arr2[arr2.length - 1];
        int largerValue;
        if (firstValue > lastValue) {
            largerValue = firstValue;
        } else {
            largerValue = lastValue;
        }

        System.out.println("Larger value between first and last element: " + largerValue);

        // 4.Write a Java program to swap the first and last elements of an array and create a new array.
        //Original Array:
        //[20, 30, 40]
        //Sample Output:
        //New array after swapping the first and last elements: [40, 30, 20]

        int[] arr3 = {20, 30, 40};

        // Swap the first and last elements
        int temp = arr3[0];
        arr3[0] = arr3[arr3.length - 1];
        arr3[arr3.length - 1] = temp;

        // Creating a new array by copying the values of the old array
        int[] newArr = new int[arr3.length];
        for (int i = 0; i < arr3.length; i++) {
            newArr[i] = arr3[i];
        }

        System.out.println("New array after swapping the first and last elements: " + Arrays.toString(newArr));

        // 5. Write a program that places the odd elements of an array before the even elements.
        //Original Array:
        //[2,3,40,1,5,9,4,10,7]
        //Sample Output:
        //[3,1,5,9,7,2,40,4,10]

        int[] arr4 = {2, 3, 40, 1, 5, 9, 4, 10, 7};

        List<Integer> odds = new ArrayList<>();
        List<Integer> evens = new ArrayList<>();

        for (int num : arr4) {
            if (num % 2 == 0) {
                evens.add(num);
            } else {
                odds.add(num);
            }
        }

        List<Integer> finalResult = new ArrayList<>(odds);
        finalResult.addAll(evens);

        System.out.println(finalResult);

        // 6. Write a program that test the equality of two arrays.
        //[2,3,6,6,4] [2,3,6,6,4]
        //Sample Output: true

        int[] arr5 = {2, 3, 6, 6, 5};
        int[] arr6 = {2, 3, 6, 6, 4};

        boolean equal = true;

        if (arr5.length != arr6.length) {
            equal = false;
        } else {
            for (int i = 0; i < arr5.length; i++) {
                if (arr5[i] != arr6[i]) {
                    equal = false;
                    break;
                }
            }
        }

        System.out.println(equal);
    }
}
