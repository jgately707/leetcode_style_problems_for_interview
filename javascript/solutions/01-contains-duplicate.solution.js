function containsDuplicate(values) {
  if (!Array.isArray(values) || values.length < 2) {
    return false;
  }

  return new Set(values).size !== values.length;
}

module.exports = { containsDuplicate };

