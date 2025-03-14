# Activity: Merge and Quick Sort

**Learning Objectives:**

* Understand how to merge two sorted lists
* Trace through merge and quick sort algorithms
* Explain why these algorithms allow for $n\ log_2\ n$ performance
* Analyze and compare the performance of sorting algorithms

**Time to Complete:** 50 minutes

**To Receive Credit:** Submit individual PDF to Canvas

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

## Part 1: Merging Lists (Conecptual)

(10 minutes)

<!-- SECTION_START -->

1. Imagine you have two equal-sized lists, `a` and `b`:

    * Let's represent them in pseudocode (aka Python lol) as follows:

        ```python
        a = [1, 5, 6, 7]
        b = [2, 3, 4, 8]
        ```

    * {{ question("Are each of these lists sorted?", 1) }}

        ??? solution
            Yes, both lists are sorted. For instance, all the elements in `a` are in ascending order.

<!-- SECTION_END -->
<!-- SECTION_START -->

2. Now, let's think about if we wanted to combine both sorted lists into one big sorted list.

    * One way to do this is to concatenate the lists and then sort the result.

        ```python
        c = a + b
        c.selectionSort()
        ```
    
        * If we used `selectionSort`, this would take $\Theta(n^2)$ time.

    * {{ question("Does this approach take advantage of the fact that both sub-lists are sorted?", 1) }}

        ??? solution
            No, this approach does not take advantage of the fact that both sub-lists are already sorted.

            Can we do better?

<!-- SECTION_END -->
<!-- SECTION_START -->

3. There must be an approach that can merge two sorted sub-lists more efficiently!

    * Let's think for about how we can leverage the fact that both `a` and `b` are sorted.

    * Let's start by comparing the first elements of each list:

        ```python
        a: [1, 5, 6, 7]
        b: [2, 3, 4, 8]
        ```

    * {{ question("Which element is smaller, a[0] or b[0]?", 1) }}

        ??? solution
            The element `a[0]` is smaller than `b[0]`.

    * {{ question("What should be the first element of the merged list (we'll call this `c`)?", 1) }}

        ??? solution
            The first element of the merged list `c` should be `a[0]`, or the element `1`.

<!-- SECTION_END -->
<!-- SECTION_START -->

4. Okay, let's continue merging the two lists.

    * We've already added `1` to the merged list, so let's remove it from `a`.

    * Now, consider the following:

        ```python
        a: [5, 6, 7]
        b: [2, 3, 4, 8]
        c: [1]
        ```

    * {{ question("Now, which element is smaller, a[0] or b[0]?", 1) }}

        ??? solution
            The element `b[0]` is smaller than `a[0]`.

    * {{ question("What is the value of the next element to add to the merged list, c?", 1) }}

        ??? solution
            The next value to add to the merged list `c` is `2`, or `b[0]`.

<!-- SECTION_END -->
<!-- SECTION_START -->

5. Let's continue merging the two lists.

    * We can remove `2` from `b`.

    * Now, consider the following:

        ```python
        a: [5, 6, 7]
        b: [3, 4, 8]
        c: [1, 2]
        ```

    * {{ question("Which element is smaller, a[0] or b[0]?", 1) }}

        ??? solution
            The element `b[0]` is smaller than `a[0]`.

    * {{ question("What is the value of the next element to add to the merged list, c?", 1) }}

        ??? solution
            The next value to add to the merged list `c` is `3`, or `b[0]`.

<!-- SECTION_END -->
<!-- SECTION_START -->

6. Do you see the pattern here?

    * Compare the first elements of each list. Add the smaller element to the merged list.
        * We can repeat this process until one of the lists is empty.
        * Then, we can add the leftover elements to the merged list.

    * Assume we continue this process until both `a` and `b` are empty.
        * Think about counting the number of times we compare elements in `a` and `b`.

    * Consider the following **worst-case** input:

        ```python
        a = [1, 3, 5, 7]
        b = [2, 4, 6, 8]
        ```

    * {{ question("How many times do we compare elements in `a` and `b` in this case? (enter a number)", 1) }}

        ??? solution
            In this case, we compare elements 7 times.

            1\. `1` vs `2`  
            2\. `3` vs `2`  
            3\. `3` vs `4`  
            4\. `5` vs `4`  
            5\. `5` vs `6`  
            6\. `7` vs `6`  
            7\. `7` vs `8`  

            Hmm, that's a lot of comparisons, but no more than the total number of elements!

