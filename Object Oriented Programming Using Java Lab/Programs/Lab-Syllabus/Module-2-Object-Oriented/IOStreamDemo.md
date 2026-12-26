# I/O Streams

Code: [IOStreamDemo.java](./IOStreamDemo.java)

## आसान समझ

Output stream में byte `65` लिखता है। Input stream उसी byte को पढ़ता है।
`(char)` उसे अक्षर `A` में बदलता है।

## Pseudocode

```text
START
    WRITE byte 65 to output stream
    READ byte from input stream
    CONVERT byte to character
    PRINT character
END
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Write byte 65 to output stream]
    B --> C[Read byte from input stream]
    C --> D[Convert byte to character]
    D --> E[Print character]
    E --> F([End])
```
