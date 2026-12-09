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