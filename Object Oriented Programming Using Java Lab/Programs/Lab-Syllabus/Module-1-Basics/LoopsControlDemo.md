# Control Structures and Loops

Code: [LoopsControlDemo.java](./LoopsControlDemo.java)

## आसान समझ

`for` loop 1 से 3 तक odd/even जाँचता है। `while` countdown करता है। `do-while`
पहले चलता है, फिर condition जाँचता है, इसलिए कम-से-कम एक बार चलता है।

## Pseudocode

```text
START
    FOR number = 1 TO 3
        IF number is divisible by 2
            PRINT "even"
        ELSE
            PRINT "odd"
    SET count = 3
    WHILE count > 0
        PRINT count
        DECREASE count
    SET value = 1
    DO
        PRINT value
        INCREASE value
    WHILE value <= 2
END
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Set number = 1]
    B --> C{number <= 3?}
    C -- Yes --> D{number divisible by 2?}
    D -- Yes --> E[Print even]
    D -- No --> F[Print odd]
    E --> G[Increase number]
    F --> G
    G --> C
    C -- No --> H[Set count = 3]
    H --> I{count > 0?}
    I -- Yes --> J[Print count and decrease it]
    J --> I
    I -- No --> K[Set value = 1]
    K --> L[Print value and increase it]
    L --> M{value <= 2?}
    M -- Yes --> L
    M -- No --> N([End])
```
