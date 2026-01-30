## 2024-05-22 - [Optimizing Domain Suffix Checks]
**Learning:** `StringBuilder.insert(0, ...)` inside a loop is a performance killer for string construction (O(N^2)). Using `lastIndexOf` on the original string allows checking suffixes without new allocations or shifting data. Also, deferring `split` operations until necessary avoids allocations on hot paths.
**Action:** Always prefer string traversal over reconstruction when checking substrings/suffixes. Check sets with full strings instead of parts list if possible.
