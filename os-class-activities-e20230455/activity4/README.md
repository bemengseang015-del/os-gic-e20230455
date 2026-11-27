# Class Activity 4 — Shared File API: C++ Mutex & Java synchronized

## 1. Student Information

| Field | Details |
|---|---|
| Student A |Be Mengseang |
| Student ID | e20230455 |
| Student B (Partner) | Borin Powiney |
| Partner Student ID | e20231335 |
| Server IP Address |192.168.71.175 |

## 2. Objective

The objective of this activity is to understand race conditions when multiple clients update a shared file and how synchronization protects shared resources.

We implemented a shared score server using:

- C++ without mutex
- C++ with `std::mutex` and `std::lock_guard`
- Java without `synchronized`
- Java with the `synchronized` keyword

Each client sends an update request to the server. The server handles the requests using separate threads and updates `shared_score.txt`.

## 3. Project Structure

```text
activity4/
├── README.md
├── shared_score.txt
├── screenshots/
│   ├── cpp_before_mutex.png
│   ├── cpp_after_mutex.png
│   ├── java_before_synchronized.png
│   └── java_after_synchronized.png
├── cpp_before/
│   ├── server_no_mutex.cpp
│   └── client.cpp
├── cpp_after/
│   ├── server_mutex.cpp
│   └── client.cpp
├── java_before/
│   ├── ScoreServerNoSync.java
│   └── ScoreClient.java
└── java_after/
    ├── ScoreServerSync.java
    └── ScoreClient.java
```

## 4. Implementation

### Task 1 — C++ Before Mutex

- Server port: `9001`
- Uses a separate thread for each client.
- Updates the shared score without a mutex.
- A delay is included in the update process to help demonstrate possible race conditions.

### Task 2 — C++ After Mutex

- Server port: `9002`
- Uses `std::mutex` to protect the shared score.
- Uses `std::lock_guard<std::mutex>` to manage locking automatically.
- Protects the read-modify-write operation.

### Task 3 — Java Before synchronized

- Server port: `9011`
- Uses a separate thread for each client.
- Updates the shared score without synchronization.
- A delay is included to help demonstrate possible race conditions.

### Task 4 — Java After synchronized

- Server port: `9012`
- Uses the Java `synchronized` keyword.
- The `updateScore()` method is declared as:

```java
public static synchronized int updateScore(String studentName)
```

- Synchronization protects the complete score update operation.

## 5. Testing Results

Each client is intended to send 10 requests. The expected final score is:

```text
10 + 10 = 20
```

| Implementation | Test performed | Final score |
|---|---|---:|
| C++ Before Mutex | Sequential client test | 20 |
| C++ After Mutex | Sequential client test | 20 |
| Java Before synchronized | Sequential client test | 20 |
| Java After synchronized | Concurrent client test | 20 |

**Testing observations:**

- The sequential tests completed successfully with a final score of 20.
- The Java synchronized concurrent test was verified with both clients running concurrently.
- Student A received odd-numbered scores from 1 to 19.
- Student B received even-numbered scores from 2 to 20.
- The final shared score was 20.
- No lost update was observed in the recorded tests.

Note: The unsafe versions have not yet demonstrated a lost update in a verified concurrent test. A race condition is possible even when a particular test run produces the expected score.

## 6. Screenshots

### C++ Before Mutex

![Screenshot](screenshots/cpp_before_mutex.png)

### C++ After Mutex

![Screenshot](screenshots/cpp_after_mutex.png)

### Java Before synchronized

![Screenshot](screenshots/java_before_synchronized.png)

### Java After synchronized

![Screenshot](screenshots/java_after_synchronized.png)

## 7. Discussion Questions

### 1. Why should clients send requests to the server instead of writing to the shared file directly?

Clients send requests to the server so that the server controls access to the shared file. This prevents clients from independently modifying the same resource and allows the server to manage synchronization.

### 2. Why does the server still have a race condition before using mutex or synchronized?

The server creates multiple threads to handle clients. Without synchronization, two threads may read the same score before either writes the updated score. This can cause one update to overwrite another.

### 3. In C++, what does `std::lock_guard<std::mutex>` protect?

It protects the critical section that accesses and updates the shared score. It automatically locks the mutex when created and unlocks it when it goes out of scope.

### 4. In Java, what does `synchronized` protect?

It ensures that only one thread at a time can execute the synchronized static method for that class. This protects the score's read-modify-write operation.

### 5. Why is the expected final score 20?

Student A sends 10 requests, and Student B sends another 10 requests. Each request increases the score by one, so the expected final score is 20.

### 6. What could happen if two separate servers update the same file simultaneously?

They could overwrite each other's changes because their synchronization mechanisms may not coordinate across separate server processes. A shared inter-process locking mechanism or a database transaction would be needed.

## 8. Reflection

Through this activity, I learned how race conditions can occur when multiple threads access and modify a shared resource.

In C++, `std::mutex` and `std::lock_guard` protect the critical section. In Java, the `synchronized` keyword provides a mechanism to control access to shared data.

I also learned that synchronization is important when building concurrent applications because it helps prevent lost updates and maintain data consistency.

## 9. Conclusion

This activity demonstrated how multiple clients can communicate with a server to update a shared file. It also showed how synchronization mechanisms in C++ and Java help protect shared resources when multiple threads execute concurrently.
