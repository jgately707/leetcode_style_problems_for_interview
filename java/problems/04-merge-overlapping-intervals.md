# 04. Merge Overlapping Intervals

## Prompt

Given a list of intervals, merge all intervals that overlap or touch.

Each interval is an integer pair `[start, end]`. If an interval is provided with `start > end`, treat it as `[end, start]` before merging.

Return the merged intervals sorted by start value.

## Example

- Input: `[[1, 3], [2, 6], [8, 10], [15, 18]]`
- Output: `[[1, 6], [8, 10], [15, 18]]`

## Constraints

- the full input may be `null` or empty
- intervals may be unsorted
- touching intervals like `[1, 4]` and `[4, 5]` should merge

## Hint

Normalize the ranges first, sort by start value, and then build a merged result one interval at a time.