<!-- SECTION_END -->
<!-- SECTION_START -->

7. Let's generalize. Let $n$ be the **total** number of elements in **both** lists. (So each equally-sized list has $n/2$ elements.)

    * Again, let's count comparisons (between elements in `a` and `b`).

    * {{ question("What is the (worst-case) Big-Theta time complexity of this merging process?", 1) }}

        ??? solution
            $\Theta(n)$, since there would be $n - 1$ comparisons in the worst case.

<!-- SECTION_END -->
<!-- SECTION_START -->

8. Here's an example of the **best-case** scenario for merging two sorted lists:

    ```python
    a = [1, 2, 3, 4]
    b = [5, 6, 7, 8]
    ```

    * {{ question("How many comparisons would be needed in this example? (enter a number)", 1) }}

        ??? solution
            In the best-case scenario, we would need 4 comparisons.

            1\. `1` vs `5`  
            2\. `2` vs `5`  
            3\. `3` vs `5`  
            4\. `4` vs `5`  

            Hmm, that's conveniently the same as the number of elements in one list!

    * {{ question("Generalize: What is the Big-Theta time complexity of the best-case scenario?", 1) }}

        ??? solution
            $\Theta(n)$, since there would be $n/2$ comparisons in the best case.

<!-- SECTION_END -->
<!-- SECTION_START -->

9. In general, assuming equal-sized lists, if $n$ represents the total number of elements in both lists:

    * Worst-case comparisons: $W(n) = n - 1$
        * Time complexity: $\Theta(n)$
    * Best-case comparisons: $B(n) = n/2$
        * Time complexity: $\Theta(n)$
    
    ??? info "Performance for Non-Equal Sized Lists"
        If the lists are not equal in size, the number of comparisons would be different. However, the time complexity would still be $\Theta(n)$.

        For non-equal-sized lists, if $n$ represents the number of elements in `a` and $m$ represents the number of elements in `b`:
        
        * Worst-case comparisons: $W(n, m) = n + m - 1$
        * Best-case comparisons: $B(n, m) = \min(n, m)$

<!-- SECTION_END -->
<!-- SECTION_START -->

!!! takeaway
    Merging two sorted lists can be done in $\Theta(n)$ time, where $n$ is the total number of elements in both lists.

    It's important to note (and remember) how the merge works **even with one element** in each list! That is the smallest unit of merging.

    This is a **conceptual** version of `merge` that is used in the Merge Sort algorithm. We will look at the Java implementation in the next section, which only uses two arrays, instead of multiple lists.

<!-- SECTION_END -->

---

## Part 2: Merge Sort

(20 minutes)

<!-- SECTION_START -->

1. Now that you understand how the `merge` operation works, let's look at the code for Merge Sort.
    * First, the `mergeSorter` method takes in an array to sort, creates a temporary array, and calls a recursive method, `mergesort`, to perform the sorting:

        ```java
        public static void mergeSorter(int[] items) {
            int[] temp = new int[items.length];
            mergesort(items, temp, 0, items.length - 1);
        }
        ```

<!-- SECTION_END -->
<!-- SECTION_START -->

2. The `mergesort` method is where the actual sorting happens.
    * The method takes in the array (to sort), the temporary array, and the left and right indices of a sub-array:
        * It only sorts the sub-array indicated by the left and right indices (inclusive).
        * The temporary array is used by `merge()` -- don't worry about it for now.

        ```java
        private static void mergesort(int[] items, int[] temp, 
                                      int left, int right) {
            
            if (left == right) {
                return; // Sub-array has one element
            }

            int mid = (left + right) / 2; 

            mergesort(items, temp, left, mid);       // Recursive call A
            mergesort(items, temp, mid + 1, right);  // Recursive call B

            merge(items, temp, left, mid, right);    // Merge the two sorted halves
        }
        ```

<!-- SECTION_END -->
<!-- SECTION_START -->

### Understanding the Code

