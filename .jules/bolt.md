## 2024-10-25 - Resource Leaks in Kotlin I/O
**Learning:** `bufferedReader().lineSequence()` in Kotlin does not automatically close the file reader when the sequence is consumed, potentially leading to file handle leaks.
**Action:** Always use `File.useLines { ... }` which ensures the reader is closed after the block executes.

## 2024-10-25 - String Manipulation Overhead
**Learning:** `StringBuilder.insert(0, ...)` has O(N) cost per insertion (shifting characters), making it O(N^2) for loop constructions. Also, `String.split()` and list reversal add significant allocation overhead for simple string checks.
**Action:** Use `lastIndexOf` and `substring` to iterate suffixes of a string directly without splitting or using `StringBuilder` when checking against a Set.
