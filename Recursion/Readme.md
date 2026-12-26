# Recursion Problems Leetcode

---

# 50. Pow(x, n)

## Problem Statement

Implement `pow(x, n)`, which calculates `x` raised to the power `n` (`xⁿ`).

Given a floating-point number `x` and an integer `n`, return `x` raised to the power `n`.

The solution must handle:

* Positive exponents
* Negative exponents
* Zero exponent
* Large values of `n`

## Approach

### Recursion + Binary Exponentiation

Instead of multiplying `x` by itself `n` times, we use **Binary Exponentiation**.

1. Base Case:

   * If `n == 0`, return `1`.

2. Recursively compute:

   * `half = power(x, n / 2)`

3. If `n` is even:

   * `xⁿ = (xⁿᐟ²) × (xⁿᐟ²)`

4. If `n` is odd:

   * `xⁿ = (xⁿᐟ²) × (xⁿᐟ²) × x`

5. For negative powers:

   * Convert `x` to `1/x`
   * Convert `n` to a positive value using a `long` variable to safely handle `Integer.MIN_VALUE`.

This reduces the number of multiplications from **O(n)** to **O(log n)**.

## Time Complexity
* **O(log n)**
* The exponent is halved in every recursive call.

## Space Complexity
* **O(log n)**
* Due to the recursive call stack.

---

# 1295. Find Numbers with Even Number of Digits

## Problem Statement

Given an array `nums` of integers, return how many of them contain an **even number of digits**.

## Approach

## Recursion

1. Traverse each element of the array.
2. For every number, recursively count the number of digits:

   * Base Case:

     * If the number becomes `0`, return the digit count.
   * Recursive Case:

     * Increment the count.
     * Recursively process `n / 10`.
3. Check whether the returned digit count is even.
4. If it is even, increment the answer.
5. Return the total count.

Although this problem is commonly solved using Math or String conversion, this implementation demonstrates how recursion can be used to count the digits of a number.

**Topic:** Arrays, Math
**Technique Used:** Recursion

## Time Complexity
* O(n × d)

  * `n` = number of elements in the array.
  * `d` = number of digits in each number.

Since the number of digits in an integer is small, this is effectively **O(n)**.

## Space Complexity
* O(d)

  * Due to the recursion call stack while counting the digits of a number.

---

# 8. String to Integer (atoi)

## Problem Statement

Implement the `myAtoi(string s)` function, which converts a string to a 32-bit signed integer.

The algorithm for `myAtoi(s)` is as follows:

1. Ignore any leading whitespace.
2. Check for an optional `'+'` or `'-'` sign.
3. Read the digits until a non-digit character is encountered or the end of the string is reached.
4. If no digits are read, return `0`.
5. Clamp the result to the 32-bit signed integer range:

   * `[-2³¹, 2³¹ - 1]`
6. Return the resulting integer.

## Approach

### Recursion + String Parsing

1. Start traversing the string recursively from index `0`.
2. Skip all leading whitespace characters.
3. If a `'+'` or `'-'` is encountered before reading any digit, determine the sign.
4. Recursively process each digit:

   * Convert the character to its numeric value.
   * Update the accumulated number.
5. Before every recursive call, check for integer overflow:

   * If the value exceeds `Integer.MAX_VALUE`, return `Integer.MAX_VALUE`.
   * If the value is less than `Integer.MIN_VALUE`, return `Integer.MIN_VALUE`.
6. Stop recursion when:

   * A non-digit character is encountered.
   * The end of the string is reached.
7. Return the final signed integer.

This implementation uses recursion instead of the common iterative approach to parse the string.

**Topic:** Strings
**Technique Used:** Recursion

## Time Complexity

* O(n), where `n` is the length of the string.

## Space Complexity

* O(n)

  * Due to the recursion call stack in the worst case.

---

# 784. Letter Case Permutation

## Problem Statement
Given a string `s`, return all possible strings formed by changing the case of its letters. Digits remain unchanged.

## Approach
- Use recursion to process the string character by character.
- If the current character is a digit, append it and move to the next index.
- If it is a letter, explore two possibilities:
  - Convert it to lowercase.
  - Convert it to uppercase.
- Use backtracking with `StringBuilder` to remove the previously added character after each recursive call.
- When all characters are processed, add the generated string to the result list.

## Topic + Technique Used
- **Topic:** Recursion
- **Technique:** Backtracking and StringBuilder

