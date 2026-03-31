# 02. Valid Palindrome

## Prompt

Given a string `text`, return `true` if it reads the same forward and backward after removing non-alphanumeric characters and ignoring letter casing.

Return `false` when the input is `null`.

## Example

- Input: `"A man, a plan, a canal: Panama"`
- Output: `true`

## Constraints

- `text` can contain spaces, punctuation, numbers, and mixed letter casing
- an empty string should count as a valid palindrome

## Hint

Use two pointers. Move each pointer inward until it lands on a letter or digit, then compare the normalized characters.

