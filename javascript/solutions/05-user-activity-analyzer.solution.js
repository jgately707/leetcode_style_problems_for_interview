function analyzeUserActivity(events) {
  const result = {
    counts: {},
    mostFrequent: null
  };

  if (!Array.isArray(events) || events.length === 0) {
    return result;
  }

  for (const event of events) {
    if (!event || typeof event.type !== "string") {
      continue;
    }

    const normalizedType = event.type.trim().toLowerCase();

    if (normalizedType === "") {
      continue;
    }

    result.counts[normalizedType] = (result.counts[normalizedType] || 0) + 1;
  }

  for (const type of Object.keys(result.counts)) {
    if (result.mostFrequent === null) {
      result.mostFrequent = type;
      continue;
    }

    const currentCount = result.counts[type];
    const bestCount = result.counts[result.mostFrequent];

    if (currentCount > bestCount || (currentCount === bestCount && type < result.mostFrequent)) {
      result.mostFrequent = type;
    }
  }

  return result;
}

module.exports = { analyzeUserActivity };

