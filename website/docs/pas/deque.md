% Hybrid Deque
## Introduction

The Double Ended Queue, or Deque (pronounced "deck"), is an abstract
data type that allows elements to be appended and removed from either
end of a sequence.  The Java collections framework includes a
[Deque](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Deque.html)
Interface along with several implementing classes.  These include the
[ArrayDeque](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/ArrayDeque.html),
(implemented using a circular dynamic array), and
[LinkedList](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/LinkedList.html)
(implemented using a doubly-linked list).

Note that the Deque is *not* a widely used abstract data type. In most
cases it makes more sense to use either a Stack or a Queue, depending
on the application.  The most commonly cited example of an application
that does require a Deque is the
[work stealing algorithm](https://en.wikipedia.org/wiki/Double-ended_queue#Applications).

The goal of this assignment is to develop a new Deque implementation
that satisfies the following design requirements:

* Worst case $\Theta(1)$ append and remove operations at either end.
* Efficient use of space for large collections.

Neither `ArrayDeque` nor `LinkedList` satisfy both of these requirements.
While the `ArrayDeque` provides *amortized* $\Theta(1)$ append and remove
operations, the need to resize the underlying array means that
appending will occasionally require $\Theta(n)$ steps.  The `LinkedList` does
provide $\Theta(1)$ append and remove in the worst case, but it is quite
inefficient in terms of space.  The need to store backward and forward
references for each item stored means that as much as 2/3 of the
required memory is "wasted" overhead.

==The project stages below should be completed in order. Each part builds on
the work completed in the earlier stages.==

## Starter Code

The following files are provided:

* [AbstractDeque.java](code/AbstractDeque.java) - The `Deque` interface has three
  super-interfaces:
  [Collection](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Collection.html),
  [Iterable](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Iterable.html)
  and
  [Queue](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Queue.html).
  Any class that implements the `Deque` interface must provide concrete
  versions of the methods declared in `Deque` as well as all of it's
  super-interfaces.  In all, this is around 40 methods.  The
  `AbstractDeque` class facilitates the creation of new `Deque`
  implementations by providing default implementations for many of
  these methods.  YOU SHOULD NOT NEED TO MODIFY THIS CLASS.
* [HybridDeque.java](code/HybridDeque.java) - This is the starter code for your Deque
  implementation.  Your implementation must conform to the
  implementation notes included in the comments for this file.

!!! note
    The provided start code related to this PA have the package declaration `package pas.hybriddeque;`. This means that the files should be placed in a directory named `hybriddeque` inside a directory named `pas` inside your source/project directory.


## Part A: Hybrid Deque Readiness Quiz in Gradescope

*(10% of the final grade)*

Before you start coding, carefully read this document and review the provided starter code. Ensure you fully understand the assignment expectations. Then, go to Gradescope and complete the Readiness Quiz.

The quiz is a simple assessment of your understanding, and you can submit your solution an unlimited number of times before the deadline.

!!! important

    The comments in the provided starter code can assist you in answering some questions on the Readiness Quiz.



## Part B: Hybrid Deque

For this part we will develop a `HybridDeque` class that combines
some of the advantages of contiguous and linked data structures.  Our
implementation is inspired by the Python deque collection.  The
following description is taken from the internal documentation for
that class:

> Data for deque objects is stored in a doubly-linked list of fixed
> length blocks.  This assures that appends or pops never move any other
> data elements besides the one being appended or popped.
>
> Textbook implementations of doubly-linked lists store one datum per
> link, but that gives them a 200% memory overhead (a prev and next
> link for each datum) and it costs one malloc() call per data
> element.  By using fixed-length blocks, the link to data ratio is
> significantly improved and there are proportionally fewer calls to
> malloc() and free().  The data blocks of consecutive pointers also
> improve cache locality.*
>

Essentially, our Deque implementation will be a doubly-linked list
where each list node contains multiple data elements.

### Part B Submission
Part B of the
assignment involves implementing all `HybridDeque` methods that do not
involve removing elements from the middle of the collection.Submit `HybridDeque.java` to Gradescope after you complete these methods.

## Part C Mid-Deque Removal

While the `Deque` interface is primarily designed to allow access to
elements at the ends of the sequence, there are a few methods that
allow an item to be removed from the middle.  These are
`removeLastOccurance`, `removeFirstOccurance` and the remove methods of
the two iterators.  These methods are relatively challenging to
implement because removing an element from middle of the sequence
requires shifting all subsequent elements left to fill the vacated
space.

Some issues to keep in mind while implementing removal:

* Don't code the removal logic four times! You should create a helper
  method to handle removal and use it as needed in your other methods.
* The most efficient implementation would first determine whether the
  item to be removed is nearer to the beginning or the end of the
  sequence. Elements near the beginning would be removed by shifting
  preceding elements to the right while elements near the end would be
  removed by shifting subsequent elements to the left. YOUR CODE
  DOESN'T NEED TO HANDLE THESE TWO CASES DIFFERENTLY. For the sake of
  simplicity, we suggest that you always shift elements to the left to
  handle removal.

### Part C Submission
Submit `HybridDeque.java` with to Gradescope after you complete all required methods.



## Implementation Advice

### Cursor Class

One of the challenges in implementing the `HybridDeque` class is that
it requires two pieces of information to specify a location in the
Deque: a block reference and an index into that block.  The
implementation may be simplified by creating a private inner class
that encapsulates both pieces of information and handles the logic of
stepping forward and backward.  Feel free to make use of the provided
inner `Cursor` class if you would like to take this approach.

### Smaller Block Sizes

The default block size in the provided code is 64. This follows the
original Python implementation and represents a trade-off: A large
block size will waste a significant amount of space for small
collections that don't fill an entire block.  A small block size will
increase the overhead required for forward and backward references
when storing large collections.

While 64 represents a good block size in terms of space efficiency, it
probably isn't ideal for tracing and debugging your code during the
implementation stage.  Bugs are likely to pop up at block boundaries,
and it is inconvenient if you need to step through dozens of
operations before reaching a boundary. I suggest changing the block
size to 4 or 8 while you work on your implementation. You should
switch back to 64 when you submit.


### Drawing Pictures

This assignment will be impossible if you don't develop a good mental
model of how the data structure is organized.  The readiness quiz will
require that you take some time to draw the memory layout for some
sample `HybridDeque` objects before you start coding. You will be
asked to draw a `HybridDeque` at each of the indicated points in the
sample code below.

```java
HybridDeque.setBlockSize(8);
HybridDeque<String> deque = new HybridDeque<>();

// Draw the deque now... (This one is done for you.)

deque.offerLast("A");

// Draw the deque now...

deque.offerLast("B");
deque.offerLast("C");
deque.offerLast("D");
deque.offerLast("E");

// Draw the deque now...

deque.pollFirst();
deque.pollFirst();
deque.pollFirst();
deque.pollFirst();

// Draw the deque now...
```

Here is an example of what the correct memory diagram would look like
for the initial step above:

<img src="memory.svg"></img>



### Existing Implementation

As we mentioned above, the design of the `HybridDeque` class is based
on the
[C implementation of Python's deque collection](https://github.com/python/cpython/blob/v3.11.2/Modules/_collectionsmodule.c).
You are welcome to examine to the existing C implementation as you
work on your code.  It probably *isn't* a good idea to attempt a
line-for-line translation from C to Java, but the C code might
provide some helpful ideas.


## Submission and Grading


The project will be graded as follows:

<table border="1" cellpadding="3" cellspacing="0">


<tr>
<td>Gradescope Readiness Quiz (DUE WEDNESDAY 2/14)</td><td>10%</td>
</tr>

<tr>
<td>Submission Tests Part 1</td><td>55%</td>
</tr>

<tr>
<td>Submission Tests Part 2</td><td>10%</td>
</tr>

<tr>
<td>Student JUnit Tests</td><td>10%</td>
</tr>

<tr>
<td>Gradescope Style Checks</td><td>5%</td>
</tr>

<tr>
<td>Instructor Style Points</td><td>10%</td>
</tr>

</table>

No late submissions will be accepted for the readiness quiz.

Note that we will *not* be providing copies of our Gradescope
submission tests for this assignment.  In order to get full credit for
the testing portion of the grade, you must submit JUnit 5 tests that
provide full *line coverage* of the `HybridDeque` class.

You will be limited to 10 free Gradescope submissions for this
assignment. Your project grade will be reduced by 1% for each
submission beyond 10.

Any submission that doesn't pass all of the instructor unit tests will
receive at most 75% of the points for that component of the grade.

The Gradescope submission tests will include checks for efficiency as
well as correctness.  In other words, if you code a $\Theta(1)$
operation in such a way that it requires $\Theta(n)$ time to
execute, your implementation will be considered incorrect even if it
produces the expected result.

<hr>

\* <https://github.com/python/cpython/blob/v3.11.2/Modules/_collectionsmodule.c> <br>
   <https://docs.python.org/3.11/license.html>
