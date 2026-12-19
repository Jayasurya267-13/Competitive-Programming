Problem 1: 
First Non-Repeating Character

You are given a string S. Find the first character that appears exactly once in the string.
If every character appears more than once, print -1.

Input:
swiss

Output:
w

Explanation
String: swiss
Character	Frequency
    s	        3
    w	        1
    i	        1
The first character with frequency 1 is w.

Constraints
- 1 ≤ S ≤ 100000
- String contains lowercase English letters.

Rules
- Use Java.
- Use Scanner.
- Use HashMap.
- Do not use nested loops.
- Preserve the original character order.
---
Problem 2: 
Check Whether Two Strings Are Anagrams

You are given two strings S1 and S2. Determine whether they are anagrams of each other.
Two strings are anagrams if they contain exactly the same characters with the same frequencies, regardless of order.

Input:
listen
silent

Output:
YES

Explanation:
- listen contains l, i, s, t, e, n.
- silent contains the same characters.
- Every character has the same frequency.
- Therefore, they are anagrams.

Constraints:
- 1 ≤ length of S1, S2 ≤ 100000
- Strings contain lowercase English letters.
- Both strings must have equal lengths to be anagrams.

Rules:
1. Use Java.
2. Use class Main and Scanner.
3. Don't use sorting.
4. Try to solve it in O(n) time.
5. You can use a HashMap or a frequency array.
6. Print YES if they are anagrams; otherwise, print NO.
---
