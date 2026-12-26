# String Class and Operations

Code: [StringOperationsDemo.java](./StringOperationsDemo.java)

## आसान समझ

`equals` spelling और case दोनों देखता है; `"Java"` और `"JavAa"` समान नहीं हैं।
`compareTo` समान content पर 0 देता है। `concat` नया String लौटाता है।

## Pseudocode

```text
START
    SET word = "Java"
    PRINT its length
    PRINT it in uppercase
    PRINT its first character
    PRINT whether it equals "JavAa"
    PRINT substring from index 1 up to (not including) 3
    PRINT comparison with "Java"
    PRINT word joined to " Lab", then PRINT original word
END
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Set word = Java]
    B --> C[Print length]
    C --> D[Print uppercase word]
    D --> E[Print first character]
    E --> F[Check and print equals result]
    F --> G[Print substring and comparison]
    G --> H[Print joined string and original]
    H --> I([End])
```
