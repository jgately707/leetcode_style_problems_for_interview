# Interview Practice Sandbox

This repository is a local coding-practice sandbox for technical interview prep.

It includes:

- 5 Java problems with Maven + JUnit
- 5 JavaScript problems with npm + Jest
- beginner-friendly starter stubs in the live `src` folders
- full reference answers in separate `solutions` folders
- strong test coverage with normal, edge, empty, single-item, repeated-value, and boundary cases

The active files in `java/src/main/java` and `javascript/src` are starter files on purpose. Tests will fail until you implement each solution.

## Repo Structure

```text
/
  README.md
  scripts/
    reset-problem.sh
  java/
    pom.xml
    problems/
      01-two-sum-variant.md
      ...
    src/
      main/java/com/interviewprep/java/
      test/java/com/interviewprep/java/
    solutions/
      com/interviewprep/java/solutions/
    starter-templates/
      Problem01TwoSumVariant.java
      ...
  javascript/
    package.json
    problems/
      01-contains-duplicate.md
      ...
    src/
      01-contains-duplicate.js
      ...
    tests/
      01-contains-duplicate.test.js
      ...
    solutions/
      01-contains-duplicate.solution.js
      ...
    starter-templates/
      01-contains-duplicate.js
      ...
```

## Java

### Run All Java Tests

From the repo root:

```bash
cd java
mvn test
```

### Run One Java Problem's Tests

```bash
cd java
mvn -Dtest=Problem01TwoSumVariantTest test
```

Replace `Problem01TwoSumVariantTest` with the test class you want:

- `Problem01TwoSumVariantTest`
- `Problem02ValidPalindromeTest`
- `Problem03FirstNonRepeatingCharacterTest`
- `Problem04MergeOverlappingIntervalsTest`
- `Problem05TransactionSummaryAggregatorTest`

### Optional: Verify the Reference Java Solutions

This is useful if you want to confirm the test suite itself is wired correctly.

```bash
cd java
mvn -DsolutionMode=true test
```

## JavaScript

### Install JavaScript Dependencies

```bash
cd javascript
npm install
```

### Run All JavaScript Tests

```bash
cd javascript
npm test
```

### Run One JavaScript Problem's Tests

```bash
cd javascript
npm test -- 01-contains-duplicate
```

You can swap in any numbered test filename fragment:

- `01-contains-duplicate`
- `02-valid-parentheses`
- `03-group-anagrams`
- `04-flatten-nested-array`
- `05-user-activity-analyzer`

### Optional: Verify the Reference JavaScript Solutions

```bash
cd javascript
SOLUTION_MODE=true npm test
```

## Reset A Problem Back To The Starter Version

From the repo root:

```bash
./scripts/reset-problem.sh java 01
./scripts/reset-problem.sh javascript 03
```

Supported problem numbers are `01` through `05`.

Examples:

- `./scripts/reset-problem.sh java 04`
- `./scripts/reset-problem.sh javascript 05`

## Recommended Study Workflow

1. Pick one problem from `java/problems` or `javascript/problems`.
2. Read the problem statement and examples first.
3. Open the matching starter file in `src` and only edit the marked method or function.
4. Run that single problem's tests until it passes.
5. If you get stuck, compare your work against the matching file in `solutions` only after making a real attempt.
6. Reset the problem with `./scripts/reset-problem.sh` and solve it again from memory a few days later.
7. Once one problem passes, run the full language suite to keep your confidence high.

## Notes

- The numbered filenames are consistent across problem statements, starter files, tests, and reference solutions.
- The `solutions` folders are there for self-checking, but avoid them if you want a more realistic interview-style practice session.
- The tests are intentionally readable so you can learn from the inputs and expected outputs.

