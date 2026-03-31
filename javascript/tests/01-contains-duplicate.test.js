const { containsDuplicate } =
  process.env.SOLUTION_MODE === "true"
    ? require("../solutions/01-contains-duplicate.solution")
    : require("../src/01-contains-duplicate");

describe("01 - Contains Duplicate", () => {
  test("returns true when a number appears more than once", () => {
    expect(containsDuplicate([1, 2, 3, 1])).toBe(true);
  });

  test("returns false when all values are unique", () => {
    expect(containsDuplicate([1, 2, 3, 4])).toBe(false);
  });

  test("handles repeated strings", () => {
    expect(containsDuplicate(["apple", "banana", "apple"])).toBe(true);
  });

  test("handles repeated null values", () => {
    expect(containsDuplicate([null, null])).toBe(true);
  });

  test("handles repeated NaN values", () => {
    expect(containsDuplicate([NaN, NaN])).toBe(true);
  });

  test("returns false for an empty array", () => {
    expect(containsDuplicate([])).toBe(false);
  });

  test("returns false for a single-element array", () => {
    expect(containsDuplicate([42])).toBe(false);
  });

  test("returns false for invalid input", () => {
    expect(containsDuplicate(null)).toBe(false);
  });
});

