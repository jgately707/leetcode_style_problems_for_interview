const { flattenNestedArray } =
  process.env.SOLUTION_MODE === "true"
    ? require("../solutions/04-flatten-nested-array.solution")
    : require("../src/04-flatten-nested-array");

describe("04 - Flatten Nested Array", () => {
  test("flattens a basic nested array", () => {
    expect(flattenNestedArray([1, [2, [3, 4], 5], 6])).toEqual([1, 2, 3, 4, 5, 6]);
  });

  test("returns the same values for an already flat array", () => {
    expect(flattenNestedArray([1, 2, 3])).toEqual([1, 2, 3]);
  });

  test("returns an empty array for empty input", () => {
    expect(flattenNestedArray([])).toEqual([]);
  });

  test("handles deeply nested single values", () => {
    expect(flattenNestedArray([[[[1]]]])).toEqual([1]);
  });

  test("handles repeated values", () => {
    expect(flattenNestedArray([1, [1, [1]], 1])).toEqual([1, 1, 1, 1]);
  });

  test("preserves null, booleans, numbers, and strings", () => {
    expect(flattenNestedArray([null, [false, [0, ""]]])).toEqual([null, false, 0, ""]);
  });

  test("ignores empty nested arrays", () => {
    expect(flattenNestedArray([[], [1, [], [2, []]], 3])).toEqual([1, 2, 3]);
  });

  test("returns an empty array for invalid input", () => {
    expect(flattenNestedArray(null)).toEqual([]);
  });
});

