## 2024-10-18 - Domain Validation Optimization
**Learning:** `StringBuilder.insert(0)` and `split` operations in hot paths (like `checkSet`) cause significant allocation overhead. Iterating strings from the end using `lastIndexOf` avoids allocations and is cleaner.
**Action:** Prefer `lastIndexOf` and `substring` for suffix checks over splitting and reversing lists.
