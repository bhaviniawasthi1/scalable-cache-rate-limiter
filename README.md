# Scalable In-Memory Cache & Rate Limiter (Java)

## Overview
This project implements two core backend infrastructure components commonly used in real-world systems:

1. A **thread-safe in-memory LRU (Least Recently Used) cache**
2. A **token bucket based rate limiter**

The goal of this project is to demonstrate scalable system design, efficient data structure usage, and concurrency handling in Java.

---

## Features

### In-Memory LRU Cache
- O(1) time complexity for `get` and `put`
- Uses **HashMap + Doubly Linked List**
- Thread-safe using synchronized methods
- Automatic eviction of least recently used entries

### Token Bucket Rate Limiter
- Controls request throughput using token bucket algorithm
- Time-based token refill mechanism
- Thread-safe under concurrent access
- Allows controlled bursts while enforcing limits

---

## Design & Architecture

### LRU Cache Design
- **HashMap** for fast key-to-node lookup
- **Doubly Linked List** to maintain access order
- Most recently used items are kept near the head
- Least recently used items are evicted from the tail

### Rate Limiter Design
- Token bucket holds a fixed number of tokens
- Tokens refill at a fixed rate per second
- Each request consumes one token
- Requests are rejected when tokens are exhausted

---

## Thread Safety
Both components are designed to be thread-safe:
- Public operations are synchronized
- Prevents race conditions during concurrent access
- Ensures data consistency in multi-threaded environments

---

## Technologies Used
- Java
- Data Structures & Algorithms
- Multithreading & Concurrency
- Git & GitHub

---

## How to Run
1. Clone the repository
2. Compile and run `Main.java`
3. Observe cache behavior and rate-limiting output

---

## Future Enhancements
- Per-user rate limiting
- Metrics and logging
- Lock optimization for higher throughput
- Configurable eviction policies (LFU, FIFO)

---

## Author
Bhavini Awasthi
