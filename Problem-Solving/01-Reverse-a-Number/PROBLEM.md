# Problem 01: Reverse a Number

**Difficulty:** Easy  
**Language:** Java  
**Topics:** While loop, arithmetic operators

## Problem Statement

Given an integer, reverse its digits and print the reversed number.

## Examples

### Example 1

```text
Input: 12345
Output: 54321
```

### Example 2

```text
Input: 987
Output: 789
```

### Example 3

```text
Input: 1200
Output: 21
```

## Constraints

- Do not convert the number into a `String`.
- Do not use built-in reverse methods.
- Use a `while` loop.
- Use the remainder (`%`) and integer division (`/`) operators.
- Assume the input is a non-negative integer for this first version.
- Consider integer overflow when designing your solution.

## Expected Input / Output

Read one integer from standard input and print its reversed digits as an integer. Leading zeroes in the reversed representation are naturally omitted.

## Your Task

Implement the solution in a Java class named `ReverseNumber`.

## Think Before Coding

1. How can you extract the last digit of a number?
2. How can you remove that digit from the original number?
3. How can you append the extracted digit to the reversed number?

## Test Cases

| Input | Expected output |
|---:|---:|
| 12345 | 54321 |
| 987 | 789 |
| 1200 | 21 |
| 7 | 7 |
| 0 | 0 |
| 1001 | 1001 |

## Completion Checklist

- [ ] Implement the Java solution.
- [ ] Test all sample and edge cases.
- [ ] Explain the logic in your own words.
- [ ] Record time and space complexity.
