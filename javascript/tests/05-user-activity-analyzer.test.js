const { analyzeUserActivity } =
  process.env.SOLUTION_MODE === "true"
    ? require("../solutions/05-user-activity-analyzer.solution")
    : require("../src/05-user-activity-analyzer");

describe("05 - User Activity Analyzer", () => {
  test("returns counts and the most frequent event type", () => {
    const events = [
      { type: "login", userId: "u1" },
      { type: "click", userId: "u1" },
      { type: "click", userId: "u2" },
      { type: "logout", userId: "u1" }
    ];

    expect(analyzeUserActivity(events)).toEqual({
      counts: {
        login: 1,
        click: 2,
        logout: 1
      },
      mostFrequent: "click"
    });
  });

  test("normalizes casing and extra whitespace", () => {
    const events = [
      { type: " View " },
      { type: "view" },
      { type: "VIEW" }
    ];

    expect(analyzeUserActivity(events)).toEqual({
      counts: {
        view: 3
      },
      mostFrequent: "view"
    });
  });

  test("ignores invalid events", () => {
    const events = [
      { type: "click" },
      { wrongKey: "click" },
      null,
      { type: "   " }
    ];

    expect(analyzeUserActivity(events)).toEqual({
      counts: {
        click: 1
      },
      mostFrequent: "click"
    });
  });

  test("breaks ties alphabetically", () => {
    const events = [
      { type: "purchase" },
      { type: "signup" },
      { type: "signup" },
      { type: "purchase" }
    ];

    expect(analyzeUserActivity(events)).toEqual({
      counts: {
        purchase: 2,
        signup: 2
      },
      mostFrequent: "purchase"
    });
  });

  test("handles a single valid event", () => {
    expect(analyzeUserActivity([{ type: "login" }])).toEqual({
      counts: {
        login: 1
      },
      mostFrequent: "login"
    });
  });

  test("returns an empty result for an empty array", () => {
    expect(analyzeUserActivity([])).toEqual({
      counts: {},
      mostFrequent: null
    });
  });

  test("returns an empty result for invalid input", () => {
    expect(analyzeUserActivity(null)).toEqual({
      counts: {},
      mostFrequent: null
    });
  });
});

