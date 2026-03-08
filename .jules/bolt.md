## 2024-05-20 - Cache Android Resource Array Length in Loops
**Learning:** Calling `getResources().getStringArray(R.array.xxx).length` inside a loop condition fetches and instantiates the array resource on every iteration, which is extremely slow (~10,000x slower in Java benchmarks due to unnecessary allocations and method overhead).
**Action:** When initializing arrays derived from resources, always cache the array length or use the length of the destination array in the loop condition to avoid redundant `getResources()` calls.
