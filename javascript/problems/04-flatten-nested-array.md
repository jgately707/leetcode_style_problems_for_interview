# 04. Flatten Nested Array

## Prompt

Given a nested array `values`, return a new array with all nested arrays flattened completely.

Preserve the original left-to-right order of all non-array values.

If the input is not an array, return an empty array.

## Example

- Input: `[1, [2, [3, 4], 5], 6]`
- Output: `[1, 2, 3, 4, 5, 6]`

## Constraints

- nesting can be multiple levels deep
- arrays may contain empty arrays
- values can include `null`, booleans, numbers, and strings

## Hint

A recursive helper is the cleanest way to visit every nested array in order.

