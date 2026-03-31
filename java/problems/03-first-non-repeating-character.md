# 03. First Non-Repeating Character

## Prompt

Given a string `text`, return the index of the first character that appears exactly once.

Return `-1` if every character repeats or if the input is `null` or empty.

## Example

- Input: `"loveleetcode"`
- Output: `2`

## Constraints

- treat uppercase and lowercase characters as different
- keep the original index positions
- return a single integer result

## Hint

Count how many times each character appears, then scan the string again to find the first character with a count of 1.