## Time Complexity
O(n × 2^L), where n is the length of the string and L is the number of letters. There are 2^L possible permutations, and each requires O(n) time to construct.

## Space Complexity
O(n × 2^L), for storing the generated permutations. The recursion depth and StringBuilder require O(n) auxiliary space.

---

# 78. Subsets

## Problem Statement
Given an integer array `nums` containing unique elements, return all possible subsets (the power set), including the empty subset and the original array.

## Approach
- Use recursion to explore two choices for every element.
- First, exclude the current element and move to the next index.
- Then, include the current element in the `process` list and make a recursive call.
- Use backtracking by removing the last added element after the recursive call.
- When all elements are processed, add a copy of the current subset to the result list.

## Topic + Technique Used
- **Topic:** Recursion
- **Technique:** Backtracking and Include/Exclude Approach

## Time Complexity
O(n × 2^n), where n is the length of the array. There are 2^n subsets, and copying each subset takes O(n) time.

## Space Complexity
O(n × 2^n), for storing all subsets. Auxiliary recursion and temporary subset space require O(n).

---

# 90. Subsets II

## Problem Statement
Given an integer array `nums` that may contain duplicates, return all possible subsets (the power set). The solution must not contain duplicate subsets.

## Approach
- Sort the array to bring duplicate elements together.
- Use recursion and backtracking to generate all possible subsets.
- Add the current `process` list to the result at every recursive call.
- Iterate through the remaining elements and skip duplicates using `if (j > i && nums[j] == nums[j - 1])`.
- Include the current element, make a recursive call, and backtrack by removing the last element.

## Topic + Technique Used
- **Topic:** Recursion
- **Technique:** Backtracking, Sorting, and Duplicate Skipping

## Time Complexity
O(n × 2ⁿ), where n is the length of the array. There can be up to 2ⁿ subsets, and copying each subset takes O(n) time.

## Space Complexity
O(n × 2ⁿ) for storing the result, with O(n) auxiliary space for recursion and the current subset.

---

# 22. Generate Parentheses

## Problem Statement
Given an integer `n`, generate all combinations of `n` pairs of parentheses that are valid and properly closed.

## Approach
- Use recursion and backtracking to generate valid parentheses combinations.
- Maintain counters for opening and closing parentheses.
- Add an opening parenthesis if the number of opening parentheses is less than `n`.
- Add a closing parenthesis only if the number of closing parentheses is less than the number of opening parentheses.
- Once the generated string reaches length `2 * n`, add it to the result.
- Backtrack by removing the last appended character after each recursive call.

## Topic + Technique Used
- **Topic:** Recursion
- **Technique:** Backtracking and Constraint-Based Generation

## Time Complexity
O(n × Cₙ), where Cₙ is the nth Catalan number, representing the number of valid combinations. Each combination takes O(n) time to construct and store.

## Space Complexity
O(n × Cₙ) for storing the result, with O(n) auxiliary space for recursion and the StringBuilder.

---

# 17. Letter Combinations of a Phone Number

## Problem Statement
Given a string `digits` containing digits from 2 to 9, return all possible letter combinations that the number could represent based on the phone keypad mapping.

## Approach
- Use recursion and backtracking to generate all possible letter combinations.
- Maintain a `StringBuilder process` to store the current combination.
- Use a string array to map each digit to its corresponding letters.
- Iterate through all letters mapped to the current digit.
- Append each character to `process` and recursively process the next digit.
- Once all digits are processed, add the generated combination to the result list.
- Backtrack by removing the last appended character using `deleteCharAt()` after each recursive call.

## Topic + Technique Used
- **Topic:** Recursion
- **Technique:** Backtracking and String Generation

## Time Complexity
O(4ⁿ × n), where `n` is the length of the input string. In the worst case, each digit has 4 possible letters, generating up to 4ⁿ combinations, with O(n) time required to construct each combination.

## Space Complexity
O(n) auxiliary space for the recursion stack and StringBuilder, excluding the result list. The result list requires O(n × 4ⁿ) space in the worst case.

---

# 39. Combination Sum

## Problem Statement
Given an array of distinct integers `candidates` and an integer `target`, return all unique combinations of candidates where the chosen numbers sum to `target`.

You may use the same number from `candidates` an unlimited number of times. The combinations can be returned in any order.

## Approach
- Use recursion and backtracking to generate all possible combinations.
- Maintain a `process` list to store the current combination.
- Use two choices at each index:
  - **Include:** Add the current candidate to `process` and recursively call the same index because elements can be reused.
  - **Exclude:** Remove the last added element and recursively move to the next index.