3. First, let's think about the following array of eight elements:

    ```java
    int[] items = {3, 5, 1, 7, 8, 6, 2, 4};
    ```

    * Imagine we call `mergeSorter(items)`, which then calls `mergesort()`:

        * {{ question("What indices would `left` and `right` point to?", 1) }}

            ??? solution
                The values of `left` and `right` would be `0` and `7`, respectively.

        * {{ question("What index would `mid` point to?", 1) }}

            ??? solution
                The value of `mid` would be `3`.

<!-- SECTION_END -->
<!-- SECTION_START -->

4. Now, think about the recursive calls:

    * {{ question("How many recursive calls are present in `mergesort()`?", 1) }}

        ??? solution
            2 recursive calls are present in this method, labeled A and B.

    * {{ question("In recursive call A, what would be the `left` and `right` indices?", 1) }}

        ??? solution
            The values of `left` and `right` would be `0` (left) and `3` (mid), respectively.

    * {{ question("In recursive call B, what would be the `left` and `right` indices?", 1) }}

        ??? solution
            The values of `left` and `right` would be `4` (mid + 1) and `7`, respectively.

<!-- SECTION_END -->
<!-- SECTION_START -->

5. So in our first call to `mergesort`, we first logically split the array in two:

    * The left half (indices 0 to 3): `{3, 5, 1, 7}`
    * The right half (indices 4 to 7): `{8, 6, 2, 4}`

    Then we recursively call `mergesort` for each half.

6. **Trust** that the recursive calls work. Each call should fully **sort** its half of the array. Don't actually trace through the recursive calls.

    * {{ question("What values would be in the left half *after* recursive call A?", 1) }}

        ??? solution
            The sorted left half would be `{1, 3, 5, 7}`.

    * {{ question("What values would be in the right half *after* recursive call B?", 1) }}

        ??? solution
            The sorted right half would be `{2, 4, 6, 8}`.

<!-- SECTION_END -->
<!-- SECTION_START -->

7. So, if the left half and the right half are now sorted sub-arrays, our whole array would look like this:

    ```java
    items: {1, 3, 5, 7,    2, 4, 6, 8}
    ```

    * {{ question("Again, what indices would `left`, `mid`, and `right` point to, for the `merge` operation?", 1) }}

        ??? solution
            The values of `left`, `mid`, and `right` would be `0`, `3`, and `7`, respectively.

<!-- SECTION_END -->
<!-- SECTION_START -->

### Merge Operation

8. Let's take a look at the merge operation now. How we accomplish this in Java is by copying values to a temporary array and then copy them back to the original array.

    * The `merge` method takes in the array, the temporary array, and the left, mid, and right indices:

        ```java
        private static void merge(int[] items, int[] temp, 
                                  int left, int mid, int right) {

            // Copy subarray to temp
            for (int index = left; index <= right; index++) {
                temp[index] = items[index];
            }

            // Merge the two subarrays

            int l = left;    // Where we are in the left subarray
            int r = mid + 1; // Where we are in the right subarray

            for (int curr = left; curr <= right; curr++) {
                if (l == mid + 1) {                // Left subarray exhausted
                    items[curr] = temp[r];
                    r++;
                } else if (r > right) {            // Right subarray exhausted
                    items[curr] = temp[l];
                    r++;
                } else if (temp[l] <= temp[r]) {   // Get smaller value (COUNT THIS!)
                    items[curr] = temp[l];
                    l++;
                } else {                           // (Other value is smaller)
                    items[curr] = temp[r];
                    r++;
                }
            }
        }
        ```

<!-- SECTION_END -->
<!-- SECTION_START -->

