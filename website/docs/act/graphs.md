# Activity: Graphs

**Learning Objectives:**

- Know the definition of a graph and its components.
- Represent graphs using adjacency matrices.
- Traverse graphs using depth-first search (DFS) and breadth-first search (BFS).

**Time to Complete:** 50 minutes

**Submission:** Submit individual PDF to Canvas

**Instructions:**

<div class="subsection" markdown="1">

For these activities, follow the steps closely. Your goal is to complete all parts of the activity within the time provided.

If a section is hidden behind a "Continue" button, you should make sure that you have completed the previous sections and answered any questions before moving on. <u>Do not skip ahead or reveal any solution until you have completed the previous steps.</u>

</div>

!!! success "Collaboration Encouraged"
    I encourage you to **work with a partner or in a small group** (no more than three) for in-class activities! Feel free to divvy up roles, compare solutions, and learn from each other.

    If the assignment requires you to submit your work, make sure to include the names of all team members in the submission.

{{ question("<b>Your Name(s):</b>") }}

---

## Worksheet

For this activity, there is also a worksheet that you should print out and draw on while solving some of the problems:

* [Graphs Handout](graphs/Graphs_Handout.pdf)

## Part 1: Graph Definitions

(15 min)

<!-- SECTION_START -->

1. This graph illustrates the prerequisite structure for eight CS courses at JMU:

    ```mermaid
    graph TD
        cs149(0 - CS149)
        cs159(1 - CS159)
        cs227(2 - CS227)
        cs240(3 - CS240)
        cs261(4 - CS261)
        cs327(5 - CS327)
        cs330(6 - CS330)
        cs345(7 - CS345)

        cs149-->cs159
        cs159-->cs345
        cs159-->cs240
        cs227-->cs240
        cs227-->cs261
        cs227-->cs327
        cs240-->cs327
    ```

    * Each vertex is a course with an ID. For instance CS149 has ID 0.
    * Notice that some vertices are not connected. This is fine for a graph. Not all vertices need to be connected.

<!-- SECTION_END -->
<!-- SECTION_START -->

2. Answer the following questions about the graph above:
    * {{ question("Is this graph directed or undirected?", 1) }}
    * {{ question("Is this graph cyclic or acyclic?", 1) }}
    * {{ question("Would you describe this graph as 'sparsely' or 'densely' connected?", 1) }}

        ??? solution "Solutions"
            * This graph is **directed** because the edges have a direction (e.g., CS149 -> CS159).
            * This graph is **acyclic** because it does not contain any cycles.
            * This graph is **sparse** because it has fewer edges than the maximum possible number of edges.

<!-- SECTION_END -->
<!-- SECTION_START -->

3. Let's consider the **degree** of vertices, which is the number of edges connected to a vertex.
    * However, in a directed graph, we have two types of degrees: <u>in-degree</u> and <u>out-degree</u>.
        * The **in-degree** of a vertex is the number of edges that *point to* the vertex.
        * The **out-degree** of a vertex is the number of edges that *originate from* the vertex.
    * {{ question("What is the in-degree of CS240?", 1) }}
    * {{ question("What is the out-degree of CS240?", 1) }}

        ??? solution "Solutions"
            * The **in-degree** of CS240 is 2 because CS159 and CS227 have edges pointing to CS240.
            * The **out-degree** of CS240 is 1 because CS240 has an edge originating from it to CS327.

<!-- SECTION_END -->
<!-- SECTION_START -->

4. Now, consider this graph:

    ```mermaid
    graph LR
        A((A))
        B((B))
        C((C))
        D((D))

        A---B
        A---C
        B---D
        C---D
        A---D
        B---C
    ```

5. Answer the following questions about the graph above:
    * {{ question("Is this graph directed or undirected?", 1) }}
    * {{ question("Is this graph fully connected?", 1) }}
    * {{ question("Is this graph cyclic or acyclic?", 1) }}
    * {{ question("How many edges are in this graph?", 1) }}
    * {{ question("Would you describe this graph as sparse or dense?", 1) }}

        ??? solution "Solutions"
            * This graph is **undirected** because the edges do not have a direction.
            * This graph is **fully connected** because every vertex is connected to every other vertex.
            * This graph is **cyclic** because it contains a cycle (e.g., A -> B -> C -> A).
            * This graph has **6 edges**.
            * This graph is **dense**.

