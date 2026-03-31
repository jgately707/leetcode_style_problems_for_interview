# 05. Transaction Summary Aggregator

## Prompt

You are given a list of transactions. Each transaction has a `category` and an `amount`.

Return a map of total amounts by category.

Before grouping:

- trim whitespace around the category
- convert the category to lowercase
- ignore transactions with a `null` or blank category

Amounts can be positive, zero, or negative.

## Example

- Input: `[("Office", 100), (" office ", 50), ("Travel", 20)]`
- Output: `{"office": 150, "travel": 20}`

## Constraints

- the list may be `null` or empty
- repeated categories are common
- negative amounts should still affect the total

## Hint

Loop once through the transactions and accumulate totals in a map using the normalized category as the key.

