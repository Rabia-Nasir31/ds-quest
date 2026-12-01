class TrieNode {
    Map<Character, TrieNode> next = new HashMap<>();
    int tokenId = -1;                         // >= 0 if a token ends here
}

// Greedy longest-match tokenization, like simple subword tokenizers
List<Integer> tokenize(TrieNode root, String text) {
    List<Integer> ids = new ArrayList<>();
    int i = 0;
    while (i < text.length()) {
        TrieNode cur = root;
        int bestId = -1, bestEnd = i;
        for (int j = i; j < text.length(); j++) {
            cur = cur.next.get(text.charAt(j));
            if (cur == null) break;
            if (cur.tokenId >= 0) { bestId = cur.tokenId; bestEnd = j + 1; }
        }
        if (bestId < 0) { ids.add(UNKNOWN); i++; }    // no token matched
        else { ids.add(bestId); i = bestEnd; }
    }
    return ids;
}
