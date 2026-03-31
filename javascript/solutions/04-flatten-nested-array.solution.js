function flattenNestedArray(values) {
  if (!Array.isArray(values)) {
    return [];
  }

  const flattenedValues = [];

  const visit = (currentValue) => {
    if (Array.isArray(currentValue)) {
      for (const nestedValue of currentValue) {
        visit(nestedValue);
      }
      return;
    }

    flattenedValues.push(currentValue);
  };

  visit(values);
  return flattenedValues;
}

module.exports = { flattenNestedArray };