- Maintain a `sum` variable to track the current combination's sum.
- If `sum == target`, add a copy of `process` to the result list.
- If `sum > target` or all candidates are processed, terminate the recursive call.
- Backtrack using `process.remove()` to explore other combinations.

## Topic + Technique Used
- **Topic:** Recursion
- **Technique:** Backtracking and Include-Exclude Pattern

## Time Complexity
O(2^(target/min) × target/min), where `min` is the smallest candidate value. This is an approximate upper-bound representation of the recursion search, excluding result-copying overhead.

## Space Complexity
O(target/min) auxiliary space for the recursion stack and current combination, excluding the result list. The result list requires additional space proportional to the total number of generated combinations.

---

# 40. Combination Sum II

## Problem Statement
Given an array `candidates` of distinct or repeated integers and a target integer `target`, return all unique combinations where the chosen numbers sum to `target`.

Each number in `candidates` may be used only once in each combination. The solution must not contain duplicate combinations.

## Approach
- Use recursion and backtracking with the Include-Exclude pattern.
- Sort the `candidates` array to bring duplicate elements together.
- Maintain a `process` list to store the current combination.
- At each index, make two choices:
  - **Include:** Add the current candidate to `process` and recursively move to the next index (`i + 1`) because each element can be used only once.
  - **Exclude:** Remove the last added element using backtracking.
- Use a `while` loop to skip duplicate elements while making the exclude choice, preventing duplicate combinations.
- If `sum == target`, add a copy of `process` to the result list.
- If `sum > target` or all candidates are processed, terminate the recursive call.

## Topic + Technique Used
- **Topic:** Recursion
- **Technique:** Backtracking, Include-Exclude Pattern and Duplicate Handling

## Time Complexity
O(2ⁿ × n), where `n` is the number of candidates. There can be up to 2ⁿ subsets, and copying a combination into the result can take O(n) time.

## Space Complexity
O(n) auxiliary space for the recursion stack and current combination, excluding the result list. The result list requires additional space proportional to the total number of generated combinations.

---

# 46. Permutations

## Problem Statement
Given an array `nums` of distinct integers, return all possible permutations of the array. You can return the answer in any order.

## Approach
- Use recursion and backtracking to generate all possible permutations.
- Maintain a `process` list to store the current permutation.
- Use a boolean array `used` to track which elements have already been included.
- Iterate through all elements of the array:
  - Skip the element if it is already used.
  - Mark the current element as used.
  - Add the element to `process`.
  - Recursively generate the remaining permutations.
  - Backtrack by removing the last element and marking it as unused.
- When `process.size() == n`, add a copy of the current permutation to the result list.

## Topic + Technique Used
- **Topic:** Recursion
- **Technique:** Backtracking and Permutation Generation using a Visited Array

## Time Complexity
O(n × n!), where `n!` represents the total number of possible permutations and copying each permutation takes O(n) time.

## Space Complexity
O(n) auxiliary space for the recursion stack, `process` list, and `used` array, excluding the result list. The result list requires O(n × n!) space.

---

# 47. Permutations II

## Problem Statement
Given an integer array `nums` that may contain duplicates, return all possible unique permutations in any order.

## Approach
- Use recursion and backtracking to generate all possible unique permutations.
- Sort the `nums` array to bring duplicate elements together.
- Maintain a `process` list to store the current permutation.
- Use a boolean array `used` to track which elements have already been included.
- Iterate through all elements of the array:
  - Skip an element if it is already used.
  - Skip duplicate elements if the previous identical element has not been used in the current recursion path (`!used[i - 1]`).
  - Mark the current element as used and add it to `process`.
  - Recursively generate the remaining permutations.
  - Backtrack by removing the last element and marking it as unused.
- When `process.size() == n`, add a copy of the current permutation to the result list.

## Topic + Technique Used
- **Topic:** Recursion
- **Technique:** Backtracking, Permutation Generation using a Visited Array and Duplicate Handling

## Time Complexity
O(n × n!), where `n!` is the maximum number of permutations. Each permutation takes O(n) time to construct and store. Sorting takes O(n log n).

## Space Complexity
O(n) auxiliary space for the recursion stack, `process` list, and `used` array, excluding the result list. The result list requires O(n × k) space, where `k` is the number of unique permutations.

---

