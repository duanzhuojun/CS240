## Introduction

The Java collections framework provides interfaces corresponding to
some of the most commonly used abstract data types: List, Map, Set,
etc.  One abstract data type that is not included is the
[Multiset](https://en.wikipedia.org/wiki/Multiset).

The Multiset ADT is a generalization of the Set ADT that allows
duplicate elements.  Multisets are useful in cases where we don't care
about the order of the elements but we do need to maintain a count of
how many times each element appears.  For example, in a document
analysis domain we may need to count the number of occurrences of each
word in the document.  Such distributions of word frequencies can be
useful for problems like authorship detection and topic
classification.

For this project, you will be making several modifications to the
following Multiset implementation. These modifications will improve the
usability and efficiency of this collection. Make sure you understand
the provided code before attempting to implement the rest of the project.

[Multiset.java](code/Multiset.java)

The project stages below should be completed in order. Each part builds on
the work completed in the earlier stages.

!!! note

    The provided start code related to this PA have the package declaration `package pas.multiset;`. This means that the files should be placed in a directory named `multiset` inside a directory named `pas` inside your source/project directory.


## Part 1 - Generics

Your first task is to modify the provided `Multiset` class so that it makes
appropriate use of generics.  The functionality should be unchanged,
except that your improved class should accept a type parameter
specifying an element type.

Once this phase of the project it complete, code like the following
should compile and execute:

```java
    Multiset<Character> chars = new Multiset<>();

    chars.add('a');
    chars.add('b', 3);
    chars.add('a');

    System.out.println(chars); // prints "[a x 2, b x 3]"
```

You should test your updated class by creating a test driver or some
simple JUnit tests.


There is nothing to submit for Part 1.

## Part 2 - Multiset Application

For this part of the project you will build a simple utility class
that makes use of your generic multiset. Complete the following dice
rolling class so that the methods conform to the provided Javadoc
comments:

* [`Roller.java`](code/Roller.java)

The submission tests will make use of a seed value to create
predictable results, so be careful not to make any extraneous calls to
the random number generator.

<span style="color:red">Update 1/28</span> There are two
reasonable ways to use  `java.util.Random` to simulate rolling a
die. For example, to generate a random number in the range 1-6, we
might do either of the following:
```java
int result = rand.nextInt(6) + 1; // Do this!
```
```java
int result = rand.nextInt(1, 7);  // Not this.
```
Both are correct, but they will not give the same sequence of values
given the same seed. **The autograder will test your code under the
assumption that you have implemented dice rolling using the
single-argument version of the `nextInt` method.**


The following example illustrates the required format for the output
of the `plotRolls` method.  In this example the call was
`roller.plotRolls(1000, 3, 6, 10)` and the seed value was 10.

```bash
Rolling 3d6 1000 Times
3 (0.40%)   :
4 (1.60%)   :#
5 (3.10%)   :###
6 (4.70%)   :####
7 (7.50%)   :#######
8 (8.00%)   :########
9 (12.10%)  :############
10 (12.60%) :############
11 (13.90%) :#############
12 (11.50%) :###########
13 (9.10%)  :#########
14 (7.20%)  :#######
15 (4.30%)  :####
16 (2.30%)  :##
17 (1.40%)  :#
18 (0.30%)  :
```
Notice that the percentages are reported to two decimal places and
that the labels for each row are left-justified within a field of
length 12.

Once you have completed Part 2, submit `Roller.java` and your updated
`Multiset.java` to Gradescope.

## Part 3 - Interfaces

### ADT vs Data Structure
At this point, your Multiset collection is type-safe, but it violates
the principle of separating implementation from interface.  The [Java
Collections
Framework](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/doc-files/coll-overview.html)
provides some nice examples of putting this principle into action.
The UML below shows a small subset of the classes and interfaces
included in the collections framework.  In this diagram the `List`
interface expresses the methods that are associated with the List ADT.
`LinkedList` and `ArrayList` are concrete classes that implement the
`List` interface, each using a different underlying data structure.
The various abstract classes provide default implementations for some
methods to simplify the implementation of the concrete classes.

``` mermaid
classDiagram

class java.lang.Iterable~E~ {
    <<Interface>>
}

class java.util.Collection~E~ {
    <<Interface>>
}

class java.util.List~E~ {
    <<Interface>>
}

class java.util.AbstractCollection~E~ {
    <<Abstract>>
}

class java.util.AbstractList~E~ {
    <<Abstract>>
}

class java.util.AbstractSequentialList~E~ {
    <<Abstract>>
}

class java.util.ArrayList~E~ {
}

class java.util.LinkedList~E~ {
}


java.util.Collection~E~ --|> java.lang.Iterable~E~
java.util.List~E~ --|> java.util.Collection~E~
java.util.AbstractList~E~ ..|> java.util.List~E~
java.util.AbstractCollection~E~ ..|> java.util.Collection~E~
java.util.AbstractList~E~ --|> java.util.AbstractCollection~E~
java.util.ArrayList~E~ --|> java.util.AbstractList~E~
java.util.LinkedList~E~ --|> java.util.AbstractSequentialList~E~
java.util.AbstractSequentialList~E~ --|> java.util.AbstractList~E~
```


In this diagram, interfaces are colored gray, abstract classes are
yellow, and concrete classes are white.

### Multiset Interface
Your goal for this stage of the project is to split the existing
`Multiset` class into an interface named `Multiset` and a concrete
implementation named `ArrayListMultiset`.  Your finished code should
conform to the UML diagram below.  The entities you need to create are
enclosed by the dashed red line.  The remaining classes are already
part of the Java Collections Framework.  You should not change the way
any of the existing classes are implemented.

``` mermaid
classDiagram

class java.lang.Iterable~E~ {
    <<Interface>>
}

class java.util.Collection~E~ {
    <<Interface>>
}

class Multiset~E~ {
    <<Interface>>
}

class ArrayListMultiset~E~ {
}

class CounterMultiset~E~ {
}


java.util.Collection~E~ --|> java.lang.Iterable~E~
Multiset~E~ -- |> java.util.Collection~E~
ArrayListMultiset~E~  --|> Multiset~E~
CounterMultiset~E~ --|> Multiset~E~

style Multiset stroke:#f00,line:#f00,fill:#ffff33
style ArrayListMultiset stroke:#f00,line:#f00,fill:#ffff33
style CounterMultiset stroke:#f00,line:#f00,fill:#ffff33
```
Notice that your completed `Multiset` interface must extend the
`java.util.Collection` interface. The advantage of this is that any
method anywhere that expects a `Collection` object will now work
correctly when passed a `Multiset`.  The challenge is that the
`Collection` interface requires several methods that are not included
in the provided `Multiset` class.

The optional methods `removeAll` and `retainAll` must return an
`UnsupportedOperationException`.

You may use the following implementation of the `hashCode` method:
```java
      /**
       * The role of the hashCode method will be addressed later in the semester.
       *
       * @return 1, always 1.
       */
      @Override
      public int hashCode() {
        return 1;
      }
```

All other `Collection` methods must be implemented, including those
that are described as optional.
The UML of `Multiset` interface is below for your reference:


``` mermaid
classDiagram
class Multiset {
    <<Interface>>
    +add(item: E) boolean
    +add(item: E, occurances: int) int
    +clear()
    +contains(item: Object) boolean
    +getCount(item: Object) int
    +equals(other: Object) boolean
    +iterator() Iterator&lt;E&gt;
    +remove(item: Object) boolean
    +size() int
    +toString() String
}
```


You may use the following JUnit tests to confirm that your code
matches the specification.

* [MultisetTest.java](code/MultisetTest.java) - This abstract class defines
  testing methods for each of the methods included in the `Multiset`
  interface.  *Any* correct implementation should pass these tests.
* [ArrayListMultisetTest.java](code/ArrayListMultisetTest.java) - Subclass
  of `MultisetTest` that can be used to test your `ArrayListMultiset`
  implementation.



## Part 4 -  Building a Better Data Structure

The modifications so far have improved the usability of our original
`Multiset` class, but they have not improved the efficiency. The
current implementation is terribly inefficient in terms of both space
and time.

Consider the following code snippet:
```java
	Multiset<String> set = new ArrayListMultiset<>();
	for (int i = 0; i < 10000; i) {
	   set.add("Harrisonburg");
	}
```

After this code executes the `ArrayList` inside `set` will contain
10,000 copies of the string `"Harrisonburg"`.

It would be much more efficient to store a single copy of
`"Harrisonburg"` along with a counter.  Subsequent calls to `add` would
then increment the counter without actually increasing the number of
objects stored in the `ArrayList`.

For this stage of the project you will create a new implementation of
the `Multiset` interface named `CounterMultiset`.
Instead of storing duplicate objects, this class should maintain a single copy of each object paired with a corresponding counter to track its occurrences.
The resulting class hierarchy should match the following UML:

![complete UML](multiset\images\multiset2.svg)

Once again, you must create the files inside the dashed red line.

You may test your finished implementation using the following JUnit tests:

* [CounterMultisetTest.java](code/CounterMultisetTest.java) - Subclass of `MultisetTest`.

### Implementation Tips

1. Don't be fooled by the fact that most of the methods in
  `Multiset.java` are simple one-liners.  This will not be the case
  for `CounterMultiset.java`.  For example, you will need to create a
  custom `Iterator` class for `CounterMultiset`. You won't be able to
  use the existing iterator of the `ArrayList` class.
2. Use the `@Override` annotation where appropriate!  This has several
  benefits.  It will prevent you from making some sneaky coding errors
  (overloading/duplicating methods instead of overriding them).  It
  will also allow you to avoid writing Javadoc comments for overridden
  methods: it is generally *not* necessary to provide Javadoc
  comments for overridden methods, as long as the description in the
  superclass or interface provides an adequate description of the methods
  behavior.
3. Instead of storing duplicate objects, this class **must** use a member from **Java Collections Framework** to maintain a single copy of each object along with a counter to track its occurrences. You need to determine the most appropriate Java Collection to effectively associate each unique object with its count (like the Collections lab).

Ignoring the advice above will negatively impact your grade, even if
your code passes all of the submission tests.

## Part 5 Demonstration Workload

It was claimed above that the counter implementation is much more
efficient than the `ArrayList` implementation for the Multiset ADT.
Strictly speaking, this claim depends on the actual sequence of
operations performed.  Take a few minutes to think about scenarios
where the `CounterMultiset` will have an advantage and scenarios where
it will not, then complete the following driver class so that it
conforms to the Javadoc comments.

[WorkloadDriver.java](code/WorkloadDriver.java)


## Submission and Grading

 The project will be graded as follows:

<table border="1" cellpadding="3" cellspacing="0">

<tr>
<td>Gradescope Functionality Tests for Parts 1 & 2</td><td>10%</td>
</tr>

<tr>
<td>Gradescope Functionality Tests for Parts 3 & 4</td><td>60%</td>
</tr>

<tr>
<td>Gradescope Style Checks for Parts 3 & 4</td><td>10%</td>
</tr>

<tr>
<td>Gradescope Timing Tests for Part 5</td><td>10%</td>
</tr>

<tr>
<td>Gradescope Instructor Style Points</td><td>10%</td>
</tr>

</table>

Submissions that fail *any* functionality tests will receive at most
75% of the available points for that component of the grade.

## Looking Ahead

The counter-based Multiset that you developed is, in
general, much more efficient than the terrible implementation we
provided. This raises the question of whether it is possible to
develop an even *more* efficient implementation.  It is.  We'll see
several data structures later in the semester that could be used to
create much better implementations of this ADT.

## Acknowledgments

The `Multiset` interface used for this project is based on a similar
interface included with the the
[Guava](https://github.com/google/guava) Google Java libraries.
