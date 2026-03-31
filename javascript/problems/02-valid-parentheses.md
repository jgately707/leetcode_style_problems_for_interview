# 02. Valid Parentheses

## Prompt

Given a string `text`, return `true` if every bracket is closed by the correct type of bracket and in the correct order.

Valid characters are only `()[]{}`. If the input contains other characters or is not a string, return `false`.

An empty string is valid.

## Example

- Input: `"([]{})"`
- Output: `true`

## Constraints

- bracket order matters
- nested brackets are allowed
- odd-length bracket strings cannot be valid

## Hint

Use a stack. Push opening brackets and pop when you see a closing bracket.

