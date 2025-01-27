# Activity 3: MyArrayList

**Learning Objectives:**

* Implement an `Iterable` collection class and its iterator
* Write and use inner classes to encapsulate implementation details
* Analyze the performance of different methods

**Time to Complete:** 40-50 minutes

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

## Part 0: Pseudocode

(10 minutes)

Start by writing pseudocode for the unfinished methods in `MyArrayList`: [WS_MyArrayList.pdf](arraylist/WS_MyArrayList.pdf).

??? solution
    [WS_MyArrayList_Solution.pdf](arraylist/WS_MyArrayList_Solution.pdf)

## Part 1: Implement MyArrayList

(15 minutes)

<!-- SECTION_START -->

1. Download the following code files:
    * <a href="SimpleList.java" download>SimpleList.java</a> - Interface for a simple list
    * <a href="MyArrayList.java" download>MyArrayList.java</a> - Starter code for a custom `ArrayList`
    * <a href="TestList.java" download>TestList.java</a> - Test class for the `MyArrayList`
    * <a href="TimeIt.java" download>TimeIt.java</a> - Utility class to time performance

2. Put them together in a project and open them in your Java IDE.
    * The files should be in a package called `labs.arraylist`.
    * **For VS Code**, you don't need to create a project, just put them in the correct place and open the `cs240_sp25` folder.

<!-- SECTION_END -->
<!-- SECTION_START -->

3. Open `MyArrayList.java` and look at the constructor. It creates an array of type `E` to store the elements of the list:
    * It looks fine, but there is an error.
    * {{ question("What is the error?") }}

<!-- SECTION_END -->
<!-- SECTION_START -->

4. This error occurs because Java **does not** allow you to create an array of a generic type.
    * Due to something called [type erasure](https://www.baeldung.com/java-type-erasure#what-is-type-erasure).
    * This is fine for many cases, but not when you need to create an **array** of a generic type.

5. To fix this, you need to create an array of `Object` and cast it to the generic type `E`:
    ```java
    this.data = (E[]) new Object[100];
    ```
    * It should no longer have an error, but a warning instead.

<!-- SECTION_END -->
<!-- SECTION_START -->

6. You should now see a warning about "unchecked or unsafe operations." This is because Java can't guarantee that the cast is safe.
    * This is fine, but you should suppress the warning by adding `@SuppressWarnings("unchecked")` above the constructor:
    
        ```java
        @SuppressWarnings("unchecked")
        public MyArrayList() {
            ...
        }
        ```

    * Click **Compile** to check if the warning is resolved.

    !!! note "Remember this pattern!"
        This is a common pattern when working with generics in Java. You will **see it often in the future**.

        <u>You **rarely** want to suppress warnings</u>, but in this case, it's okay here because you know the cast is correct (and we're telling you to do it!).

    ??? solution "Your constructor should now look like this:"
        ```java
        @SuppressWarnings("unchecked")
        public MyArrayList() {
            this.data = (E[]) new Object[100];
            this.size = 0;
        }
        ```

<!-- SECTION_END -->
<!-- SECTION_START -->

7. Next, implement the remaining methods in `MyArrayList`. Use your **psuedocode** to guide you!
    * `int size()`
    * `void remove(int index)`
    * `boolean contains(E e)`

8. Once you have implemented all the methods, run the tests in `TestList.java` to check your work.

    ??? solution
        ```java
        public class MyArrayList<E> implements SimpleList<E> {

            private E[] data;
            private int size;

            @SuppressWarnings("unchecked")
            public MyArrayList() {
                this.data = (E[]) new Object[100];
                this.size = 0;
            }

            @Override
            public void add(E e) {
                if (this.size == data.length) {
                    return;
                }

                this.data[this.size] = e;
                this.size++;
            }

            @Override
            public E get(int index) {
                return this.data[index];
            }

            @Override
            public void clear() {
                this.size = 0;
            }

            @Override
            public int size() {
                return this.size;
            }

            @Override
            public void remove(int index) {
                for (int i = index; i < this.size - 1; i++) {
                    this.data[i] = this.data[i + 1];
                }
                this.size--;
            }

            @Override
            public boolean contains(E e) {
                for (int i = 0; i < this.size; i++) {
                    if (this.data[i].equals(e)) {
                        return true;
                    }
                }
                return false;
            }
        }
        ```

<!-- SECTION_END -->

## Part 2: Iterable and Iterator

(15 minutes)

<!-- SECTION_START -->