9. I want you to have a clear understanding of how this method works.

    !!! tip "Don't have physical objects?"
    You can use a virtual deck of cards online: [**Deck of Cards**](https://deck.of.cards/old/)

    * Using cards, pieces of paper, dice, or other objects, arrange the following numbers in an array like so:

        | Index | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 |
        | ----: |:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|
        | Value | 1 | 3 | 5 | 7 | 2 | 4 | 6 | 8 |

    * Next, let's pretend to "copy" the values to the temporary array by ==moving all the items down== to **below** the array:

        | Index | 0  | 1  | 2  | 3  | 4  | 5  | 6  | 7  |
        | ----: |:--:|:--:|:--:|:--:|:--:|:--:|:--:|:--:|
        | Value | (empty) |    |    |    |    |    |    |    |
        |       | 1 | 3 | 5 | 7 | 2 | 4 | 6 | 8 |

<!-- SECTION_END -->
<!-- SECTION_START -->

10. Now, trace through the code starting at the `// Merge the two subarrays` line.

    * You will need to get out three pens, pieces of paper, or other markers for each index:
        * One for the `l` index (current position in the left subarray)
        * One for the `r` index (current position in the right subarray)
        * One for the `curr` index (current position in the merged array)

    * Designate one person to **count** the number of comparisons betweeen array items (marked with "COUNT THIS").

    * When you assign a value to `items[curr]`, move the item from the temporary array up to the corresponding location in the `items` array.

11. After tracing, answer the following questions:

    * {{ question("What does the array look like after the merge operation?", 1) }}

        ??? solution
            The array would look like this: `{1, 2, 3, 4, 5, 6, 7, 8}`.

    * {{ question("How many comparisons between array elements are made in this merge operation?", 1) }}

        ??? solution
            There are 7 comparisons made in this merge operation.

    * {{ question("Does this code implement the conceptual merge operation we discussed earlier?", 1) }}

        ??? solution
            Yes, this code implements the conceptual merge operation we discussed earlier.

<!-- SECTION_END -->
<!-- SECTION_START -->

### Performance Analysis

12. Let's go back to the bigger picture:

    ```java
    private static void mergesort(int[] items, int[] temp, 
                                  int left, int right) {
        
        if (left == right) {
            return; // Sub-array has one element
        }

        int mid = (left + right) / 2; 

        mergesort(items, temp, left, mid);       // Recursive call A
        mergesort(items, temp, mid + 1, right);  // Recursive call B

        merge(items, temp, left, mid, right);    // Merge the two sorted halves
    }
    ```

13. First, can you think about the algorithm and describe how merge sort works in your own words?

    * {{ question("How does merge sort work?") }}

        ??? solution
            Merge sort is a "divide-and-conquer" algorithm that recursively divides an array into two halves, sorts each half, and then merges the two sorted halves.

            At each level of recursion, the array is divided into two halves until each sub-array has one element. There is no need to continue calling `mergesort` on a sub-array with one element, since an array with one element is already sorted.

            Then, the sub-arrays are merged back together in sorted order. Then we return to the previous level of recursion and merge the two sorted halves again. And again. And again, until the entire array is sorted.

<!-- SECTION_END -->
<!-- SECTION_START -->

14. Now, let's analyze the performance of merge sort. We will count the number of comparisons between elements as before.
    * Let `n` represent the number of elements in the initial array.
    * Let's consider a worst-case analysis. Use $W(n)$ to represent this.
    * Remember that `merge()` incurs $W_{merge}(n) = n - 1$ comparisons in the worst-case.

15. Let's determine our base case:

    * {{ question("What value of `n` will stop the recursion in `mergesort()`?", 1) }}

        ??? solution
            The recursion will stop when `n = 1`.

    * {{ question("What is the number of array comparisons made by `mergesort()` when this is the case?", 1) }}

        ??? solution
            When `n = 1`, there are 0 comparisons made by `mergesort()`.

    * {{ question("Using these facts, write an initial condition for our recurrence:", 1) }}
        
        ??? solution
            $W(1) = 0$

<!-- SECTION_END -->
<!-- SECTION_START -->

16. Now, let's develop the recurrence relation:

    * {{ question("Again, how many comparisons are made by `merge()` in the worst case?", 1) }}

        ??? solution
            In the worst case, `merge()` makes $n - 1$ comparisons.

    * {{ question("How many recursive calls are present in `mergesort()`?", 1) }}

        ??? solution
            Two recursive calls are present in `mergesort()`.

    * {{ question("What is the size of the sub-arrays given to each recursive call?", 1) }}

        * Assume $n$ is a perfect power of 2.

        ??? solution
            The size of the sub-arrays is $n/2$ in each recursive call.

    * {{ question("Using these facts, write a recurrence relation ($W(n) =$ ...) for the number of comparisons made by `mergesort()`:", 1) }}

        ??? solution
            $W(n) = 2W(n/2) + (n - 1)$

<!-- SECTION_END -->
<!-- SECTION_START -->

17. Our full recurrence is as follows:

    $W(1) = 0$  
    $W(n) = 2W(\frac{n}{2}) + (n - 1)$

18. We will solve this recurrence together on the board.

    * You can move on to the next section.

    * Or, you can also attempt to solve the recurrence on your own.
        * Here's some useful facts:

            $\sum_{i=0}^{k} 2^i = 2^{k+1} - 1$

            $\sum_{i=0}^{k} (a + b) = \sum_{i=0}^{k} a + \sum_{i=0}^{k} b$

    ??? hint
        Your answer should be $\Theta(n \log n)$.

<!-- SECTION_END -->

---

## Part 3: Quicksort

(20 minutes)

<!-- SECTION_START -->

1. Now, let's take a quick look at Quicksort. Why is it called "Quicksort"?

    * OpenDSA: *"It's the fastest known general-purpose in-memory sorting algorithm in the average case."*

### Partitioning

2. In order to understand Quicksort, we need to understand how "partitioning" works:

    ```java
    private static int partition(int[] items, int left, int right) {

        int pivotindex = (left + right) / 2; // Pick the middle element
        int pivot = items[pivotindex];       // Value of the pivot

        swap(items, pivotindex, right);      // Stick pivot at end (temporarily)
        pivotindex = right;                  // Remember where it is.
        right--;                             // Don't include pivot in partition

        // Move bounds inward until they meet
        while (left <= right) {
            while (items[left] < pivot) {
                left++;
            }

            while ((right >= left) && (items[right] >= pivot)) {
                right--;
            }

            if (right > left) {
                swap(items, left, right);    // Swap out-of-place values
            }
        }

        swap(items, left, pivotindex);       // Put pivot in place

        return left; // Return destination index of pivot
    }
    ```

<!-- SECTION_END -->
<!-- SECTION_START -->

3. Let's start by tracing through the partitioning process:

    * Arrange the following six values in your array:

        | Index | 0  | 1  | 2  | 3  | 4  | 5  |
        |---:|:--:|:--:|:--:|:--:|:--:|:--:|
        |Value| 6 | 2 | 4 | 5 | 3 | 1 |

    * Let's start with `left = 0` and `right = 5`.
        * Use a pen or paper to track where `left` and `right` are pointing.

    * {{ question("What is the `pivotindex` for this array?", 1) }}

        ??? solution
            The `pivotindex` would be `2`.

    * {{ question("What is the value of the pivot?", 1) }}

        ??? solution
            The value of the pivot would be `4`.

    * Trace through the partitioning process, moving the `left` and `right` as needed.

4. After tracing, answer the following questions:

    * {{ question("What does the array look like after the partitioning process?", 1) }}

        ??? solution
            The array would look like this: `{3, 2, 1, 4, 6, 5}`.
    
    * {{ question("What index is the *final* position of the pivot value?", 1) }}

        ??? solution
            The final position of the pivot would be index `3`.

    * {{ question("Look at all the values to the left of the pivot. What do you notice?", 1) }}

        ??? solution
            All the values to the left of the pivot are less than the pivot value.

    * {{ question("Look at all the values to the right of the pivot. What do you notice?", 1) }}

        ??? solution
            All the values to the right of the pivot are greater than or equal to the pivot value.

            The pivot is in the correct position!

<!-- SECTION_END -->
<!-- SECTION_START -->

5. To make sure you fully understand, let's repeat the process with the following values in your array (should be the same as you left it):

    | Index | 0  | 1  | 2  | 3  | 4  | 5  |
    |---:|:--:|:--:|:--:|:--:|:--:|:--:|
    |Value| 3 | 2 | 1 | 4 | 6 | 5 |

    * This time, let's start with `left = 0` and `right = 2`.

        * Now, we're working with only the left side of the array.

    * {{ question("What is the `pivotindex` now?", 1) }}

        ??? solution
            The `pivotindex` would be `1`.

    * {{ question("What is the value of the pivot?", 1) }}

        ??? solution
            The value of the pivot would be `2`.

    * Again, trace through the partitioning process, moving the `left` and `right` markers as needed.

6. {{ question("What does the array look like after the partitioning process?", 1) }}

    !!! hint
        You should **not** be modifying any values from index 3 to 5.

    ??? solution
        The array would look like this: `{1, 2, 3, 4, 6, 5}`.

<!-- SECTION_END -->
<!-- SECTION_START -->

7. Let's do one more check. Assume you have the array `items = {1, 2, 3, 4, 6, 5}`

    * {{ question("If I called `partition(items, 4, 5)`, what would the array look like after the partitioning process?", 1) }}

        * Here, we are only working with the right side of the array.

        * You should not need to trace through the code -- develop an intuition for how the partition works.

        ??? solution
            The array would look like this: `{1, 2, 3, 4, 5, 6}`

<!-- SECTION_END -->
<!-- SECTION_START -->

8. Hey, everything is sorted now! This is the basis of Quicksort.

!!! takeaway "Partitioning"
    To summarize the partitioning process:

    1. The pivot is chosen as the **middle element**.
        * (This is just one way to choose the pivot.)
    1. The pivot is moved to the **end of the array**.
    1. The left and right bounds **move inward**:
        1. We find the first element on the left that is *greater than or equal* to the pivot.
        1. We find the first element on the right that is *less than* the pivot.
        1. If the right element is greater than the left element, we swap them.
            * Aka, if the elements are on the wrong side of the pivot, we swap them.
    1. Finally, the pivot is placed in the **correct position**.
        * Its position will depend on how many values are less than the pivot.

<!-- SECTION_END -->
<!-- SECTION_START -->

### Quicksort Algorithm

9. Now, let's bring it all together. Take a look at the code for Quicksort:

    ```java
    public static void quicksorter(int[] items) {
        quicksort(items, 0, items.length - 1);    
    }

    private static void quicksort(int[] items, int left, int right) {
        if (left >= right) {
            return;
        }

        // curr will be the final position of the pivot item.
        int curr = partition(items, left, right);

        quicksort(items, left, curr - 1);  // Sort left partition
        quicksort(items, curr + 1, right); // Sort right partition
    }
    ```

    * The `quicksorter` method is the entry point for Quicksort. It calls the recursive helper method `quicksort` with the initial bounds.

    * The `quicksort` method is where the actual sorting happens. It calls the `partition` method to find the final position of the pivot.
        * The method then recursively calls `quicksort` on the left and right partitions.

    ??? note "Original OpenDSA Version"
        The method above is slightly simplified for clarity. The original OpenDSA version is below:

        ```java
        private static void quicksort(int[] items, int left, int right) {
            // curr will be the final position of the pivot item.
            int curr = partition(items, left, right);

            if ((curr - left) > 1) {
                quicksort(items, left, curr - 1); // Sort left partition
            }

            if ((right - curr) > 1) {
                quicksort(items, curr + 1, right); // Sort right partition
            }
        }
        ```

<!-- SECTION_END -->
<!-- SECTION_START -->

10. Let's do a little analysis of the Quicksort algorithm:

    * First, realize that you will need two initial conditions, because we could end up with a sub-array of size 0 or 1. How many operations would be needed in these cases?

    * {{ question("State our initial condition(s):") }}

        ??? solution
            $T(0) = 0$
            $T(1) = 0$

    * {{ question("How many recursive calls are present?") }}

        ??? solution
            There are two recursive calls.

<!-- SECTION_END -->
<!-- SECTION_START -->

11. The choice of the pivot can also affect the performance of Quicksort.

    * We used the *middle element* as the pivot in our implementation. Other choices include the first element, the last element, or a random element.

    * If the value of the pivot is always (unluckily) the *smallest* or *largest* element, we get the **worst-case** performance.

        * **Think:** if the pivot is the ***largest*** item, and there are `n` items...
          {{ question("How many items are less than the pivot?" ) }}

            ??? solution
                There are `n-1` items less than the pivot. Meaning we make a single recursive call of `quicksort(n-1)`.

                If this happens again, then we make another recursive call of `quicksort(n-2)`. This repeats a total of `n` times, so we would have a max recursive depth of **$n$**.

    * If the pivot is always (luckily) the *median*, we get the **best-case performance**.

        * **Think:** if the pivot is the ***median*** item, and there are `n` items...
          {{ question("How many items are less than the pivot? Assume `n` is perfectly divisible." ) }}

            ??? solution
                We would split the array perfectly down the middle. There are `n/2` items less than the pivot, and `n/2` items greater than the pivot.

                Think about if we repeated this process for each half... we would split the array into 1/4ths. And then 1/8ths. And so on. So we would have a max recursive depth of **$log_2\ n$**.
    
<!-- SECTION_END -->
<!-- SECTION_START -->

### Performance Analysis

12. The performance of Quicksort depends on the performance of the `partition()` method.

    * We are using an implementation of "Hoare's partitioning scheme", which is easier to understand, but not the most efficient.

        * Our implementation can take `2n-1` comparisons for odd-sized arrays, and `2n-2` comparisons for even-sized arrays. (assuming worst-case)

    * ["Lomuto's partitioning scheme"](https://www.geeksforgeeks.org/hoares-vs-lomuto-partition-scheme-quicksort/) is simpler and takes `n-1` comparisons in all cases.

<!-- SECTION_END -->
<!-- SECTION_START -->

13. Consider the code again:

    ```java
    private static void quicksort(int[] items, int left, int right) {
        if (left >= right) {
            return;
        }

        // curr will be the final position of the pivot item.
        int curr = partition(items, left, right);

        quicksort(items, left, curr - 1);  // Sort left partition
        quicksort(items, curr + 1, right); // Sort right partition
    }
    ```

14. Perform a **best-case** analysis, where we are able to perfectly split the array down the middle into two equal sub-problems.

    * Assume that the `partition()` method incurs $T_{partition}(n) = n - 1$ operations.

    * {{ question("Write a recurrence that expresses the best-case number of comparisons. Include initial conditions." )}}

        ??? solution
            $B(0) = 0$  
            $B(1) = 0$  
            $B(n) = (n - 1) + 2 * B(n/2)$

<!-- SECTION_END -->
<!-- SECTION_START -->

15. Perform a **worst-case** analysis, where we get unlucky and have to perform a single recursive call with `n-1` input size every time.

    * {{ question("Write a recurrence that expresses the worst-case number of comparisons. Include initial conditions." )}}

        ??? solution
            $W(0) = 0$  
            $W(1) = 1$  
            $W(n) = (n - 1) + W(n - 1)$

<!-- SECTION_END -->

---

## Part 4: Quicksort Analysis

(remaining time)

<!-- SECTION_START -->

1. Solve the recurrence for worst-case number of comparisons:

    $W(0) = 0$  
    $W(1) = 1$  
    $W(n) = (n - 1) + W(n - 1)$

    ??? hint
        You should get something that is $\Theta(n^2)$.

    ??? solution
        $W(n) = \frac{n (n - 1)}{2}$

2. Solve the recurrence for best-case number of comparisons:

    $B(0) = 0$  
    $B(1) = 0$  
    $B(n) = (n - 1) + 2 * B(n/2)$

    ??? hint
        You should get something that is $\Theta(n * log_2\ n)$.

    ??? solution
        $B(n) = n * log_2\ n - n + 1$

3. Is Quicksort stable? Trace through the following:

    | 0  | 1  | 2  | 3  | 4  |
    |:--:|:--:|:--:|:--:|:--:|
    | 4 | 1 | 2 | 1 | 3 |

    * Use different colored 1's and keep track of which color came first.

    * {{ question("Is quicksort stable? Why or why not?") }}

        ??? solution
            Quicksort is not stable. The relative order of equal elements can change during the sorting process.

4. Go look at the OpenDSA [visualizer for Quicksort](https://opendsa-server.cs.vt.edu/embed/quicksortAV).
    * Try some random values and step through the visualization.

<!-- SECTION_END -->

---

## Submission

For these activities, you will typically submit a PDF report to Canvas. First, click the "Export as PDF" button below.

{{ ds_menu() }}

Then, submit the PDF to Canvas. Everyone must submit their own copy to receive credit.

