# Interface

Code: [InterfaceDemo.java](./InterfaceDemo.java)

## आसान समझ

`Document` interface `Printable` और `Titled` को extend करता है। `Report`
दोनों methods की public implementation देता है। Interface reference से
`print()` और `title()` दोनों call किए जा सकते हैं।

## Pseudocode

```text
START
    CREATE Report with a Document reference
    CALL print
    DISPLAY report message
    PRINT its title
END
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Create Report as Document]
    B --> C[Call print]
    C --> D[Display report message]
    D --> E[Print title]
    E --> F([End])
```
