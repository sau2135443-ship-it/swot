## 2025-02-18 - StringBuilder.insert Performance
**Learning:** `StringBuilder.insert(0, ...)` is O(N) where N is the current length. In a loop, this becomes O(N^2).
**Action:** Use `StringBuilder.append` (O(1)) whenever possible. If building strings in reverse order, try to reverse the logic or data structure instead of using `insert(0)`.