<!-- SECTION_END -->
<!-- SECTION_START -->

6. {{ question("What is unique about this graph?") }}
    * Consider the edges between the vertices.

    ??? solution "Solution"
        Every vertex is connected to every other vertex in this graph.

<!-- SECTION_END -->
<!-- SECTION_START -->

7. This is known as a **complete graph**.
    * In a complete graph, every vertex is connected to every other vertex by an edge.
    * It has the maximum number of edges possible for the number of vertices.

8. Note that the **degree** of each vertex in a complete graph is the same.
    * {{ question("What is the degree of each vertex in the graph above?", 1) }}
    * {{ question("Generalize: In a complete graph with n vertices, what is the degree of each vertex?", 1) }}

    ??? solution "Solution"
        * The degree of each vertex in the graph above is 3.
        * In a complete graph with n vertices, the degree of each vertex is n-1.

<!-- SECTION_END -->
<!-- SECTION_START -->

9. A **subgraph** is a subset of the vertices and edges of a graph.
    * For example, this is a subgraph of the complete graph above:

        ```mermaid
        graph LR
            A((A))
            B((B))
            C((C))

            A---B
            B---C
            A---C
        ```

10. A **clique** is a subgraph in which every vertex is connected to every other vertex.
    * The subgraph above is a **clique**.
    * A **clique** is itself a complete graph.

11. Consider this graph:

    ```mermaid
    graph LR
        A((A))
        B((B))
        C((C))
        D((D))

        A---B
        B---C
        C---D
        B---D
    ```

    * {{ question("Does this graph contain a clique? If so, which vertices are in the clique?", 1) }}

        ??? solution "Solution"
            Yes, this graph contains a clique (B, C, D).

<!-- SECTION_END -->
<!-- SECTION_START -->

12. Finally, let's think more about paths. A **path** is a sequence of vertices in which each vertex is connected to the next by an edge.
    * In a path, each vertex is visited only once.
    * For example, in the graph below, a path from A to E is A --> B --> E.

    ```mermaid
    graph LR
        A((A))
        B((B))
        C((C))
        D((D))
        E((E))

        A---B
        B---E
        A---C
        C---D
        D---E
    ```

    * {{ question("What is the length of that path? (count the number of edges)", 1) }}
    * {{ question("What is the length of the longest path from A to E?", 1) }}

        ??? solution "Solutions"
            * The length of the path from A to E is 2.
            * The length of the longest path from A to E is 3. (A --> C --> D --> E)

<!-- SECTION_END -->
<!-- SECTION_START -->

13. A graph can also be **weighted**, meaning that each edge has a value associated with it.
    * For example, consider this weighted graph:

    ```mermaid
    graph LR
        A((A))
        B((B))
        C((C))
        D((D))

        A---|2|B
        A---|3|C
        B---|1|D
        C---|4|D
    ```

    * {{ question("What is the weight of the path from A to D through B?", 1) }}
    * {{ question("What is the weight of the path from A to D through C?", 1) }}

        ??? solution "Solutions"
            * The weight of the path from A to D through B is 3.
            * The weight of the path from A to D through C is 7.

<!-- SECTION_END -->
<!-- SECTION_START -->

14. We use these weights to describe things like distances, costs, or time.
    * For example, in a transportation network, the weights could represent the distance between two locations.
    * In a social network, the weights could represent the strength of a relationship between two people.

15. In this graph, vertices represent cities, and edges represent flights between cities, with the cost of the flight as the weight:

    ```mermaid
    graph LR
        A[Seattle]
        B[Los Angeles]
        C[Denver]
        D[Chicago]
        E[Atlanta]
        F[D.C.]
        
        A---|$100|B
        A---|$100|C
        B---|$200|D
        C---|$100|D
        D---|$200|E
        E---|$100|F
        C---|$500|F
    ```

    * {{ question("What is the cheapest way to fly from Seattle to D.C.?", 1) }}
    * {{ question("How much would it cost?", 1) }}

        ??? solution "Solutions"
            * The cheapest way to fly from Seattle to D.C. is Seattle --> Denver --> Chicago --> Atlanta --> D.C.
                * That's a lot of layovers!
            * It would cost $100 + $100 + $200 + $100 = $500.

