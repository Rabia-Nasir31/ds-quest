# DS Quest: Learn Data Structures in Java by Playing

**Live app: https://rabia-nasir31.github.io/ds-quest/**

DS Quest is a free, colourful web app that teaches data structures and algorithms through interactive labs and games. Every structure is built from linked nodes, every step highlights the Java line (or pseudocode line) that runs it, and every lesson tells you the Big-O.

![DS Quest home page](docs/home.png)

## What's inside

25 pages, from your first linked list to P vs NP and the data structures inside AI.

| World | Pages | Games and activities |
|---|---|---|
| Start here | Learning path, Big-O Basics | Loop Lab (count the steps), Guess the Big-O |
| Linear structures | Linked List Lab, List Types (singly, doubly, circular), Stack, Queue, Queue Types | Pointer missions, Josephus game, Pointer Surgery, Bracket Buster, Stack or Queue?, circular queue ring lab, Ring Predictor, deque palindrome checker |
| Hashing | Separate chaining, Hashing Deep Dive | Bucket Guess, open addressing lab (linear, quadratic, double hashing), clustering experiment, **Hash It Yourself** word game |
| Trees & heaps | Tree Basics, BST & AVL, Heap & Priority Queue | Terminology explorer, Tree Hunt, Classify the tree, traversal dry run with call stack, Traversal Trainer, AVL rotations, Heap or Not?, Be the Heap, Index Detective |
| Sorting & searching | Sorting Speedway | Six animated sorts, Sort Race, Binary Search Challenge |
| Graphs | Graph Basics, Pathfinder Arena, Graph Algorithm Arena, P vs NP | Adjacency matrix/list builder, Fill the Matrix, Is it a tree?, BFS & DFS game, BFS/DFS/Dijkstra/A* race, predict-the-next-node mode, 3-Coloring, Traveling Salesperson |
| Beyond | Data Structures in AI, Advanced & Latest | Embedding nearest neighbours, trie tokenizer, Bloom filter, skip list, research from 2024–2025 |
| Practice | Big-O Quiz, Code Puzzles, Interview Prep, Java Library, Cheat Sheet | 64 timed questions, Parsons puzzles, 20 interview problems, java.util internals |

Every page follows the same rhythm: **Learn** (picture + pseudocode) → **Lab** (watch it run) → **Game** (decide yourself) → **Java** (copyable code).

![Pathfinder Arena running A* on a maze](docs/pathfinder.png)

## Java code

All the Java code from the app is in [`java-code/`](java-code), organised by topic:

| Folder | Contents |
|---|---|
| [`01-linked-lists`](java-code/01-linked-lists) | Singly, doubly and circular linked lists, Josephus problem |
| [`02-stacks`](java-code/02-stacks) | Linked stack, balanced brackets |
| [`03-queues`](java-code/03-queues) | Linked queue, circular queue, Queue ADT interface, deque |
| [`04-hashing`](java-code/04-hashing) | Hash map with separate chaining, linear probing with tombstones |
| [`05-trees`](java-code/05-trees) | Binary search tree with traversals, AVL rotations |
| [`06-heaps`](java-code/06-heaps) | Array-based min-heap, PriorityQueue examples |
| [`07-sorting-searching`](java-code/07-sorting-searching) | Bubble, selection, insertion, merge, quick, heap sort, merge sort on a linked list, binary search |
| [`08-graphs`](java-code/08-graphs) | Adjacency matrix and list, BFS, DFS, Dijkstra, Bellman–Ford, Prim, Kruskal, topological sort, Floyd–Warshall, grid BFS/DFS, A* |
| [`09-interview-problems`](java-code/09-interview-problems) | 20 classic problems: reverse list, cycle detection, LRU cache, two sum, course schedule and more |
| [`10-advanced`](java-code/10-advanced) | Bloom filter, union-find, top-k with a heap, trie tokenizer |

The complete classes compile with `javac` (for example `SinglyLinkedList`, `DoublyLinkedList`, `CircularLinkedList`, `LinkedStack`, `LinkedQueue`, `CircularQueue`, `MyHashMap`, `LinearProbingTable`, `BST`, `MinHeap`, `BloomFilter`). The other files are methods meant to be pasted into a class of your own, the way they appear in interviews.

```bash
cd java-code/01-linked-lists
javac SinglyLinkedList.java && java SinglyLinkedList
```

## Run it locally

The whole app is one file with no build step and no server. Download [`index.html`](index.html) and open it in any browser. Progress (XP and levels) is saved in your own browser only.

## Built with

Plain HTML, CSS and JavaScript (no frameworks), inline SVG for every diagram, and Google Fonts. Hosted on GitHub Pages. [`docs/DEPLOY.md`](docs/DEPLOY.md) explains how it was published and added to Google Search Console.

## Author

Made by **Rabia Nasir** ([@Rabia-Nasir31](https://github.com/Rabia-Nasir31)) to help students learn data structures for exams, interviews and beyond.
