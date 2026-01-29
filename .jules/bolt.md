## 2024-05-22 - String Manipulation Bottlenecks in Domain Validation
**Learning:** `StringBuilder.insert(0, ...)` for checking domain suffixes is O(N^2) and inefficient. Eagerly splitting strings into lists (`split('.').reversed()`) creates unnecessary object allocations when many checks can be resolved by simple string suffix lookups.
**Action:** Prefer `lastIndexOf` and `substring` for suffix checks to avoid list allocations and copying. Delay expensive operations (splitting, filesystem access) until necessary.
