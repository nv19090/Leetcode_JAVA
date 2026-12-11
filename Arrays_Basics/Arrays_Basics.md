# Arrays Problems
--- 

# 3689 Maximum Total Subarray Value-I

## Problem Statement
Given an integer array `nums` and an integer `k`, find the maximum total value obtainable by taking the difference between the maximum and minimum elements of the array and multiplying it by `k`.

## Approach
1. Traverse the array once to find the minimum element (`mn`) and maximum element (`mx`).
2. Calculate the difference `mx - mn`.
3. Multiply this difference by `k`.
4. Return the result as a `long`.

## Time Complexity
- **O(n)**, where `n` is the size of the array.
- The array is traversed only once.

## Space Complexity
- **O(1)**, as only a constant amount of extra space is used.

---
  
# 3675. Check Good Integer

## Problem Statement
Given an integer `n`, determine whether it is a **good integer**.
A number is considered **good** if the difference between the sum of the squares of its digits and the sum of its digits is at least `50`.
Return `true` if the integer is good; otherwise, return `false`.

## Approach
1. Traverse each digit of the number using modulo (`% 10`) and division (`/ 10`).
2. Calculate:
   * `sum` → Sum of all digits.
   * `sq` → Sum of squares of all digits.
3. Compute the difference `sq - sum`.
4. If the difference is greater than or equal to `50`, return `true`; otherwise, return `false`.

## Time Complexity
* **O(d)**, where `d` is the number of digits in `n`.

## Space Complexity
* **O(1)**, as only a few variables are used.

---

# 485. Max Consecutive Ones

## Problem Statement

Given a binary array `nums`, return the maximum number of consecutive `1`s in the array.

## Approach

### Linear Traversal

1. Initialize two variables:

   * `count` to store the current streak of consecutive `1`s.
   * `mx` to store the maximum streak found so far.
2. Traverse the array from left to right.
3. For each element:

   * If it is `1`, increment `count` and update `mx`.
   * If it is `0`, reset `count` to `0`.
4. After completing the traversal, return `mx`.

Since the array is scanned only once, this approach is both simple and efficient.

**Topic:** Arrays
**Technique Used:** Linear Traversal

## Time Complexity

* O(n)

  * The array is traversed exactly once.

## Space Complexity

* O(1)

  * Only a few extra variables are used.

---

# 1464. Maximum Product of Two Elements in an Array

## Problem Statement

Given an integer array `nums`, choose two different indices `i` and `j` such that:

* `0 <= i, j < nums.length`
* `i != j`

Return the maximum value of:

`(nums[i] - 1) * (nums[j] - 1)`

## Approach

### Linear Traversal

1. Traverse the array once while maintaining:

   * `largest` → the largest element found so far.
   * `slargest` → the second largest element found so far.
2. If the current element is greater than or equal to `largest`:
   * Update `slargest` with the previous `largest`.
   * Update `largest` with the current element.
3. Otherwise, if the current element is greater than `slargest`, update `slargest`.
4. After the traversal, compute and return:

   * `(largest - 1) * (slargest - 1)`.

This approach avoids sorting and finds the answer in a single pass.

**Topic:** Arrays
**Technique Used:** Linear Traversal

## Time Complexity
* **O(n)**

  * The array is traversed exactly once.

## Space Complexity
* **O(1)**

  * Only two variables are used to track the largest and second-largest elements.

---

# 1911. Maximum Alternating Subsequence Sum
  
## Problem Statement

Given an integer array `nums`, return the alternating sum of a subsequence.

The alternating sum of a subsequence is defined as the sum of elements at even indices minus the sum of elements at odd indices in that subsequence.

## Approach

### Linear Traversal

1. Initialize a variable `sum` to store the alternating sum.
2. Traverse the array from left to right.
3. For each element:

   * If its index is even, add it to `sum`.
   * If its index is odd, subtract it from `sum`.
4. Return the final alternating sum.

This approach computes the alternating sum by processing each element exactly once.

**Topic:** Arrays
**Technique Used:** Linear Traversal

> **Note:** The code shown computes the alternating sum of the **entire array**, not the **maximum alternating subsequence sum** required by LeetCode 1911. Therefore, this implementation does **not** solve the official LeetCode problem correctly.

