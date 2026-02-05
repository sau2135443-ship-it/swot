## 2024-05-22 - [O(N^2) String Construction in Domain Lookup]
**Learning:** The legacy `checkSet` function in `Swot.kt` used `StringBuilder.insert(0, ...)` inside a loop to verify domain suffixes, leading to O(N^2) complexity. This pattern significantly impacted performance for high-volume domain checks.
**Action:** Use reversed data structures where possible to allow `StringBuilder.append` (O(1) amortized) instead of prepending. For domain matching, storing reversed domains (e.g. 'edu.mit') allows linear construction.
