# Java HashMap Fundamentals & Failure Modes

## Core Mechanics
- A `HashMap<K, V>` stores key-value pairs and requires **reference types** (objects) for both keys and values, just like `ArrayList<E>`.
- To store primitives like `int` or `double`, Java uses wrapper classes (`Integer`, `Double`, `Boolean`, `Character`).
- **Autoboxing:** Java automatically converts a primitive into its wrapper object when needed (for example, passing an `int` to a `HashMap<String, Integer>`).
- **Unboxing:** Converting a wrapper object back into its primitive type (for example, assigning an `Integer` to an `int`).

## What Breaks Without Guards (Failure Stories)

### 1. Unboxing a Missing Key (`NullPointerException`)
- **What happens:** Calling `map.get(missingKey)` returns `null` when the key does not exist. If your code unboxes that `null` into a primitive (like `int count = map.get(key);` or `map.get(key) + 1`), Java throws a `NullPointerException` at runtime.

### 2. Defensive Guard with `containsKey`
- Check whether the key exists before calling `.get(...)`, and return a safe fallback when missing:

```java
public double howMuchDoIOweTo(String toWhom) {
    if (this.owing.containsKey(toWhom)) {
        return this.owing.get(toWhom);
    }
    return 0.0;
}
```
for a class to be used as a HashMap's key, we need to define for it:

- the `equals` method, so that all equal or approximately equal objects cause the comparison to return true and all false for all the rest
- the `hashCode` method, so that as few objects as possible end up with the same hash value
