# super Keyword

Code: [SuperKeywordDemo.java](./SuperKeywordDemo.java)

## आसान समझ

`super.showMessage()` parent method चलाता है। उसके बाद Child अपना message
दिखाता है।
`speaker` का declared type `Parent` है, लेकिन actual object `Child` है।
इसीलिए सबसे पहले `Child.showMessage()` चुना जाता है (dynamic dispatch)।

## Pseudocode

```text
START
    CREATE Child
    CALL Child showMessage
        CALL Parent showMessage using super
        PRINT Child message
END
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Create Child]
    B --> C[Call Child showMessage]
    C --> D[Call Parent showMessage using super]
    D --> E[Print Child message]
    E --> F([End])
```
