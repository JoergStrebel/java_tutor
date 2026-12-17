# Step 4 — Strings and StringBuilder

Text handling, plus the one Java trap that catches every single beginner and a good number
of professionals: **`==` does not compare Strings**. It compiles, it produces no warning, and
it is right often enough to lull you. Get this step into your fingers and you have removed a
whole class of bug from your future.

## Syntax card

```java
text.length()                    // a METHOD -- arrays use the field .length
text.charAt(0)                   // one character
text.substring(0, 3)             // index 0..2 -- second index EXCLUSIVE
text.substring(4)                // from 4 to the end
text.indexOf("Love")             // position, or -1 if absent
text.contains("Ada")             // boolean
text.startsWith("A")   text.endsWith("z")
text.strip()                     // whitespace off both ends
text.isEmpty()                   // length == 0
text.isBlank()                   // empty or only whitespace
text.toUpperCase()   text.toLowerCase()
text.replace("-", "+")           // plain text
text.replaceAll("[0-9]+", "#")   // regex
"-".repeat(20)
text.split(",")                  // -> String[]
text.split("\\s+")               // on runs of whitespace
String.join(", ", parts)         // separator FIRST

a.equals(b)                      // SAME TEXT   <- always use this
a.equalsIgnoreCase(b)
a.compareTo(b)                   // <0, 0, >0 -- for sorting
a == b                           // same OBJECT <- almost never what you want

StringBuilder sb = new StringBuilder();
sb.append("x").append(1);
sb.reverse();
sb.toString();
```

## What each piece does

**`==` compares identity, `.equals` compares content.** For objects, `==` asks "are these two
references pointing at the very same object in memory?". For text you almost always want
"do these say the same thing?", which is `.equals`.

The reason this bug survives so long is that `==` often *appears* to work:

```java
String a = "hello";
String b = "hello";
a == b            // true -- Java shares identical literals in a pool
```

Both names point at one shared literal, so `==` is true. But the moment the text is built at
run time — read from a file, typed by a user, concatenated from variables — it is a fresh
object and `==` becomes false while the text is identical. Your program then works on the
test data and fails in production. Run `Examples.java` to watch it happen.

**Put the literal on the left.** `"yes".equals(input)` cannot throw, even when `input` is
null, whereas `input.equals("yes")` throws `NullPointerException`. Free safety.

**Strings are immutable.** No method changes a String; they all return a new one. So this
does nothing at all:

```java
greeting.toUpperCase();              // return value discarded
greeting = greeting.toUpperCase();   // this is the one that works
```

Immutability is why Strings can be shared safely and why `mask` can return its argument
unchanged without anyone being able to tamper with it later.

**`substring`'s second index is exclusive.** `"Ada".substring(0, 3)` is the whole string, and
`substring(0, 1)` is the first character as a `String`. Same convention as Python slices.

**`split` takes a regex, not plain text.** `split(",")` happens to work because a comma means
itself. `split(".")` does not, because `.` means "any character" — you would need
`split("\\.")`. And `"\\s+"` is how you write the regex `\s+` in Java source: the compiler
eats one backslash, the regex engine sees the other.

**Splitting the empty string gives one empty string.** `"".split(",")` has length 1, not 0.
Guard for empty input explicitly — two of this step's drills fail without it.

**Use `StringBuilder` to build text in a loop.** `result += word` allocates a whole new String
each time round and copies everything so far into it, so a loop over *n* pieces does work
proportional to *n²*. `StringBuilder` keeps one growable buffer and appends. Outside a loop,
plain `+` is clearer and the compiler optimises it anyway.

## Compiler-error decoder

Only the first of these is a compile error. The rest are the ones that hurt precisely because
they are not.

```
error: bad operand types for binary operator '=='
```
You compared a `String` with an `int`, or similar. The compiler catches mismatched types —
but never `String == String`, which is exactly the problem.

```
error: cannot find symbol: method length
    array.length()
```
Arrays use the field `length`, Strings use the method `length()`. Everyone mixes these up.

```
Exception in thread "main" java.lang.StringIndexOutOfBoundsException:
    begin 0, end 5, length 3
```
`substring` or `charAt` went past the end. Valid indices are `0` to `length() - 1`, and
`substring`'s end index may equal `length()` but not exceed it.

```
Exception in thread "main" java.lang.NullPointerException:
    Cannot invoke "String.equals(Object)" because "input" is null
```
Java names the variable for you. Fix by swapping the operands: `"yes".equals(input)`.

```
Exception in thread "main" java.util.regex.PatternSyntaxException
```
`split` or `replaceAll` got an invalid regex — often an unescaped `.`, `|`, `(` or `[`.
Use `replace` instead of `replaceAll` when you mean literal text.

**And the silent one:** your comparison returns `false` although the two strings look
identical when printed. That is `==`. Change it to `.equals` and move on.

## Do the drills

```bash
java src/main/java/step04_strings/Examples.java
mvn -q test -Dtest=Step04Test
```

## Recall drill

From memory:

1. Two lines that compare two `String` variables correctly, and a comment saying why `==`
   is wrong.
2. A `StringBuilder` loop that builds `"1, 2, 3, 4, 5"` — with no trailing comma.
3. A line that splits `"a, b,  c"` into three words with no surrounding spaces.

Before starting step 5, re-type step 3's card from `CHEATSHEET.md` without looking.
