# Single and Multidimensional Arrays

Code: [ArraysDemo.java](./ArraysDemo.java)

## आसान समझ

`scores` की हर value enhanced `for` loop से print होती है। `matrix[1][0]`
दूसरी row की पहली value है। Output: `10 20 30 3`।

## Pseudocode

```text
START
    SET scores = [10, 20, 30]
    FOR EACH score IN scores: PRINT score and a space
    SET matrix = [[1, 2], [3, 4]]
    PRINT matrix at row 1, column 0
END
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Set scores array]
    B --> C[Print each score with a space]
    C --> D[Set 2D matrix]
    D --> E[Print value at row 1, column 0]
    E --> F([End])
```
