# 05. User Activity Analyzer

## Prompt

Given a list of user event objects, return:

- `counts`: an object whose keys are event types and whose values are the number of times each event occurred
- `mostFrequent`: the event type with the highest count

Before counting:

- trim whitespace around each event type
- convert each event type to lowercase
- ignore events with a missing, non-string, or blank `type`

If there is a tie for the highest count, return the alphabetically smaller event type.

If the input is empty or invalid, return:

```js
{ counts: {}, mostFrequent: null }
```

## Example

- Input: `[{ type: "Login" }, { type: " click " }, { type: "click" }]`
- Output: `{ counts: { login: 1, click: 2 }, mostFrequent: "click" }`

## Constraints

- the array may contain malformed event objects
- event objects may include extra properties you do not need

## Hint

Count normalized event types in one pass, then scan the totals to find the best candidate.

