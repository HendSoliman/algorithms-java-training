# ☕ Java Data Structures & Algorithms Cheat Sheet

A professional reference for Java Collections, Big-O complexities,
common implementation patterns, loop operations, and String handling.

------------------------------------------------------------------------

Data Structure            Access     Search    Insertion   Deletion
  ----------------------- ---------- ---------- ----------- ----------
**Array / ArrayList**      O(1)       O(n)       O(n)        O(n)
**LinkedList**             O(n)       O(n)       O(1)        O(1)
**HashMap / HashSet**      N/A        O(1)       O(1)        O(1)
**TreeSet / TreeMap**    O(log n)   O(log n)   O(log n)    O(log n)
**PriorityQueue**          N/A        O(n)     O(log n)    O(log n)

------------------------------------------------------------------------

# 📦 1. Linear Data Structures

## 🔹 Array (Fixed Size)

**Best for:** Performance, known size, coordinate systems.

``` java
int[] arr = {5, 1, 3};

// Access
int x = arr[1]; // O(1)

// Loop
for (int i = 0; i < arr.length; i++) {
    System.out.println(arr[i]);
}

for (int num : arr) {
    System.out.println(num);
}
```

------------------------------------------------------------------------

## 🔹 ArrayList (Dynamic Array)

``` java
List<Integer> list = new ArrayList<>();
list.add(10); // Amortized O(1)

// Loop
for (int i = 0; i < list.size(); i++) {
    System.out.println(list.get(i));
}

for (Integer val : list) {
    System.out.println(val);
}

list.forEach(System.out::println);
```

------------------------------------------------------------------------

## 🔹 LinkedList (Doubly Linked)

``` java
LinkedList<Integer> ll = new LinkedList<>();
ll.addFirst(5); // O(1)
ll.removeLast(); // O(1)

// Loop
for (Integer val : ll) {
    System.out.println(val);
}
```

------------------------------------------------------------------------

# 🏗️ 2. Stacks & Queues

## 🔹 Deque (Stack & Queue)

``` java
Deque<Integer> stack = new ArrayDeque<>();
stack.push(1);
stack.pop();

Deque<Integer> queue = new ArrayDeque<>();
queue.offer(1);
queue.poll();

// Loop (Queue style)
while (!queue.isEmpty()) {
    System.out.println(queue.poll());
}
```

------------------------------------------------------------------------

## 🔹 PriorityQueue (Heap)

``` java
PriorityQueue<Integer> pq = new PriorityQueue<>();
pq.add(5);
pq.add(1);

// Loop (always sorted removal)
while (!pq.isEmpty()) {
    System.out.println(pq.poll());
}
```

------------------------------------------------------------------------

# 🧩 3. Key-Value & Sets

## 🔹 HashMap

``` java
Map<String, Integer> map = new HashMap<>();
map.put("Java", 17);

// Loop Keys
for (String key : map.keySet()) {
    System.out.println(key);
}

// Loop Values
for (Integer value : map.values()) {
    System.out.println(value);
}

// Loop Entries (Best Practice)
for (Map.Entry<String, Integer> entry : map.entrySet()) {
    System.out.println(entry.getKey() + " -> " + entry.getValue());
}
```

------------------------------------------------------------------------

## 🔹 HashSet

``` java
Set<Integer> set = new HashSet<>();
set.add(1);

// Loop
for (Integer val : set) {
    System.out.println(val);
}
```

------------------------------------------------------------------------

## 🔹 LinkedHashMap (LRU Style)

``` java
LinkedHashMap<Integer, String> lhm =
    new LinkedHashMap<>(16, 0.75f, true);
```

------------------------------------------------------------------------

# 🌳 4. Non-Linear Structures

## 🔹 Binary Tree (Basic Traversals)

``` java
class Node {
    int val;
    Node left, right;
    Node(int x) { val = x; }
}

// Inorder Traversal
void inorder(Node root) {
    if (root == null) return;
    inorder(root.left);
    System.out.println(root.val);
    inorder(root.right);
}
```

------------------------------------------------------------------------

## 🔹 Graph (Adjacency List)

``` java
Map<Integer, List<Integer>> graph = new HashMap<>();
graph.computeIfAbsent(1, k -> new ArrayList<>()).add(2);

// Loop neighbors
for (Integer neighbor : graph.get(1)) {
    System.out.println(neighbor);
}
```

------------------------------------------------------------------------

# 🔤 5. String Operations (Very Important for Interviews)

## 🔹 Basic Operations

``` java
String s = "Java";

int len = s.length();
char c = s.charAt(0);
String sub = s.substring(1, 3);
boolean contains = s.contains("av");
```

------------------------------------------------------------------------

## 🔹 String Comparison

``` java
s.equals("Java");        // Correct
s.equalsIgnoreCase("java");

// Avoid
s == "Java";  // Compares references
```

------------------------------------------------------------------------

## 🔹 StringBuilder (Efficient Concatenation)

``` java
StringBuilder sb = new StringBuilder();

for (int i = 0; i < 5; i++) {
    sb.append(i);
}

String result = sb.toString();
```

------------------------------------------------------------------------

## 🔹 Convert Between Types

``` java
int num = Integer.parseInt("123");
String str = String.valueOf(123);

char[] chars = s.toCharArray();
```

------------------------------------------------------------------------






``` java


class DoubleLinkedList {
    
    Node head;
    Node tail;
    
    public DoubleLinkedList() {
        head = new Node(0, 0);
        tail = new Node(0, 0);
        
        head.next = tail;
        tail.prev = head;
    }
    
    void unlink(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
    
    void addToHead(Node node) {
        node.next = head.next;
        node.prev = head;
        
        head.next.prev = node;
        head.next = node;
    }
    
    void moveToHead(Node node) {
        unlink(node);
        addToHead(node);
    }
    
    Node evict() {
        Node lru = tail.prev;
        if (lru == head) return null;
        unlink(lru);
        return lru;
    }
}


```



