# 03. Group Anagrams

## Prompt

Given an array of words, group together words that are anagrams of each other.

Rules for this version:

- keep the groups in the order their signature first appears
- keep each word in its original order inside the group
- ignore non-string items
- treat uppercase and lowercase letters as different

## Example

- Input: `["eat", "tea", "tan", "ate", "nat", "bat"]`
- Output: `[["eat", "tea", "ate"], ["tan", "nat"], ["bat"]]`

## Constraints

- the input may be empty or invalid
- repeated words should stay in the output

## Hint

Sort the letters of each word to create a normalized key and store groups in a map.

