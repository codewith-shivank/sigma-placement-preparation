# Access Modifiers

Code: [AccessModifiersDemo.java](./AccessModifiersDemo.java)

## आसान समझ

Example class में `public`, `protected`, package-private और `private` fields
हैं। Program पहले तीन fields को उसी package से पढ़ता है। `private` field को
सीधे पढ़ने के बजाय getter method से access करता है।

## Pseudocode

```text
START
    CREATE an Example object
    PRINT its public field
    PRINT its protected field
    PRINT its package-private field
    CALL getter and PRINT the private field
END
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Create Example object]
    B --> C[Print public field]
    C --> D[Print protected field]
    D --> E[Print package-private field]
    E --> F[Call getter for private field]
    F --> G[Print returned value]
    G --> H([End])
```
