function isValidParentheses(text) {
  if (typeof text !== "string") {
    return false;
  }

  const matchingPairs = {
    ")": "(",
    "]": "[",
    "}": "{"
  };
  const openingBrackets = new Set(["(", "[", "{"]);
  const stack = [];

  for (const character of text) {
    if (openingBrackets.has(character)) {
      stack.push(character);
      continue;
    }

    if (!(character in matchingPairs)) {
      return false;
    }

    if (stack.pop() !== matchingPairs[character]) {
      return false;
    }
  }

  return stack.length === 0;
}

module.exports = { isValidParentheses };

