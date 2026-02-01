## 2024-10-24 - String Manipulation for Domain Validation
**Learning:** Replacing `split('.').reversed()` and `StringBuilder.insert(0)` with `getDomain()` and `lastIndexOf`/`substring` traversal reduces intermediate object allocations (List, Iterator) and avoids O(N^2) string construction. While microbenchmark gains were modest, the memory pressure reduction is theoretically sound for high-throughput scenarios.
**Action:** Prefer direct string traversal over splitting when only suffixes are needed.