9. Next, we will implement the [`Iterable` interface](https://docs.oracle.com/javase/8/docs/api/java/lang/Iterable.html) in `MyArrayList`.
    * We will make `MyArrayList` implement `Iterable<E>`, which means that it can be used in a "for-each" loop, and that it will iterate over elements of the same type `E`.
    * The `Iterable` interface requires you to implement a method called `iterator()`.

!!! note "Iterable vs. Iterator"
    * The Iter**able** interface means that you can iterate over this object, either with a for-each loop or using an iterator.
        * An ArrayList is an Iter**able** collection.
    * An Itera**tor** is an object that visits each element in a collection, one at a time.
        * It should keep track of where it is in the collection and know how to move to the next element.

    It's like a board game! The game board is the collection, and the player piece is the iterator. The player knows where they are on the board and how to move to the next square.

    ![](https://images.pexels.com/photos/1329645/pexels-photo-1329645.jpeg?auto=compress&cs=tinysrgb&w=600)

<!-- SECTION_END -->
<!-- SECTION_START -->

10. Make the following changes to your code:
    * Import the `Iterator` class at the top of your file:
        ```java
        import java.util.Iterator;
        ```
    * In the class declaration, add `implements Iterable<E>`:
        ```java
        public class MyArrayList<E> implements SimpleList<E>, Iterable<E> {
        ```
    * Then add the `iterator()` method to `MyArrayList`:
        ```java
        @Override
        public Iterator<E> iterator() {
            return null;
        }
        ```

<!-- SECTION_END -->
<!-- SECTION_START -->

11. What should you return in the `iterator()` method?
    * An instance of an iterator... but we don't have an iterator class yet!
        * We need to write a **new class** that implements the `Iterator<E>` interface!
        * This class should be an **inner class** of `MyArrayList` (a class inside another class).

!!! note "Inner Classes?"
    Inner classes are classes defined within another class. **Yes, you can do that in Java!**

    Why would you want to do this?

    * **Encapsulation**: The inner class can access the **private** fields of the outer class.
    * **Readability**: The inner class can **only** be used by the outer class, so it's really a "utility class" that should be kept in the same file.

<!-- SECTION_END -->
<!-- SECTION_START -->

12. At the bottom of the `MyArrayList` class (but still **inside the class** -- just like a method), add a new private inner class called `MyArrayListIterator` that implements `Iterator<E>`:
    ```java hl_lines="4-6"
    public class MyArrayList<E> implements SimpleList<E>, Iterable<E> {
        ...

        private class MyArrayListIterator implements Iterator<E> {
            
        }
    }
    ```

<!-- SECTION_END -->
<!-- SECTION_START -->

13. The [`Iterator` interface](https://docs.oracle.com/javase/8/docs/api/java/util/Iterator.html) requires you to implement two methods:
    * `boolean hasNext()`
    * `E next()`

    !!! info "Remember How Iterators Are Used"
        This is how you would use an iterator:
        ```java
        Iterator<String> iter = list.iterator();
        while (iter.hasNext()) {
            String current = iter.next();
            ...
        }
        ```

14. `MyArrayListIterator` will need to iterate over the elements in the `data` array.
    * Here's what every iterator should do:
        * Keep track of its current position with a private instance variable.
        * `next()` should return the element at the **current** position and **then** move to the next one.
        * `hasNext()` should check if our current position is valid.
    * Let's start by doing the following:
        * Add a private instance variable to `MyArrayListIterator` to keep track of the current index.
        * Add a constructor to initialize this index to 0.

    ??? solution
        ```java
        private class MyArrayListIterator implements Iterator<E> {
            private int index;

            public MyArrayListIterator() {
                this.index = 0;
            }
        }
        ```

<!-- SECTION_END -->
<!-- SECTION_START -->

15. Implement the `hasNext()` and `next()` methods in `MyArrayListIterator`.
    * `hasNext()` should return `true` if the current index is less than the current size of the list.
    * `next()` should return the element at the current index and increment the index.

    !!! hint
        You can access any variable or method in the **outer class** from the *inner class*.

        You can still just refer to `data` and `size` directly in the inner class. However, if needed, you can also use `MyArrayList.this.data` and `MyArrayList.this.size` to be more explicit.
        
        In the inner class, `this` refers to the inner class, while `MyArrayList.this` refers to the outer class.

    ??? solution
        ```java
        private class MyArrayListIterator implements Iterator<E> {
            private int index;

            public MyArrayListIterator() {
                index = 0;
            }

            @Override
            public boolean hasNext() {
                return index < size;
            }

            @Override
            public E next() {
                E element = data[index];
                index++;
                return element;
            }
        }
        ```

<!-- SECTION_END -->
<!-- SECTION_START -->

16. Finally, in the `iterator()` method of `MyArrayList`, return a new instance of `MyArrayListIterator`:
    ```java
    @Override
    public Iterator<E> iterator() {
        return new MyArrayListIterator();
    }
    ```

17. In `TestList.java`, uncomment the `testIterable()` method at the bottom and then run the tests to make sure it all works!

<!-- SECTION_END -->
<!-- SECTION_START -->

!!! takeaway
    You have now implemented an `Iterable` collection class and a custom `Iterator` (as an inner class)!

    You will be writing many more iterators in the future, so make sure you understand how this works and **use this as an example**.

<!-- SECTION_END -->

## Part 3: Performance Analysis

(10 minutes)

<!-- SECTION_START -->

18. Now, let's analyze the performance of the `MyArrayList` class. Let's see how long it takes to add, remove, and search for elements in the list, <u>based on how many elements are already in the list.</u>

<!-- SECTION_END -->
<!-- SECTION_START -->

19. Open up `TimeIt.java`. This class contains a `main` method, so you can run this file.
    
20. Take a quick look at the code to understand how it works.
    * The `runTimeTests()` method will create a `MyArrayList` of a given size, initialized with random numbers.
    * It will then time how long it takes to run the `functionToTest()` method on the list.
    * Right now, the `functionToTest()` method is set to add a single element to the list.

<!-- SECTION_END -->
<!-- SECTION_START -->

21. Run the program by clicking **Run**. It will print out a list of XY coordinates, where X is the size of the list and Y is the time it took to run the method (in microseconds).

    * {{ question("How long (in microseconds) did it take to add an item for a list of **size 10**?", 2) }}

    * {{ question("How long did it take to add an item for a list of **size 20**?", 2) }}

<!-- SECTION_END -->
<!-- SECTION_START -->

22. Select and **copy** the entire list of XY coordinates from the output.
    * Go to the [Desmos Graphing Calculator](https://www.desmos.com/calculator) website.
    * In the list on the left, **paste** the XY coordinates you copied.

    ![](arraylist/desmos_paste.png)

23. You should see a scatterplot of the data points. Zoom out to see the entire graph.

    ??? hint "Example"
        ![](arraylist/desmos_add_graph.png)

    * {{ question("What do you notice about the shape of the graph?") }}

    * {{ question("What do you think this means about the performance of the `add` method as the list gets bigger?") }}

        ??? solution
            You should find that adding an element takes the same amount of time, regardless of the size of the list.

<!-- SECTION_END -->
<!-- SECTION_START -->

24. In `functionToTest()`, replace the call to `list.add()` with a call to `list.remove(0)` (removing the first item in the list).
    
    * {{ question("How long did it take to remove the first item from a list of **size 10**?", 2) }}

    * {{ question("How long did it take to remove the first item from a list of **size 20**?", 2) }}

<!-- SECTION_END -->
<!-- SECTION_START -->

25. Go back to Desmos and clear the list of XY coordinates by clicking the gear icon and selecting "Delete All".

    ![](arraylist/desmos_delete.png)

26. Now, copy the new list of XY coordinates from the output and paste it into Desmos to create another graph.

    ??? hint "Example"
        ![](arraylist/desmos_remove_0_graph.png)

    * {{ question("What do you notice about the shape of this graph? (Also take a look at the values.)") }}

    * {{ question("What do you think this means about the performance of `remove(0)` as the list gets bigger?") }}

        ??? solution
            You should find that removing the first element takes longer as the list gets bigger.

    * {{ question("**Think:** What would the graph will look like if you change the code to remove the **last** element instead of the first?") }}

<!-- SECTION_END -->
<!-- SECTION_START -->

27. To test your understanding, make the following changes:
    * Replace the call to `list.remove(0)` with a call to `list.remove(list.size() - 1)` (removing the last item in the list).
    * Plot your results in Desmos and compare the graph to the previous two.
    * {{ question("Were you right? What do you notice about the shape of this graph?") }}

        ??? solution
            You should find that removing the last element takes the same amount of time, regardless of the size of the list.

<!-- SECTION_END -->
<!-- SECTION_START -->

28. Finally, replace the code in `functionToTest()` with `list.contains(0)` (searching for the number 0 in the list). Also update the graph in Desmos.

    * {{ question("How long did it take to search for the number 0 in a list of **size 10**?", 2) }}

    * {{ question("How long did it take to search for the number 0 in a list of **size 20**?", 2) }}

    * {{ question("What do you notice about the shape of this graph?") }}

    * {{ question("**Think:** Would the time taken depend on the contents of the list?") }}

        ??? solution
            This one is a bit tricky! The time taken to search for an element will depend on where the element is in the list. If the element is at the beginning, it will take less time than if it is at the end.

            Because the list is filled with random numbers, the time taken will vary.

<!-- SECTION_END -->
<!-- SECTION_START -->

29. **Great job!** You have now analyzed the performance of the `MyArrayList` class. You will learn more about performance analysis in future activities.

30. If you have time, feel free to experiment with the code and see how the performance changes with different methods. Try the following:
    * `list.contains(-1)` (searching for a number not in the list)
    * `list.clear()` (clearing the list)
    * `list.get(0)` (getting the first element in the list)
    * `list.get(list.size() - 1)` (getting the last element in the list)
    * `list.size()` (getting the size of the list)
  
!!! takeaway
    We learned how different algorithms can have different performance characteristics and change based on the size of the input.
    
    In this case, adding an element to a list takes the same time, regardless of the size of the list. However, removing the first element gets slower as the list gets bigger.

!!! warning "Empirical Analysis Is Not Always Accurate"
    In this activity, we used **empirical analysis** to measure the performance of our methods. This is a good way to get a rough idea of how long things take, but it is not always accurate.

    You may have noticed that the time taken can vary a lot, even for the same size list. This is because there are many factors that can affect the time taken, such as the speed of your computer, other programs running, etc.

    In the future, you will learn about more accurate ways to analyze the performance of algorithms.

<!-- SECTION_END -->

---

## Submission

For these activities, you will typically submit a PDF report to Canvas. First, click the "Export as PDF" button below.

{{ ds_menu() }}

Then, submit the PDF to Canvas. Everyone must submit their own copy to receive credit.