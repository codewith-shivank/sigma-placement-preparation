# Multiple Threads

Code: [MultithreadingDemo.java](./MultithreadingDemo.java)

## आसान समझ

दो छोटे threads अपना message print करते हैं। `start()` दोनों threads को चलाता
है। उनका output किसी भी क्रम में आ सकता है।

## Pseudocode

```text
START
    CREATE Thread 1 to print its message
    CREATE Thread 2 to print its message
    START both threads
END
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Create two threads]
    B --> C[Start both threads]
    C --> D[Thread 1 prints its message]
    C --> E[Thread 2 prints its message]
    D --> F([End])
    E --> F
```
