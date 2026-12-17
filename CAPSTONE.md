# Capstone — a Word Frequency Tool

Ten steps taught the constructs one at a time. Real programs use them all at once, and
switching between them fluidly is the actual skill. This capstone is one small command-line
tool that touches every step.

There is **no solutions file** for this one. That is deliberate: the tests are your
specification, and working from a spec rather than a model answer is what you will be doing
from here on.

If you also did `python_tutor`, this is the same program with the same expected output — so
you can put the two side by side and see exactly what Java's records and streams buy you, and
what they cost.

## What you are building

```bash
$ mvn -q compile
$ java -cp target/classes capstone.WordFreq capstone/sample.txt 3
capstone/sample.txt: 25 words, 14 distinct
1. the 7
2. cat 2
3. dog 2
```

`cat` and `dog` both appear twice, as do `mat` and `on` — the alphabetical tie-break is what
decides the order.

## Where each step shows up

| Step | Where you will need it |
|---|---|
| 1 Values, formatting | Every line of output; `Integer.parseInt` for the count |
| 2 Conditionals | Missing file, missing argument, bad count |
| 3 Loops & arrays | Numbering the report lines; the array from `split` |
| 4 Strings | `toLowerCase`, `split`, `replaceAll`, `StringBuilder` |
| 5 Collections | The `Map<String, Long>` of counts |
| 6 Methods & exceptions | `loadText` catching `IOException`; parsing the count safely |
| 7 Records | `Report` |
| 8 Interfaces | `Comparator` chaining in `topN` |
| 9 Optional | Optional: rewrite `loadText` to return `Optional<String>` (see below) |
| 10 Streams | `normalise`, `countWords`, `topN` — all one pipeline each |

## The specification

Fill in the stubs in `src/main/java/capstone/WordFreq.java`. Build it one method at a time,
top to bottom — each is testable before the next one exists:

```bash
mvn -q test -Dtest=WordFreqTest#normalise*
mvn -q test -Dtest=WordFreqTest#countWords*
mvn -q test -Dtest=WordFreqTest
```

### `normalise(String text)` → `List<String>`

Lower-case the text, split on whitespace, strip every character that is not a letter or a
digit off **both ends** of each word, and drop anything left empty.

```java
normalise("The cat, the CAT!")  ->  ["the", "cat", "the", "cat"]
normalise("don't")              ->  ["don't"]     only the ENDS are stripped
normalise("--- ...")            ->  []
normalise("")                   ->  []
```

`replaceAll("^[^a-z0-9]+|[^a-z0-9]+$", "")` strips both ends in one pass: `^` anchors to the
start, `$` to the end, `|` means "or".

Remember that `"".split("\\s+")` gives an array holding one empty string, not an empty
array — dropping empty words handles that for free.

### `countWords(List<String> words)` → `Map<String, Long>`

Step 10's `groupingBy` + `counting()`. Note the `Long`.

### `topN(Map<String, Long> counts, int n)` → `List<Map.Entry<String, Long>>`

Most frequent first, **ties broken alphabetically**:

```java
topN(Map.of("b", 2L, "a", 2L, "c", 1L), 2)  ->  [a=2, b=2]
```

Step 10's drill 4, returning whole entries rather than just keys. The tie-break is what makes
the output reproducible instead of dependent on the map's internals.

### `loadText(Path path)` → `String`

The file's contents, or `""` if it cannot be read. Step 6's `readOrEmpty`, unchanged.

### `record Report(String source, Map<String, Long> counts)`

```java
r.totalWords()     ->  3        the sum of all counts
r.distinctWords()  ->  2        how many different words
r.format(5)        ->  "a.txt: 3 words, 2 distinct\n1. the 2\n2. cat 1"
r.format()         ->  the same, defaulting to 5
r.toString()       ->  "Report[source=a.txt, distinct=2]"
```

First line is `<source>: <total> words, <distinct> distinct`, then one line per word as
`<position>. <word> <count>`, numbered from 1. **No trailing newline**, and a report with no
words is just the first line.

### `run(String[] args)` → `String`

```java
{}                        ->  "usage: java capstone.WordFreq <path> [count]"
{"missing.txt"}           ->  "missing.txt: file not found"
{"sample.txt"}            ->  the report, top 5
{"sample.txt", "3"}       ->  the report, top 3
{"sample.txt", "abc"}     ->  the report, top 5   (unparseable count -> default)
```

Returning the text instead of printing it is what makes this testable; `main` does the
printing.

**Watch out:** `loadText` returns `""` for a missing file *and* for an empty one, so it cannot
tell you which happened. `Files.exists(path)` can — and an empty file still deserves a report.

## When it passes

```bash
mvn -q test -Dtest=WordFreqTest
mvn -q compile
java -cp target/classes capstone.WordFreq capstone/sample.txt 3
```

## Extensions, in rough order of difficulty

Nothing tests these — that is the point. You are now working without a net, which is the
normal condition of writing software.

1. **A stop-word list.** Ignore `the`, `a`, `and`, `on`, `over`. Suddenly the report says
   something about the text rather than about English.
2. **Read several files** and merge the counts. `Map.merge` and `Collectors.toMap` both have
   a merge function for exactly this.
3. **`--min-length=4`** as a flag, so short words drop out.
4. **Return `Optional<String>` from `loadText`** instead of `""`, and let `run` decide what an
   absent file means. This removes the "empty or missing?" ambiguity that the `Files.exists`
   check works around — which is step 9's whole argument, arriving in real code.
5. **Sort by something else:** longest words, words appearing exactly once, or the ratio of a
   word's count to the total.
6. **Read from standard input** when the path is `-`, so the tool can be used in a pipe.
