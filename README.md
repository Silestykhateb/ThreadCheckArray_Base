Search...
No results



Aa

Write a Hello World program in Java


public class Main {
public static void main(String[] args) {
System.out.println("Hello, World!");
}
}





@workspace Generate a comprehensive README.md for this project explaining: (1) The recursive multithreaded Subset Sum algorithm and thread synchronization; (2) The data structure refactoring to ArrayList<Integer>; (3) Code documentation with Javadoc; (4) Authors and Git collaboration roles; (5) Licensing under 'Braude College Academic License'.


Apply
# Project: Recursive Multithreaded Subset Sum Algorithm

## Overview

This project implements a recursive multithreaded algorithm to solve the Subset Sum problem using Java. The solution includes thread synchronization mechanisms to ensure data integrity and efficient parallel execution.

## Table of Contents

1. [Recursive Multithreaded Subset Sum Algorithm](#recursive-multithreaded-subset-sum-algorithm)
2. [Data Structure Refactoring](#data-structure-refactoring-to-arraylistinteger)
3. [Code Documentation with Javadoc](#code-documentation-with-javadoc)
4. [Authors and Git Collaboration Roles](#authors-and-git-collaboration-roles)
5. [Licensing](#licensing)

## Recursive Multithreaded Subset Sum Algorithm

The Subset Sum problem is a classic computer science problem where we need to find all subsets of a given set that sum up to a target value. The algorithm uses recursion and multithreading to divide the problem into smaller subproblems, each solved concurrently by different threads.

### Thread Synchronization

Thread synchronization is crucial in this implementation to avoid race conditions when multiple threads access shared resources (e.g., updating the solution list). We use Java's `synchronized` keyword and a `ConcurrentHashMap` to ensure that only one thread can modify the shared resource at a time.

## Data Structure Refactoring

To improve performance and readability, we refactored the data structure used for storing subsets from an array-based implementation to an `ArrayList<Integer>`. This change simplifies the code and enhances its ability to handle dynamic data sizes efficiently.

## Code Documentation with Javadoc

The project includes comprehensive Javadoc documentation to explain each class, method, and variable in the codebase. Javadoc is a tool that automatically extracts comments from source code and generates HTML documentation.

To generate the Javadoc documentation, you can run the following command:

```bash
javadoc -d docs src/main/java/com/example/*.java
```

## Authors and Git Collaboration Roles


### Authors

1. **Silesty Khateb (Student A)**
    - Refactored SharedData.java and ThreadCheckArray.java.
    - Added Javadoc documentation.
    - Generated the README.md documentation.

2. **Osama Asadi (Student B)**
    - Worked on the feature/arraylist-refactor-b branch.
    - Refactored TestThreadCheckArray.java and ThreadCheckArray.java.

### Git Collaboration Roles

- **Silesty Khateb (Student A)**: Refactored SharedData.java and ThreadCheckArray.java, added Javadoc, and generated README.md on the main branch.
- **Osama Asadi (Student B)**: Worked on the feature/arraylist-refactor-b branch, refactoring TestThreadCheckArray.java and ThreadCheckArray.java.


## Licensing

This project is documented under the "Braude College Academic License" designation, as specified in the course instructions.








