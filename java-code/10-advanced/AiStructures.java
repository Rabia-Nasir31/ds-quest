// Top-k most likely next tokens with a min-heap of size k: O(V log k)
List<Integer> topK(double[] prob, int k) {
    PriorityQueue<Integer> heap =
        new PriorityQueue<>((a, b) -> Double.compare(prob[a], prob[b]));
    for (int id = 0; id < prob.length; id++) {
        heap.offer(id);
        if (heap.size() > k) heap.poll();        // drop the least likely
    }
    List<Integer> out = new ArrayList<>(heap);
    out.sort((a, b) -> Double.compare(prob[b], prob[a]));
    return out;
}

// Cosine similarity of two embedding vectors: O(d)
double cosine(double[] a, double[] b) {
    double dot = 0, na = 0, nb = 0;
    for (int i = 0; i < a.length; i++) { dot += a[i] * b[i]; na += a[i] * a[i]; nb += b[i] * b[i]; }
    return dot / (Math.sqrt(na) * Math.sqrt(nb));
}
