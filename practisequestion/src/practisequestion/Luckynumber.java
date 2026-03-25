package practisequestion;

import java.util.*;

class FrequencySorted {
    public static void main(String[] args) {
        int[] arr = {2, 3, 1, 4, 5, 2, 3, 1};

        // Step 1: Sort the array
        Arrays.sort(arr);

        // Step 2: Traverse and count frequencies
        int count = 1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == arr[i - 1]) {
                count++; // same number, increase count
            } else {
                // print frequency of previous number
                System.out.println(arr[i - 1] + " occurs " + count + " times");
                count = 1; // reset count for new number
            }
        }

        // Step 3: print frequency of last number
        System.out.println(arr[arr.length - 1] + " occurs " + count + " times");
    }
}