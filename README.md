# Assignment 3: Sorting and Searching Algorithm Analysis System
# Student: Dinmukhamed Tamdybek
# Group: SE-2512
## Project Overview

This project implements and compares three algorithms:

- Bubble Sort (basic sorting)
- Quick Sort (advanced sorting)
- Binary Search (searching)

The goal of the project is to analyze how algorithm performance changes depending on input size and data type. Execution time is measured using `System.nanoTime()`.

---

## Selected Algorithms

### Bubble Sort
Bubble Sort repeatedly compares adjacent elements and swaps them if they are in the wrong order. It is simple but inefficient for large datasets.

Time Complexity:
- Best: O(n)
- Average: O(n²)
- Worst: O(n²)

---

### Quick Sort
Quick Sort uses a divide-and-conquer approach. It selects a pivot, partitions the array, and recursively sorts subarrays.

Time Complexity:
- Best: O(n log n)
- Average: O(n log n)
- Worst: O(n²)

---

### Binary Search
Binary Search works on sorted arrays and repeatedly divides the search space in half.

Time Complexity:
- Best: O(1)
- Average: O(log n)
- Worst: O(log n)

---

## Experimental Setup

Array sizes used:
- Small: 10 elements
- Medium: 100 elements
- Large: 1000 elements

Input types:
- Random arrays
- Already sorted arrays

Execution time measured in nanoseconds.

---

## Experimental Results

| Size | Input Type | Bubble Sort (ns) | Quick Sort (ns) | Binary Search (ns) |
|------|-----------|------------------|-----------------|--------------------|
| 10   | Random    | 7600             | 6600            | 2500               |
| 10   | Sorted    | 1900             | 3700            | 1200               |
| 100  | Random    | 252000           | 31200           | 1200               |
| 100  | Sorted    | 4500             | 115500          | 1300               |
| 1000 | Random    | 6458200          | 110800          | 2100               |
| 1000 | Sorted    | 5300             | 21200           | 900                |

---

## Analysis

### Which sorting algorithm performed faster? Why?

Quick Sort performed significantly faster on random data, especially as the array size increased. This is because its average time complexity is O(n log n), while Bubble Sort is O(n²).

---

### How does performance change with input size?

As the input size increases:
- Bubble Sort time grows very rapidly
- Quick Sort scales much better

For example:
- At size 1000, Bubble Sort took 6,458,200 ns
- Quick Sort took only 110,800 ns

This confirms theoretical complexity differences.

---

### How does sorted vs unsorted data affect performance?

- Bubble Sort performs very well on sorted arrays because it stops early (O(n))
- Quick Sort can perform worse on sorted arrays depending on pivot choice

In the results:
- Bubble Sort was extremely fast on sorted arrays
- Quick Sort became slower than expected on sorted data

---

### Do the results match Big-O complexity?

Yes.

- Bubble Sort shows quadratic growth (O(n²))
- Quick Sort shows near O(n log n) behavior on random data
- Binary Search remains consistently fast (O(log n))

---

### Which searching algorithm is more efficient? Why?

Binary Search is very efficient because it eliminates half of the array at each step. It performs consistently fast across all input sizes.

---

### Why does Binary Search require a sorted array?

Binary Search relies on comparing the middle element and deciding whether to search left or right. This logic only works if the array is sorted.

---

## Screenshots

Add screenshots here:

- Program output
- Runs for different array sizes
- Comparison results

Example:

![Output](docs/screenshots/Output.png)

---

## Reflection

This project demonstrated the practical difference between simple and advanced algorithms. While Bubble Sort is easy to implement, it becomes extremely inefficient for large datasets. Quick Sort is more complex due to recursion and partitioning, but it provides much better performance.

The experiment also showed that real performance depends not only on algorithm complexity but also on input data. For example, Bubble Sort performs very well on already sorted arrays, while Quick Sort performance can vary depending on pivot selection.

One challenge was understanding how Quick Sort partitions the array and ensuring correct implementation of recursion. Another important insight was that Binary Search requires sorted data, which connects sorting and searching in a pipeline.