<!-- SECTION_END -->

## Part 2: Adjacency Matrices and Lists

(15 min)

<!-- SECTION_START -->

1. Take a look at this undirected graph:

    ```mermaid
    graph LR
        A((A))
        B((B))
        C((C))
        D((D))

        A---B
        A---C
        B---C
        C---D
    ```

2. You can represent this graph using an **adjacency matrix**:

    |       | A   | B   | C   | D   |
    | ----- | --- | --- | --- | --- |
    | **A** | 0   | 1   | 1   | 0   |
    | **B** | 1   | 0   | 1   | 0   |
    | **C** | 1   | 1   | 0   | 1   |
    | **D** | 0   | 0   | 1   | 0   |

3. Take a few minutes to understand how the adjacency matrix is constructed.

    * {{ question("What do the rows and columns represent in the matrix?") }}
    * {{ question("What do the values in the matrix represent (0 vs 1)?") }}

        ??? solution "Solutions"
            * The rows and columns represent the **vertices** in the graph.
            * The values in the matrix represent whether there is an edge between the source and destination vertices.
                * A value of 1 indicates an **edge**, while a value of 0 indicates no edge.

<!-- SECTION_END -->
<!-- SECTION_START -->

4. Now, consider this *directed* graph:

    ```mermaid
    graph LR
        A((A))
        B((B))
        C((C))
        D((D))

        A-->B
        A-->C
        B-->C
        C-->D
    ```

5. You can represent this graph too using an **adjacency matrix**:

    |       | A   | B   | C   | D   |
    | ----- | --- | --- | --- | --- |
    | **A** | 0   | 1   | 1   | 0   |
    | **B** | 0   | 0   | 1   | 0   |
    | **C** | 0   | 0   | 0   | 1   |
    | **D** | 0   | 0   | 0   | 0   |

6. Answer the following questions about the adjacency matrix above:
    * {{ question("What do the rows represent in the matrix?", 1) }}
    * {{ question("What do the columns represent in the matrix?", 1) }}
    * {{ question("What do the values in the matrix represent (0 vs 1)?", 1) }}

        ??? solution "Solutions"
            * The rows represent the **source** vertices.
            * The columns represent the **destination** vertices.
            * The values in the matrix represent whether there is an edge from the source row to the destination column.
                * A value of 1 indicates an **edge**, while a value of 0 indicates no edge.

<!-- SECTION_END -->
<!-- SECTION_START -->

7. We can also represent a graph using an **adjacency list**.
    * An adjacency list is a collection of linked lists. You can think of it as an array of linked lists.
    * Each linked list represents the neighbors or possible destinations of a vertex.

8. For the directed graph above, the adjacency list would look like this:
    
    {{ image("graphs/adjacency_list.png", width="400px") }}

    * {{ question("What is the advantage of using an adjacency list over an adjacency matrix?", 1) }}

        ??? solution "Solution"
            The adjacency list is more space-efficient than the adjacency matrix for sparse graphs.

<!-- SECTION_END -->
<!-- SECTION_START -->