## Time Complexity
* O(n)

  * The array is traversed once.

## Space Complexity
* O(1)

  * Only a few extra variables are used.

---

# 4011_Count_Subarrays_With_Even_Odd_Ratio_I

## Problem Statement

Given an integer array `nums` and two integers `a` and `b`, count the number of subarrays where the ratio between the count of even and odd elements satisfies the required condition.

For each subarray:

* Let `x` be the number of even elements.
* Let `y` be the number of odd elements.

A subarray is considered valid if:

`b × x ≤ a × y`

Return the total number of valid subarrays.

## Approach

### Brute Force

1. Iterate over every possible starting index of a subarray.
2. For each starting index, extend the subarray one element at a time.
3. Maintain:

   * `x` → Number of even elements.
   * `y` → Number of odd elements.
4. After adding each element, check whether:

   * `b * x <= a * y`
5. If the condition is satisfied, increment the answer.
6. Return the total count.

This solution checks every possible subarray while maintaining the counts of even and odd elements incrementally.

**Topic:** Arrays
**Technique Used:** Brute Force

## Time Complexity

* O(n²)

  * Every possible subarray is examined.

## Space Complexity
* O(1)

  * Only a few integer variables are used.

---

# 152. Maximum Product Subarray

## Problem Statement

Given an integer array `nums`, find a subarray that has the largest product, and return the product.

A subarray is a contiguous non-empty sequence of elements within an array.

---

## Approach

### Brute Force

1. Initialize `ans` to `Integer.MIN_VALUE` to store the maximum product found.
2. Use two nested loops to consider every possible starting and ending position of a subarray.
3. For each starting index `i`, initialize `product = 1`.
4. Extend the subarray by moving `j` from `i` to the end of the array.
5. Multiply the current element with `product`.
6. Update `ans` with the maximum product found.
7. Return `ans`.

This approach checks every possible subarray and calculates its product incrementally instead of recalculating the product for each subarray.

**Topic:** Arrays
**Technique Used:** Brute Force

---

## Time Complexity

* O(n²)

  * Two nested loops are used to examine all possible subarrays.

## Space Complexity

* O(1)

  * Only a few variables are used.

---

# 1385. Find the Distance Value Between Two Arrays

## Problem Statement

Given two integer arrays `arr1` and `arr2`, and an integer `d`, return the distance value between the two arrays.

The distance value is the number of elements `arr1[i]` such that there is no element `arr2[j]` satisfying:

`|arr1[i] - arr2[j]| <= d`

## Approach

### Brute Force + Nested Loop

1. Traverse every element of `arr1`.
2. Initialize `count = 1`, assuming the current element satisfies the condition.
3. Traverse every element of `arr2`.
4. Calculate the absolute difference between the current elements.
5. If the difference is less than or equal to `d`:
   - Set `count = 0`.
   - Break the inner loop because the element is invalid.
6. If no element in `arr2` violates the condition, increment `ans`.
7. Return the final answer.

The nested loops compare every element of `arr1` against the elements of `arr2` to determine whether it contributes to the distance value.

## Topic + Technique Used

**Topic:** Arrays

**Technique Used:** Brute Force + Nested Loop + Absolute Difference

## Time Complexity

**O(n × m)**

Where `n` is the length of `arr1` and `m` is the length of `arr2`.

## Space Complexity

**O(1)**

Only a constant number of variables are used.

---

# 73. Set Matrix Zeroes

## Problem Statement
Given an `m x n` matrix, if an element is `0`, set its entire row and column to `0`. Perform the operation in-place.

## Approach
- Create two HashSets: one to store row indices and another to store column indices.
- Traverse the matrix and identify all cells containing `0`.
- Store their row and column indices in the respective HashSets.
- Traverse the matrix again.
- If a cell's row or column index exists in the corresponding HashSet, set that cell to `0`.

## Topic + Technique Used
- **Topic:** Arrays / Matrix
- **Technique:** HashSet and Two-Pass Traversal

## Time Complexity
O(n × m), where n is the number of rows and m is the number of columns. The matrix is traversed twice.

## Space Complexity
O(n + m), for storing the zero-containing row and column indices.
