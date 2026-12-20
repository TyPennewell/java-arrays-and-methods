# Java Arrays and Methods

Three small Java programs that pass **arrays into methods**, including a **2D array** loaded from a text file.

I wrote this code during class labs. This README and the sample data file were written by Claude (an AI assistant).

## The programs

| File | What it does | Ideas it shows |
|------|--------------|----------------|
| `testScores.java` | Asks how many tests you took and each score, prints the average, then adds a curve to every score and prints the new average. | Sizing an array from input, `void` methods that take an array, changing an array inside a method |
| `XOmethods.java` | Fills a 4-slot `char` array with random `X`s and `O`s and keeps trying until every slot matches, then says how many tries it took. | Methods that return a `char`, a `char[]` and a `boolean`, `Math.random()`, a `while` loop that stops on a condition |
| `StudentGradebook.java` | Reads 42 students and 5 test scores each from `studentgradebook.txt`. Prints the whole table, each student's average, and the top score on each test with who got it. | `Scanner` on a `File`, 2D arrays (`int[42][5]`), row-by-row and column-by-column loops, finding the max |

## Arrays change inside methods

In `testScores`, `curveAverage(scores, curve)` returns nothing, but the next `findAverage(scores)` still prints the higher average. Java passes the method a reference to the same array, so adding points to `arr[i]` changes the caller's `scores` too.

## Sample output

```
How many Tests do you have? 
3
Enter Test Score #1 (Whole Numbers only): 
80
Enter Test Score #2 (Whole Numbers only): 
90
Enter Test Score #3 (Whole Numbers only): 
70
The Average Test Score was: 80.0
How big of a curve would you like(Whole numbers only)? 
5
The Average Test Score was: 85.0
```

```
XXOX
OXOO
OOOO
All O's found.
it took 3 tries to get all the same
```

```
student01	95	62	56	72	70	
student02	69	63	61	98	89	
...
student01 Average: 71.0
student02 Average: 76.0
...
Test 1: 100 (student23) 
Test 2: 99 (student20) 
```

## About the data file

`studentgradebook.txt` is **made-up sample data** (`student01` to `student42` with random scores from 55 to 100). The file used in class held real classmates' grades, so it is not included here. The format is one header line, then one line per student: a username followed by 5 whole-number scores.

## Things to fix next time

The code is left as it was turned in. These are known quirks:

- `StudentGradebook` always reads exactly 42 students. A file with fewer lines crashes with `NoSuchElementException`, and extra lines are ignored. Counting the lines first, or looping `while (filein.hasNext())`, would fix this.
- On a tie for a test's top score, `HighestGrade` names only the first student with that score.
- Java method names usually start with a lowercase letter (`testScores`, `studentAverages`), and class names with an uppercase one (`TestScores`).
- `XOmethods` prints its last line with `print` instead of `println`, so the terminal prompt ends up on the same line.

## Run it

Run from the repo folder so `StudentGradebook` can find the data file:

```
javac -d bin src/*.java
echo "3 80 90 70 5" | java -cp bin testScores
java -cp bin XOmethods
java -cp bin StudentGradebook
```
