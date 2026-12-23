# Problem Name
- Array Calculations
## Problem Information

- Platform: Internship
- Difficulty : Easy
- Topic : Array
- Problem Link : N/A
- Date Solved : 13 December 2026

## Problem Statement
Fill an array with numbers entered by the user, then calculate and display the sum, average, largest element, smallest element and sorted values.

- Use a separate method for each calculation.
- Use printf() for aligned output columns.
- Handle an empty array without crashing.

### Example 1

- Input :
   Array size = 5
   Array elements:[12,5,8,20,10]
- Output:
-   Calculation Result
-   Sum         55
-   Average     11.00
-   Largest     20
-   Smallest    5
-   Sorted      [5,8,10,12,20]

- Explanation:
-  Sum = 12 + 5 + 8 + 20 + 10 = 55 
-  Average = 55 / 5 = 11.00
-  Largest element = 20
-  Smallest element = 5
-  The elements are arranged in ascending order.
## Constraints
- The array size must be non-negative.
- Array elements are integers.
- The array may contain positive numbers, negative numbers, zeros and duplicate values.
- The program must handle an empty array.
- The average is displayed up to two decimal places.
- No specific numerical bounds are provided in the original problem.

## Approach
- Use an integer array to store the numbers entered by the user.
- Create separate methods to calculate the sum, average, largest and smallest elements by traversing the array.
- Use nested loops to sort the array in ascending order by comparing elements and swapping them whenever they are in the wrong order.
- Check whether the array is empty before performing any calculations.
- Finally, use printf() to display the results in aligned columns.

## Algorithm
1. Start the program.
2. Read the array size from the user.
3. Check whether the array size is negative or zero.
4. If the size is invalid or the array is empty, display an appropriate message and terminate the program.
5. Create an integer array of the given size
6. Read the array elements using a loop.
7. Calculate the sum by adding all array elements.
8. Calculate the average by dividing the sum by the array length using floating-point division.
9. Find the largest element by comparing each element with the current maximum.
10. Find the smallest element by comparing each element with the current minimum.
11. Sort the array using nested loops and a temporary variable for swapping.
12. Display all the results using printf().
13. End the program.

## Java Solution

[View Java Implementation](Task1_Array_Problem.java)

## Complexity Analysis

- **Time Complexity:**O(n2)
- **Space Complexity:**O(n)

### Explanation

### Time:
- Taking user input requires O(n) time.
- Calculating the sum requires O(n) time.
- Calculating the average requires O(n) time because it calls the sum method.
- Finding the largest element requires O(n) time.
- Finding the smallest element requires O(n) time.
- Sorting using nested loops requires O(n²) time.
- Displaying the sorted array requires O(n) time.

- Overall time complexity:

- O(n² + 6n) = O(n²)

- The sorting operation dominates the overall time complexity.
  
### Space:
- integer array stores n elements, requiring O(n) space.
- Variables such as sum, max, min, i, j and temp require O(1) extra space.
- Sorting is performed in-place without creating an additional array.
 
- Therefore, the total space complexity is O(n), and the auxiliary space complexity is O(1).

## Edge Cases

| Input          | Sum  Average  Largest  Smallest  Sorted  (Expected Output) | Reason                                     |
|----------------|------------------------------------------------------------|--------------------------------------------|
| []             | No Numbers Entered                                         | Array is empty                             |
| [5]            | 5     5.00      5          5        5                      | It checks single element                   |
| [-5,-2,-8,-1]  | -16   -4.00     -1         -8      {-8,-5,-2,-1}           | it checks negative number                  |
| [4,4,4,4]      | 16    4.00      4          4       {4,4,4,4}               | Checks identical elements                  |
| [0,0,0,0]      | 0     0.00      0          0       {0,0,0,0}               | Checks Zero values                         |
| [-5,0,10,-3,8] | 10    2.00      10         -5      {-5,-3,0,8,10}          | Checks mixed positive and negative numbers |




