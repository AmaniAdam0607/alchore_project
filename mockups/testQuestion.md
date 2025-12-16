***

# 📡 The Signal Propagation

<span class="tag-badge">Graph</span> <span class="tag-badge">Breadth-First Search</span> <span class="tag-badge">Shortest Path</span>

### Description

You are given a network of `n` nodes, labeled from `1` to `n`. You are also given `times`, a list of travel times as directed edges `times[i] = (u, v, w)`, where `u` is the source node, `v` is the target node, and `w` is the time it takes for a signal to travel from source to target.

We send a signal from a given node `k`. Return the **minimum time** it takes for all the `n` nodes to receive the signal. If it is impossible for all the `n` nodes to receive the signal, return `-1`.

### The Scenario

Imagine a decentralized network of servers. When the master server (node `k`) issues a critical update, it sends a packet to all directly connected servers. Those servers, upon processing the packet, immediately forward it to their connections.

*   The transmission time `w` is strictly positive.
*   A node receives the signal only when the **first** packet arrives; subsequent packets from other routes are ignored for the purpose of the initial "received" timestamp.
*   The network is directed; a cable from A to B does not imply a cable from B to A.

### Visual Example

Consider the following graph topology where `n = 4` and the signal starts at `k = 2`:

```text
       1
  (2) -----> (1)
   |          ^
   | 1        | 1
   v          |
  (3) -----> (4)
       1
```

1.  **T=0:** Node 2 sends signals to Node 1 and Node 3.
2.  **T=1:** Node 1 receives the signal (via 2->1). Node 3 receives the signal (via 2->3).
3.  **T=1:** Node 3 immediately propagates the signal to Node 4.
4.  **T=2:** Node 4 receives the signal (via 2->3->4).

Since the last node (Node 4) received the signal at `T=2`, the answer is `2`.

---

### Examples

**Example 1:**

```java
Input: times = [[2,1,1],[2,3,1],[3,4,1]], n = 4, k = 2
Output: 2
Explanation: 
- Node 1 receives signal at time 1
- Node 3 receives signal at time 1
- Node 4 receives signal at time 2
The maximum of these times is 2.
```

**Example 2:**

```java
Input: times = [[1,2,1]], n = 2, k = 1
Output: 1
```

**Example 3 (Disconnected Graph):**

```java
Input: times = [[1,2,1]], n = 2, k = 2
Output: -1
Explanation: 
The signal starts at node 2. 
Node 1 is unreachable from node 2 because the edge is directed 1 -> 2.
Since not all nodes receive the signal, we return -1.
```

---

### Constraints

*   `1 <= k <= n <= 100`
*   `1 <= times.length <= 6000`
*   `times[i].length == 3`
*   `1 <= u, v <= n`
*   `u != v`
*   `0 <= w <= 100`
*   All the pairs `(u, v)` are **unique** (i.e., no multiple edges between the same two nodes).

### Notes for Implementation

1.  **Graph Representation:** Since `n` is small (`<= 100`), an Adjacency Matrix is acceptable, but an Adjacency List is preferred for scalability.
2.  **Algorithm Choice:** This is a shortest-path problem. Since edge weights are non-negative, **Dijkstra's Algorithm** is the most efficient choice using a Priority Queue. Standard BFS works only if all edge weights `w` are identical (e.g., all 1).
3.  **Edge Case:** Watch out for nodes that are completely isolated from the graph logic (not present in `times` but present in the count `n`).

***

### How to use this for testing:

1.  **UI Stress Test:** The **ASCII Diagram** (the `text` block) is crucial. Check if your CSS for `pre` tags correctly handles the fixed-width font. If it looks like a jumbled mess of characters, your font settings for `var(--font-code)` are not applying to `<pre>` blocks inside the problem panel.
2.  **Scrolling:** The text is long enough that on a 1080p screen, inside a 40% split pane, it should force a vertical scrollbar. Check if the scrollbar looks "Zed-like" (hidden or thin) or default OS style.
3.  **Wrapping:** The **Example 1** Input line is intentionally slightly wide. Check if it wraps to the next line or if it creates an ugly horizontal scrollbar in the problem description area.