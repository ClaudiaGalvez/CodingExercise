# CODING EXERCISES
Coding Exercises for TE-MPE-CB

# Coding Exercise 1
Small Java function that finds duplicated elements in a Stream while keeping the order of their first appearance.

## Example
Input:
["b","a","c","c","e","a","c","d","c","d"]
Output:
["a", "c", "d"]

## How it works
1. Count how many times each element appears using a `HashMap`.
2. Select the elements that appear more than once.
3. Return them as a `Stream`.

## Complexity
Time complexity:  
O(n)
Space complexity:  
O(n)
Where `n` is the number of elements in the input stream.

## Requirements
- Java 17+
