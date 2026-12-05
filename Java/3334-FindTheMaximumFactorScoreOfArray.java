3334. Find the Maximum Factor Score of Array
Medium
Topics
premium lock icon
Companies
Hint
You are given an integer array nums.

The factor score of an array is defined as the product of the LCM and GCD of all elements of that array.

Return the maximum factor score of nums after removing at most one element from it.

Note that both the LCM and GCD of a single number are the number itself, and the factor score of an empty array is 0.

 

Example 1:

Input: nums = [2,4,8,16]

Output: 64

Explanation:

On removing 2, the GCD of the rest of the elements is 4 while the LCM is 16, which gives a maximum factor score of 4 * 16 = 64.

Example 2:

Input: nums = [1,2,3,4,5]

Output: 60

Explanation:

The maximum factor score of 60 can be obtained without removing any elements.

Example 3:

Input: nums = [3]

Output: 9

 

Constraints:

1 <= nums.length <= 100
1 <= nums[i] <= 30
 

Seen this question in a real interview before?
1/6
Yes
No
Accepted
25,781/62.2K
Acceptance Rate
41.4%
Topics
icon
Companies
Hint 1
Hint 2
Similar Questions
Discussion (17)


Choose a type



Copyright © 2026 LeetCode. All rights reserved.
