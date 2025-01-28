# Lab 2: Practicing Iterator/Iterable Implementation

In this lab, you will review and create three iterators and submit
the assignment through Gradescope.

## Files
Download the following files:

*  <a href="code/BackScanner.java">BackScanner.java</a> (Completed)
*  <a href="code/IteratorDriver.java">IteratorDriver.java</a> (Completed)
*  <a href="code/SkipScanner.java">SkipScanner.java</a> 
*  <a href="code/NGramScanner.java">NGramScanner.java</a>
*  <a href="code/SkipScannerTest.java">SkipScannerTest.java</a> 
*  <a href="code/SkipScannerGenericTest.java">SkipScannerGenericTest.java</a> 
*  <a href="code/NGramScannerTest.java">NGramScannerTest.java</a>

The file [iterators.zip](iterators.zip) contains all of these files in single download.

!!! note "Package Declaration"
    The files do NOT include a package declaration!

    You are free to put the files in any package you like. We recommend `labs.iterators` or something similar.

## Part 1 - Review an Iterable
Take a few minutes to read over the file `BackScanner.java` to make sure you understand
how it works.  You can test it using the provided driver (`IteratorDriver.java`)

## Part 2 - Implement a Skip Iterator
Complete `SkipScanner.java` so that it conforms to the provided
javadoc comments.  You can test your iterator with the
`SkipScannerTest` JUnit tests.

## Part 3 - Implement a Skip Iterator with Generics
Make a copy of your working `SkipScanner.java` class to a new file named
`SkipScannerGeneric.java`.  Change the `SkipScannerGeneric` class 
so that instead of accepting an array of Strings it will accept an array
containing any type of object.

## Part 4 - Implement a NGram iterator
Complete `NGramScanner.java` so that it conforms to the provided
javadoc comments.  You can test your iterator with the
`NGramScannerTest` JUnit tests.


## Lab Submission
Submit the following files through [Gradescope](https://www.gradescope.com):

* `SkipScanner.java`
* `NGramScanner.java`
* `SkipScannerGeneric.java`


## Going Further

If you have extra time, implement a `PrimesGenerator` class that
implements `Iterable<Integer>`. Your class should make it possible to
iterate over prime numbers as in the following example:

```java
	public static void main(String[] args) {
		for (int p : new PrimesGenerator(10)) {
			System.out.println(p);
		}
	}
```

In this case, the expected output would be the first ten primes:

```
2
3
5
7
11
13
17
19
23
29
```
There is nothing to submit for this additional exercise.