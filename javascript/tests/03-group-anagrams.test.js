const { groupAnagrams } =
  process.env.SOLUTION_MODE === "true"
    ? require("../solutions/03-group-anagrams.solution")
    : require("../src/03-group-anagrams");

describe("03 - Group Anagrams", () => {
  test("groups a standard set of anagrams", () => {
    expect(groupAnagrams(["eat", "tea", "tan", "ate", "nat", "bat"])).toEqual([
      ["eat", "tea", "ate"],
      ["tan", "nat"],
      ["bat"]
    ]);
  });

  test("returns an empty array for empty input", () => {
    expect(groupAnagrams([])).toEqual([]);
  });

  test("returns one group for a single word", () => {
    expect(groupAnagrams(["solo"])).toEqual([["solo"]]);
  });

  test("keeps repeated values in the same group", () => {
    expect(groupAnagrams(["ab", "ba", "ab"])).toEqual([["ab", "ba", "ab"]]);
  });

  test("ignores non-string items", () => {
    expect(groupAnagrams(["abc", 123, "bca", null])).toEqual([["abc", "bca"]]);
  });

  test("treats uppercase and lowercase letters as different", () => {
    expect(groupAnagrams(["Ab", "bA", "ba"])).toEqual([
      ["Ab", "bA"],
      ["ba"]
    ]);
  });

  test("returns an empty array for invalid input", () => {
    expect(groupAnagrams(null)).toEqual([]);
  });
});

