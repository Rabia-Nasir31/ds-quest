List<LinkedList<Integer>> adj = new ArrayList<>();
for (int i = 0; i < V; i++) adj.add(new LinkedList<>());
adj.get(0).add(1);                           // edge 0–1
adj.get(1).add(0);                           // (both ways if undirected)
