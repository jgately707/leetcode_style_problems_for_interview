# 01. Two Sum Variant

## Prompt

Given an integer array `numbers` and an integer `target`, return the indices of the two different elements that add up to `target`.

If more than one valid pair exists, return the pair with the smallest second index. If there is still a tie, return the pair with the smallest first index.

If no pair exists, return an empty array.

## Example

- Input: `numbers = [2, 7, 11, 15]`, `target = 9`
- Output: `[0, 1]`

## Constraints

- `numbers` may be `null` or shorter than 2
- values may be negative, zero, or repeated
- you must use two different indices

## Hint

Track values you have already seen in a hash map so you can look up the needed complement in constant time.