9. Now, consider our prerequisite graph from before:

    ```mermaid
    graph TD
        cs149(0 - CS149)
        cs159(1 - CS159)
        cs227(2 - CS227)
        cs240(3 - CS240)
        cs261(4 - CS261)
        cs327(5 - CS327)
        cs330(6 - CS330)
        cs345(7 - CS345)

        cs149-->cs159
        cs159-->cs345
        cs159-->cs240
        cs227-->cs240
        cs227-->cs261
        cs227-->cs327
        cs240-->cs327
    ```

    * {{ question("What is the adjacency matrix for this graph?", default="|         | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 |\n|---------|---|---|---|---|---|---|---|---|\n|0 (CS149)|   |   |   |   |   |   |   |   |\n|1 (CS159)|   |   |   |   |   |   |   |   |\n|2 (CS227)|   |   |   |   |   |   |   |   |\n|3 (CS240)|   |   |   |   |   |   |   |   |\n|4 (CS261)|   |   |   |   |   |   |   |   |\n|5 (CS327)|   |   |   |   |   |   |   |   |\n|6 (CS330)|   |   |   |   |   |   |   |   |\n|7 (CS345)|   |   |   |   |   |   |   |   |", code=True) }}

        * You can **leave cells blank** instead of marking them as 0.

    ??? solution "Solutions"
        **Adjacency Matrix: (First row and column are for clarity.  They would not be stored in memory)**

        |             | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 |
        |-------------|---|---|---|---|---|---|---|---|
        |**0 (CS149)**|   | 1 |   |   |   |   |   |   |
        |**1 (CS159)**|   |   |   | 1 |   |   |   | 1 |
        |**2 (CS227)**|   |   |   | 1 | 1 | 1 |   |   |
        |**3 (CS240)**|   |   |   |   |   | 1 |   |   |
        |**4 (CS261)**|   |   |   |   |   |   |   |   |
        |**5 (CS327)**|   |   |   |   |   |   |   |   |
        |**6 (CS330)**|   |   |   |   |   |   |   |   |
        |**7 (CS345)**|   |   |   |   |   |   |   |   |

<!-- SECTION_END -->
<!-- SECTION_START -->

10. {{ question("What is the adjacency list for this graph?", default="0:\n1:\n2:\n3:\n4:\n5:\n6:\n7:", code=True) }}

    ??? solution "Solutions"
        **Adjacency List:**

        0: 1  
        1: 3, 7  
        2: 3, 4, 5  
        3: 5  
        4:  
        5:  
        6:  
        7:

<!-- SECTION_END -->
<!-- SECTION_START -->

11. Given this adjacency matrix, draw the resulting graph:

    |       | A   | B   | C   | D   |
    | ----- | --- | --- | --- | --- |
    | **A** | 0   | 1   | 1   | 1   |
    | **B** | 0   | 0   | 1   | 0   |
    | **C** | 0   | 0   | 0   | 1   |
    | **D** | 1   | 0   | 0   | 0   |

    * ==Draw your graph on the provided handout.==
    * {{ question("What is the in-degree of vertex A?", 1) }}
    * {{ question("What is the out-degree of vertex A?", 1) }}
    * {{ question("What is the in-degree of vertex C?", 1) }}
    * {{ question("What is the out-degree of vertex C?", 1) }}

        ??? solution "Graph"
            ```mermaid
            graph LR
                A((A))
                B((B))
                C((C))
                D((D))

                A-->B
                A-->C
                A-->D
                B-->C
                C-->D
                D-->A
            ```

        ??? solution "Solutions"
            * The in-degree of vertex A is 1.
            * The out-degree of vertex A is 3.
            * The in-degree of vertex C is 2.
            * The out-degree of vertex C is 1.

<!-- SECTION_END -->

---

## Part 3: Graph Traversal

(20 min)

<!-- SECTION_START -->

While a graph can store a list of its vertices, we care less about the vertices themselves and more about the relationships between them.

* We will often need to "traverse" graphs based on a starting vertex and the graph's edges.
* There are two common ways to traverse a graph: **depth-first search (DFS)** and **breadth-first search (BFS)**.

1. Consider this graph:

    ```mermaid
    graph LR
        A((A))
        B((B))
        C((C))
        D((D))
        E((E))
        F((F))

        A-->B
        A-->C
        B-->D
        C-->D
        D-->E
        D-->F
    ```

    * You should have been provided this graph on paper as well.

