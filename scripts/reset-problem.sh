#!/usr/bin/env bash

set -euo pipefail

if [[ $# -ne 2 ]]; then
  echo "Usage: ./scripts/reset-problem.sh <java|javascript> <01-05>"
  exit 1
fi

language="$1"
number="$(printf "%02d" "$((10#$2))")"

case "$language:$number" in
  java:01)
    cp "java/starter-templates/Problem01TwoSumVariant.java" "java/src/main/java/com/interviewprep/java/Problem01TwoSumVariant.java"
    ;;
  java:02)
    cp "java/starter-templates/Problem02ValidPalindrome.java" "java/src/main/java/com/interviewprep/java/Problem02ValidPalindrome.java"
    ;;
  java:03)
    cp "java/starter-templates/Problem03FirstNonRepeatingCharacter.java" "java/src/main/java/com/interviewprep/java/Problem03FirstNonRepeatingCharacter.java"
    ;;
  java:04)
    cp "java/starter-templates/Problem04MergeOverlappingIntervals.java" "java/src/main/java/com/interviewprep/java/Problem04MergeOverlappingIntervals.java"
    ;;
  java:05)
    cp "java/starter-templates/Problem05TransactionSummaryAggregator.java" "java/src/main/java/com/interviewprep/java/Problem05TransactionSummaryAggregator.java"
    ;;
  javascript:01)
    cp "javascript/starter-templates/01-contains-duplicate.js" "javascript/src/01-contains-duplicate.js"
    ;;
  javascript:02)
    cp "javascript/starter-templates/02-valid-parentheses.js" "javascript/src/02-valid-parentheses.js"
    ;;
  javascript:03)
    cp "javascript/starter-templates/03-group-anagrams.js" "javascript/src/03-group-anagrams.js"
    ;;
  javascript:04)
    cp "javascript/starter-templates/04-flatten-nested-array.js" "javascript/src/04-flatten-nested-array.js"
    ;;
  javascript:05)
    cp "javascript/starter-templates/05-user-activity-analyzer.js" "javascript/src/05-user-activity-analyzer.js"
    ;;
  *)
    echo "Unsupported selection. Use language 'java' or 'javascript' and a number from 01 to 05."
    exit 1
    ;;
esac

echo "Reset $language problem $number to the starter version."

