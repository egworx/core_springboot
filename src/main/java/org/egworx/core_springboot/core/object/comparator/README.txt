Both Comparable and Comparator are interfaces used to sort objects, but they serve entirely different purposes.
- Comparable is used for natural ordering (the default way a class should be sorted).
- Comparator is used for custom or multiple sorting orders (sorting by different attributes or rules).

Key Differences
---------------

Feature              | Comparable                                  | Comparator
=================================================================================================================================
Package              | java.lang                                   | java.util
Method to Implement  | int compareTo(T o)                          | int compare(T o1, T o2)
Sorting Logic        | Implemented inside the actual domain class. | Implemented in a separate class or via lambda expressions.
Modifications        | Modifies the original class.                | Does not modify the original class.
Number of Strategies | Provides only one default sorting logic.    | Provides multiple different sorting strategies.
How to Call          | Collections.sort(list)                      | Collections.sort(list, comparator) or list.sort(comparator).

When to use which?
------------------
- Choose Comparable if you are the author of the class and there is an obvious, universal way to sort it (like sorting dates 
  chronologically).
- Choose Comparator if you are sorting third-party classes, or if you need the flexibility to toggle between sorting by name, 
  sorting by date, or sorting descending.