2. Here is the (pseudocode) for **depth-first search (DFS)**:
    * Imagine each vertex has a boolean value to indicate if it has been visited.

    ```java
    void traverseDFS(Graph g, Vertex start) {
        // Initialize all vertices as not visited
        for (Vertex v : g) { // "For each vertex v in the graph g"
            v.visited = false;
        }

        // Traverse the graph
        DFS(start);
    }

    void DFS(Vertex v) {
        // For a PRE-visit, process the vertex here

        v.visited = true;

        for (Vertex neighbor : v.neighbors) {
            if (!neighbor.visited) {
                DFS(neighbor);
            }
        }
       
        // For a POST-visit, process the vertex here
    }
    ```

    * Note how a PRE-visit is when you first encounter the vertex, and a POST-visit is when you finish processing the vertex AND its neighbors (aka leaving the vertex for good).

3. Consider a **PRE-visit**, as shown in the pseudocode above, to be when you first encounter the vertex.
    * Assume that each vertex's neighbors are returned in alphabetical order (e.g., A, B, C, D, E, F).
        * The neighbors are the vertices that can be directly reached from the current vertex.
    * As you trace through the code, you can mark each vertex visited by putting a checkmark next to it.
        * For a pre-visit, this is when you should print/process the vertex.

    * {{ question("What are the neighbors of the starting vertex A, in alphabetical order?", 1) }}

        ??? solution
            B, C

    * {{ question("What is the order of vertices visited using DFS starting at A, using a PRE-visit?", 1) }}

        !!! solution "Solution"
            Hang on, we'll get to this in the next step!

<!-- SECTION_END -->
<!-- SECTION_START -->

