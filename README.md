# Moglix Online Shortlisting Round

## Programming Language
Java

## Problem
Longest Valid Parentheses

## Approach
Used a stack to store indices of opening parentheses.
Whenever a closing parenthesis is encountered:
- Pop the stack.
- If the stack becomes empty, push the current index.
- Otherwise, calculate the current valid substring length.
- Track the maximum length.

## Time Complexity
O(n)

## Space Complexity
O(n)