Deque<Character> dq = new ArrayDeque<>();
for (char c : "level".toCharArray()) dq.offerLast(c);
boolean pal = true;
while (dq.size() > 1) {
    if (dq.pollFirst() != dq.pollLast()) { pal = false; break; }
}
// Deque methods: offerFirst, offerLast, pollFirst, pollLast,
//                peekFirst, peekLast  (all O(1))