4. Go to [VisuAlgo's Graph Traversal Visualizer](https://visualgo.net/en/dfsbfs).
    * First, click on the "Edit Graph" option in the lower-left:

        ![](graphs/visualgo.png)

    * Clear the existing graph, then click to add vertices and click-and-drag to add edges, so that the graph looks like this:

        ![](graphs/graph_edit.png)

    * When you're done, click "Done", then select "Depth-First Search". Enter 0 as the starting vertex and then click "Go":

        ![](graphs/dfs.png)

    * {{ question("What is the order of vertices visited using DFS starting at A, using a PRE-visit?", 1) }}

        ??? solution
            0, 1, 3, 4, 5, 2
            
            aka

            A, B, D, E, F, C

<!-- SECTION_END -->
<!-- SECTION_START -->

5. Play around with the visualizer a bit to understand how DFS works.
    * Try different starting vertices and observe the order of visited vertices.
    * Try different graphs and see how the order changes.

6. {{ question("Summarize how DFS works in your own words.") }}

    ??? solution
        Take your starting vertex and visit its first neighbor. Then visit that neighbor's first neighbor, and so on, until you reach a dead end. Then backtrack and visit the next neighbor of the previous vertex.

        Aka, go as deep as you can through the graph, then back up and go deep again.

<!-- SECTION_END -->
<!-- SECTION_START -->

7. Here is the (pseudocode) for **breadth-first search (BFS)**:

    ```java
    void traverseBFS(Graph g, Vertex start) {
        // Initialize all vertices as not visited
        for (Vertex v : g) { // "For each vertex v in the graph g"
            v.visited = false;
        }

        // Traverse the graph
        BFS(start);
    }

    void BFS(Vertex start) {
        Queue<Vertex> toVisit = new Queue<>();
        toVisit.add(start);
        start.visited = true;

        while (!toVisit.isEmpty()) {
            Vertex current = toVisit.remove();

            // For a PRE-visit, process the vertex here

            for (Vertex neighbor : current.neighbors) {
                if (!neighbor.visited) {
                    toVisit.add(neighbor);
                    neighbor.visited = true;
                }
            }

            // For a POST-visit, process the vertex here
        }
    }
    ```

    * Note how BFS uses a **queue** to keep track of which vertices to visit next.

8. Trace through the BFS code, using the same graph.
    * Again, assume that each vertex's neighbors are returned in alphabetical order (e.g., A, B, C, D, E, F).
    * As you trace through the code, you can mark each vertex visited by putting a checkmark next to it.
    * You can put things in the queue and cross them out as you remove them.

    * {{ question("What are the neighbors of vertex D, in alphabetical order?", 1) }}

        ??? solution
            E, F

    * {{ question("What is the order of vertices visited (PRE-visit) using BFS starting at A?", 1) }}

        !!! solution
            Hang on, we'll get to this in the next step!

<!-- SECTION_END -->
<!-- SECTION_START -->

9. Go back to the [VisuAlgo Graph Traversal Visualizer](https://visualgo.net/en/dfsbfs).
    * Again, click on "Edit Graph" and replicate the graph from before.

    * This time, select "Breadth-First Search". Again enter 0 as the start vertex.

    * {{ question("What is the order of vertices visited using BFS starting at A?", 1) }}

        ??? solution
            0, 1, 2, 3, 4, 5
            
            aka

            A, B, C, D, E, F

<!-- SECTION_END -->
<!-- SECTION_START -->

10. Play around with the visualizer a bit to understand how BFS works.
    * Try different starting vertices and observe the order of visited vertices.
    * Try different graphs and see how the order changes.

11. {{ question("Summarize how BFS works in your own words.") }}

    ??? solution
        Start at your vertex and visit all of its neighbors. Then visit all of their neighbors, and so on, until you've visited every vertex at that level. Then move on to the next level and repeat.

        Aka, go wide through the graph, visiting all neighbors of a vertex before moving on to the next vertex.

<!-- SECTION_END -->
<!-- SECTION_START -->

12. Now, perform both a DFS and BFS on the prerequisite graph from before. You can find it on your worksheet.

    * Here, assume neighbors and vertices are returned in order of their index. (e.g., 0, 1, 2, 3, 4, 5, 6, 7)
    * Since some vertices are not reachable from others, you should call DFS or BFS on each vertex that has not been visited afterwards. Consider this modification:

        ```java
        void traverseDFS(Graph g, Vertex start) { // Or traverseBFS
            // Initialize all vertices as not visited
            for (Vertex v : g) { // "For each vertex v in the graph g"
                v.visited = false;
            }

            // Traverse the graph
            DFS(start); // Or BFS(start)

            // Visit any disconnected vertices
            for (Vertex v : g) {
                if (!v.visited) {
                    DFS(v); // Or BFS(v)
                }
            }
        }
        ```

    * {{ question("What is the order of vertices visited using DFS starting at CS149?", 1) }}
    * {{ question("What is the order of vertices visited using BFS starting at CS149?", 1) }}

        ??? solution
            * **DFS:** 0 (149), 1 (159), 3 (240), 5 (327), 7 (345), 2 (227), 4 (261), 6 (330)
            * **BFS:** 0 (149), 1 (159), 3 (240), 7 (345), 5 (327), 2 (227), 4 (261), 6 (330)

<!-- SECTION_END -->
<!-- SECTION_START -->

13. Note that some vertices are not reachable from others.
    * For example, CS330 is not reachable from CS149.
    * There are variations of DFS and BFS that can handle disconnected graphs.
        * Typically, you would call DFS or BFS on each vertex that has not been visited.
        * The OpenDSA implementation of BFS and DFS does this.

<!-- SECTION_END -->
<!-- SECTION_START -->

14. Finally, let's do some traversals on an undirected graph:

    ```mermaid
    graph LR
        A((A))
        B((B))
        C((C))
        D((D))
        E((E))
        F((F))

        A---B
        A---D
        B---C
        C---E
        B---F
        B---D
    ```

15. Perform both a DFS and BFS on this graph, starting at vertex A.
    * Again, assume that each vertex's neighbors are returned in alphabetical order.
    * {{ question("What is the order of vertices visited using DFS starting at A?", 1) }}
    * {{ question("What is the order of vertices visited using BFS starting at A?", 1) }}

        ??? solution
            * **DFS:** A, B, C, E, D, F
            * **BFS:** A, B, D, C, F, E

<!-- SECTION_END -->
<!-- SECTION_START -->

16. Consider a BFS starting at vertex B instead.
    * {{ question("What is the order of vertices visited using BFS starting at B?", 1) }}

        ??? solution
            B, A, C, D, F, E

<!-- SECTION_END -->

---

## Submission

For these activities, you will typically submit a PDF report to Canvas. First, click the "Export as PDF" button below.

{{ ds_menu() }}

Then, submit the PDF to Canvas. Everyone must submit their own copy to receive credit.


