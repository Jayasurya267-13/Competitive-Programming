Problem 1: 
Range Sum Queries

You are given an integer array of size N and Q queries.
For each query, you are given two indices L and R.
Find the sum of array elements from index L to index R (both inclusive).

Input:
5
2 4 6 8 10
3
0 2
1 3
2 4

Output:
12
18
24

Explanation
Array: [2, 4, 6, 8, 10]
- Query 1: 2 + 4 + 6 = 12
- Query 2: 4 + 6 + 8 = 18
- Query 3: 6 + 8 + 10 = 24

Constraints
- 1 ≤ N ≤ 100000
- -10^9 ≤ array[i] ≤ 10^9
Use long because the sum may exceed the int range.

Rules
- Use Java.
- Use class Main and Scanner.
- Do not use nested loops to calculate each query.
- Target complexity:
  - Prefix construction: O(N)
  - Each query: O(1)
  - Total: O(N + Q)

  ---
Problem 2: 
Count Subarrays with Sum K

You are given an integer array of size N and an integer K.
Find the total number of contiguous subarrays whose sum is equal to K.
A subarray must contain continuous elements.

Input:
5
1 2 3 -2 2
3

Output:
4

Explanation
Array: [1, 2, 3, -2, 2]

Target: K = 3

The valid subarrays are:
Subarray	Sum
[1, 2]	3
[3]	3
[3, -2, 2]	3
[2, 3, -2]	3

Constraints
- 1 ≤ N ≤ 100000
- -10^9 ≤ array[i] ≤ 10^9

Rules:
- Use Java.
- Use HashMap.
- Do not use nested loops.
- Do not sort the array.

Expected complexity:
- Time: O(N)
- Extra space: O(1)

---
Problem 3: 
Longest Subarray with Sum K

You are given an array of N integers and a target sum K.
Find the length of the longest contiguous subarray whose sum is equal to K.
If no such subarray exists, print 0.

Input:
6
1 2 1 1 1 2
3

Output:
3

Explanation
1. Calculate the current prefix sum.
2. Check whether prefixSum - K exists.
3. If it exists, calculate the subarray length.
4. Update the maximum length.
5. Store the prefix sum only if it is not already present.

Constraints
- 1 ≤ N ≤ 100000
- -10^9 ≤ array[i] ≤ 10^9

Rules
- Use Java.
- Use HashMap.
- Do not use nested loops.
- Do not sort the array.
- Expected time complexity: O(N) average
---