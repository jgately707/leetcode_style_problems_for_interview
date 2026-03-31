const { isValidParentheses } =
  process.env.SOLUTION_MODE === "true"
    ? require("../solutions/02-valid-parentheses.solution")
    : require("../src/02-valid-parentheses");

describe("02 - Valid Parentheses", () => {
  test("accepts a basic valid bracket string", () => {
    expect(isValidParentheses("()[]{}")).toBe(true);
  });

  test("accepts nested brackets", () => {
    expect(isValidParentheses("([]{})")).toBe(true);
  });

  test("rejects mismatched brackets", () => {
    expect(isValidParentheses("(]")).toBe(false);
  });

  test("rejects incorrect nesting order", () => {
    expect(isValidParentheses("([)]")).toBe(false);
  });

  test("rejects strings that start with a closing bracket", () => {
    expect(isValidParentheses(")(")).toBe(false);
  });

  test("rejects odd-length input", () => {
    expect(isValidParentheses("(")).toBe(false);
  });

  test("treats the empty string as valid", () => {
    expect(isValidParentheses("")).toBe(true);
  });

  test("rejects non-bracket characters", () => {
    expect(isValidParentheses("([]a)")).toBe(false);
  });

  test("returns false for invalid input", () => {
    expect(isValidParentheses(null)).toBe(false);
  });
});

