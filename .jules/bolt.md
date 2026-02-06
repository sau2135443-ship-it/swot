## 2024-10-25 - [Swot String Optimization]
**Learning:** Optimizing `checkSet` from O(N^2) to O(N) via reversed string building was overshadowed by file system I/O in `findSchoolNames` for domains missing from `tlds.txt`. Benchmark results were noisy and dominated by I/O.
**Action:** When benchmarking, isolate the specific function (CPU bound) from I/O bound operations if possible, or verify algorithmic complexity improvements theoretically when noise is high.
