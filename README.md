# JavaPlus

Java with some extra steps. Forked from OpenJDK 25 updates. Modifies the Javac compiler directly,
so code written using JavaPlus will not compile on other compilers.

## Features

### String indexing

```java
String test = "HELLO WORLD";
char first = test[0];        // H
```

Desugars to `String.charAt`, indices are read-only.

### String slicing

```java
test[0..1];  // "HE"     inclusive end
test[0..<1]; // "H"      exclusive end
test[6..];   // "WORLD"  open end
test[..4];   // "HELLO"  open start
test[..<5];  // "HELLO"  open start, exclusive end
```

Desugars to `String.substring`.

### Enhanced while loops

```java
while (String val = peek(); val != null) {
    System.out.println(val);
    advance();
}
```

Initializer runs before every iteration, as such `val` is a fresh variable in each iteration
and may be captured in lambdas. `continue` re-evaluates the initializer.