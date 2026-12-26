# Constructor Overloading

Code: [ConstructorOverloadingDemo.java](./ConstructorOverloadingDemo.java)

## आसान समझ

`Book` में दो constructors हैं। बिना argument वाला constructor `this(...)` से
दूसरे constructor को call करके default title देता है।

## Pseudocode

```text
START
    CREATE book with no argument
    CREATE book with title "Java"
    PRINT both titles
END
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Create Book with no argument]
    B --> C[Set default title]
    C --> D[Create Book with title Java]
    D --> E[Print both titles]
    E --> F([End])
```
