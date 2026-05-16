# Stage 1

## Approach

Notifications are sorted based on:

1. Priority
   - Placement = Highest
   - Result = Medium
   - Event = Lowest

2. Latest notifications first

## Java Concepts Used

- ArrayList
- Comparator
- Collections.sort()
- LocalDateTime

## Future Improvement

For large scale systems:
- Priority Queue (Max Heap) can be used
- Faster insertion and retrieval
- Efficient top notifications management