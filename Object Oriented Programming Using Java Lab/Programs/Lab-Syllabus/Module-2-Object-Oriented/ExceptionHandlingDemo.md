# Exception Handling

Code: [ExceptionHandlingDemo.java](./ExceptionHandlingDemo.java)

## आसान समझ

Zero से divide करने पर `ArithmeticException` आती है। `catch` उसे संभालकर
message दिखाता है। `divide` पहले divisor जाँचता है: `throw` exception भेजता है,
`throws` method के signature में उसका type बताता है। यहाँ `ArithmeticException`
unchecked है, इसलिए declaration वैकल्पिक है। सामान्य execution में success और
failure दोनों के बाद `finally` चलता है; JVM अचानक बंद हो तो इसकी guarantee नहीं है।

## Pseudocode

```text
START
    SET numerator = 10 and denominator = 0
    TRY to divide numerator by denominator
    IF ArithmeticException occurs
        PRINT error message
    FINALLY
        PRINT finished message
END
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Set numerator = 10 and denominator = 0]
    B --> C[Try division]
    C --> D{Did division succeed?}
    D -- Yes --> E[Print result]
    D -- No --> F[Catch ArithmeticException and print message]
    E --> G[Run finally block]
    F --> G
    G --> H[Print finished message]
    H --> I([End])
```
