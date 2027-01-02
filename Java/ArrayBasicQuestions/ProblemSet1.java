package Java.ArrayBasicQuestions;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;

public class ProblemSet1 {

    // Java Array Basic Questions
    // Problem Set 1
    // Question 1: Reverse an array
    public static void reverseArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        System.out.println(Arrays.toString(arr));
    }

    // Question 2: Shift the elements by one position to the right
    // Time Complexity: O(n)
    // Space Complexity: O(1)
    // Approach: Store the last element in a variable, then iterate from the end of
    // the array to the beginning, shifting each element to the right. Finally,
    // place the stored last element at the first position.
    public static void shiftRight(int[] arr) {
        int lastElement = arr[arr.length - 1];
        for (int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = lastElement;
        System.out.println(Arrays.toString(arr));
    }

    // Question 3: Shift the elements by k position
    // Time Complexity: O(n)
    // Space Complexity: O(k)
    // Approach: Store the last k elements in a temporary array, then iterate from
    // the end of the array to the beginning, shifting each element to the right by
    // k positions. Finally, place the stored last k elements at the first k
    // positions in reverse order.
    public static void shiftByK(int[] arr, int k) {
        int[] lastKElements = new int[k];
        int count = 0;
        for (int i = arr.length - 1; i >= arr.length - k; i--) {
            lastKElements[count] = arr[i];
            System.out.println(lastKElements[count]);
            count++;
        }
        for (int i = arr.length - 1; i >= k; i--) {
            arr[i] = arr[i - k];
        }
        for (int i = 0; i < k; i++) {
            arr[i] = lastKElements[k - 1 - i];
        }
        System.out.println(Arrays.toString(arr));

    }

    // Question 4: Find the maximum and minimum element in an array
    // Time Complexity: O(n)
    // Space Complexity: O(1)
    public static void findMaxMin(int[] arr) {
        int max = arr[0];
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("Maximum element: " + max);
        System.out.println("Minimum element: " + min);
    }

    // Question 5: Find the second largest element in an array
    // Time Complexity: O(n)
    // Space Complexity: O(1)
    public static void findSecondLargest(int[] arr) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] > secondLargest && arr[i] != largest) {
                secondLargest = arr[i];
            }
        }
        System.out.println("Second Largest element: " + secondLargest);
    }

    // Question 6: Find the second smallest element in an array
    // Time Complexity: O(n)
    // Space Complexity: O(1)
    public static void findSecondSmallest(int[] arr) {
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < smallest) {
                secondSmallest = smallest;
                smallest = arr[i];
            } else if (arr[i] < secondSmallest && arr[i] != smallest) {
                secondSmallest = arr[i];
            }
        }
        System.out.println("Second Smallest element: " + secondSmallest);
    }


    // Question 7: find the third largest element in an array
    // Time Complexity: O(n)
    // Space Complexity: O(1)
    public static void findThirdLargest(int[] arr) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        int thirdLargest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                thirdLargest = secondLargest;
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] > secondLargest && arr[i] != largest) {
                thirdLargest = secondLargest;
                secondLargest = arr[i];
            } else if (arr[i] > thirdLargest && arr[i] != secondLargest && arr[i] != largest) {
                thirdLargest = arr[i];
            }
        }
        System.out.println("Third Largest element: " + thirdLargest);
    }

    // Question 8: Find the third smallest element in an array
    // Time Complexity: O(n)
    // Space Complexity: O(1)
    public static void findThirdSmallest(int[] arr) {
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        int thirdSmallest = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < smallest) {
                thirdSmallest = secondSmallest;
                secondSmallest = smallest;
                smallest = arr[i];
            } else if (arr[i] < secondSmallest && arr[i] != smallest) {
                thirdSmallest = secondSmallest;
                secondSmallest = arr[i];
            } else if (arr[i] < thirdSmallest && arr[i] != secondSmallest && arr[i] != smallest) {
                thirdSmallest = arr[i];
            }
        }
        System.out.println("Third Smallest element: " + thirdSmallest);
    }

    // Question 9: Find the kth smallest element in an array
    // Time Complexity: O(n log n)
    // Space Complexity: O(1)
    public static void findKthSmallest(int[] arr, int k) {
        Arrays.sort(arr);
        System.out.println(k + "th Smallest element: " + arr[k - 1]);
    }

    // Question 10: Find the kth largest element in an array    
    // Time Complexity: O(n log n)
    // Space Complexity: O(1)
    public static void findKthLargest(int[] arr, int k) {
        Arrays.sort(arr);
        System.out.println(k + "th Largest element: " + arr[arr.length - k]);
    }

    // Question 11: Find the first non-repeating element in an array
    // Time Complexity: O(n)
    // Space Complexity: O(n)
    public static void findFirstNonRepeating(int[] arr) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : arr) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }
        for (int num : arr) {
            if (frequencyMap.get(num) == 1) {
                System.out.println("First non-repeating element: " + num);
                return;
            }
        }
        System.out.println("No non-repeating element found.");
    }

    // Question 12: Find the first repeating element in an array
    // Time Complexity: O(n)
    // Space Complexity: O(n)
    public static void findFirstRepeating(int[] arr) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : arr) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }
        for (int num : arr) {
            if (frequencyMap.get(num) > 1) {
                System.out.println("First repeating element: " + num);
                return;
            }
        }
        System.out.println("No repeating element found.");
    }

    // Question 13: Find the missing number in an array of size n containing numbers from 1 to n
    // Time Complexity: O(n)    
    // Space Complexity: O(1)
    public static void findMissingNumber(int[] arr) {
        int n = arr.length + 1;
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;
        for (int num : arr) {
            actualSum += num;
        }
        System.out.println("Missing number: " + (expectedSum - actualSum));
    }

    // Question 14: Find the duplicate number in an array of size n containing numbers from 1 to n-1
    // Time Complexity: O(n)
    // Space Complexity: O(1)
    public static void findDuplicateNumber(int[] arr) {
        int n = arr.length;
        int expectedSum = (n - 1) * n / 2;
        int actualSum = 0;
        for (int num : arr) {
            actualSum += num;
        }
        System.out.println("Duplicate number: " + (actualSum - expectedSum));
    }

    // Question 15: Find the union of two arrays
    // Time Complexity: O(n + m)  
    // Space Complexity: O(n + m)  
    public static void findUnion(int[] arr1, int[] arr2) {
        Set<Integer> unionSet = new HashSet<>();
        for (int num : arr1) {
            unionSet.add(num);
        }
        for (int num : arr2) {
            unionSet.add(num);
        }
        System.out.println("Union of arrays: " + unionSet);
    }

    // Question 16: Find the intersection of two arrays
    // Time Complexity: O(n + m)
    // Space Complexity: O(n + m)
    public static void findIntersection(int[] arr1, int[] arr2) {
        Set<Integer> intersectionSet = new HashSet<>();
        Set<Integer> arr1Set = new HashSet<>();
        for (int num : arr1) {
            arr1Set.add(num);
        }
        for (int num : arr2) {
            if (arr1Set.contains(num)) {
                intersectionSet.add(num);
            }
        }
        System.out.println("Intersection of arrays: " + intersectionSet);
    }

    // Question 17: Find the maximum product subarray
    // Time Complexity: O(n)
    // Space Complexity: O(1)
    public static void findMaxProductSubarray(int[] arr) {
        int maxProduct = arr[0];
        int minProduct = arr[0];
        int result = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < 0) {
                int temp = maxProduct;
                maxProduct = minProduct;
                minProduct = temp;
            }
            maxProduct = Math.max(arr[i], maxProduct * arr[i]);
            minProduct = Math.min(arr[i], minProduct * arr[i]);
            result = Math.max(result, maxProduct);
        }
        System.out.println("Maximum product subarray: " + result);
    }

    // Question 18: Find the maximum sum subarray (Kadane's Algorithm)
    // Time Complexity: O(n)
    // Space Complexity: O(1)
    public static void findMaxSumSubarray(int[] arr) {
        int maxSum = arr[0];
        int currentSum = arr[0];
        for (int i = 1; i < arr.length; i++) {
            currentSum = Math.max(arr[i], currentSum + arr[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        System.out.println("Maximum sum subarray: " + maxSum);
    }

    // Question 19: Find the maximum and minimum element in an array using a single traversal
    // Time Complexity: O(n)
    // Space Complexity: O(1)
    public static void findMaxMinSingleTraversal(int[] arr) {
        int max = arr[0];
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            } else if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("Maximum element: " + max);
        System.out.println("Minimum element: " + min);
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        // System.out.println("Original Array: " + Arrays.toString(arr));
        // System.out.println("Reversed Array: " + Arrays.toString(reverseArray(arr)));
        // shiftRight(arr);
        // shiftByK(arr, 2);
        // findMaxMin(arr);
        // findSecondSmallest(arr);
        // findSecondLargest(arr);
        findMaxMinSingleTraversal(arr);
        // findThirdLargest(arr);
        findThirdSmallest(arr);
        findKthSmallest(arr, 3);
        findKthLargest(arr, 3);
        int[] arr2 = { 1, 2, 3, 4, 5, 1, 2 };
        findFirstNonRepeating(arr2);
        findFirstRepeating(arr2);
        int[] arr3 = { 1, 2, 4, 5 };
        findMissingNumber(arr3);
        int[] arr4 = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 10 };
        findDuplicateNumber(arr4);
        findUnion(arr, arr4);
        findIntersection(arr, arr4);
        findMaxProductSubarray(arr4);
        findMaxSumSubarray(arr4);
    }
}
