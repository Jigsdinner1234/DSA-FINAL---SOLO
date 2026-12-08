# Application Theory and AI Use

## Binary Search Tree

**Why does inorder traversal return sorted results?**  
Every node's left subtree contains lower priorities and its right subtree contains equal or higher priorities. Visiting left subtree, node, then right subtree therefore visits values in ascending order.

**What if values are inserted as 1, 2, 3, 4, 5?**  
The tree becomes a right-leaning chain instead of a balanced tree. Search and insertion then take linear time, O(n), rather than the average O(log n).

**Average versus worst-case complexity?**  
For a reasonably balanced tree, lookup and insertion take O(log n) on average. In a skewed tree, both can take O(n). Inorder traversal always takes O(n).

**Where do duplicate priorities go?**  
They go to the right of an equal-priority node. This keeps all equal priorities in the traversal and preserves the rule that left is strictly lower and right is equal-or-higher.

## Sorting Algorithm

**How does insertion sort work?**  
It treats the first item as a sorted section, then takes each next item and shifts larger items to the right until the new item fits. For prices `[4, 2, 3]`, insert `2` before `4` to get `[2, 4, 3]`, then insert `3` between them to get `[2, 3, 4]`.

**Time complexity?**  
Worst and average cases take O(n²) comparisons/moves. Already-sorted input takes O(n). It uses O(1) extra space.

**When does it perform well?**  
It is effective for small lists and nearly-sorted lists, which need few shifts.

**Is it ideal for very large datasets?**  
No. Its quadratic average/worst-case work grows quickly, so a database sort or O(n log n) algorithm is more suitable at scale.

## System Design

**Why sort in the application instead of the database?**  
An application-level manual sort makes the required algorithm visible and testable, and is suitable when the list is small or already loaded. For large production datasets, database ordering is usually more efficient and can avoid fetching every row.

**One advantage of using a BST here?**  
It keeps priority orders organized and supports locating the smallest and largest priority by walking to the leftmost or rightmost node.

**One limitation of this design?**  
The BST is in memory and unbalanced, so it must be rebuilt from SQL after restart, and its operations can degrade to O(n) for skewed insertions.

## AI use disclosure

AI assistance (Copilot) was used during this development session to scaffold the Spring Boot application, implement the requested data structures and API layers, and draft this explanatory document. The generated code and explanations should be reviewed and verified by the project author before submission.
