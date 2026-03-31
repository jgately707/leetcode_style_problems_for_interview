function groupAnagrams(words) {
  if (!Array.isArray(words) || words.length === 0) {
    return [];
  }

  const groupsBySignature = new Map();

  for (const word of words) {
    if (typeof word !== "string") {
      continue;
    }

    const signature = word.split("").sort().join("");

    if (!groupsBySignature.has(signature)) {
      groupsBySignature.set(signature, []);
    }

    groupsBySignature.get(signature).push(word);
  }

  return Array.from(groupsBySignature.values());
}

module.exports = { groupAnagrams };

