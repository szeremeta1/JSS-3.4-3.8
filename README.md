# JSS 3.4-3.8 Exercises

This repository contains two small Java exercises from [Java Software Structures: Designing and Using Data Structures (Fourth Edition) by John Lewis and Joseph Chase]([url](https://www.pearson.com/en-us/pearsonplus/p/9780137618019?srsltid=AfmBOor2yjJy6aAno5x5Omi5Ek-0ByMAr3hFARf0OBqq4dEc0HGoOVnc)) that focus on stack usage and string manipulation.

## Contents
- `DropOutStack.java`: A generic stack implementation that keeps a fixed number of the most recent elements by dropping the oldest when capacity is reached.
- `WordReverser.java`: A console program that reverses each word in a sentence while preserving whitespace.

## Requirements
- Java 8 or newer

## Building
Compile the sources with `javac`:

```bash
javac DropOutStack.java WordReverser.java
```

This creates `DropOutStack.class` and `WordReverser.class` in the same directory.

## Running
Run either class with `java`:

```bash
java DropOutStack
```

```bash
java WordReverser
```

### Example: DropOutStack
```
3
4
3
2
```

### Example: WordReverser
```
Enter a sentence: hello world
Reversed words: olleh dlrow
```

## Notes
- `DropOutStack` demonstrates how a circular buffer can back a stack structure.
- `WordReverser` uses a `java.util.Stack` to reverse characters in-place for each word.
