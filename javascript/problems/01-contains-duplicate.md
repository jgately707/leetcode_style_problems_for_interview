# 01. Contains Duplicate

## Prompt

Given an array `values`, return `true` if any value appears at least twice. Otherwise, return `false`.

If the input is not a valid array, return `false`.

## Example

- Input: `[1, 2, 3, 1]`
- Output: `true`

## Constraints

- the array may contain numbers, strings, `null`, `NaN`, or mixed values
- empty arrays and single-element arrays should return `false`

## Hint

Compare the array length with the size of a `Set`, or track seen values as you loop.

