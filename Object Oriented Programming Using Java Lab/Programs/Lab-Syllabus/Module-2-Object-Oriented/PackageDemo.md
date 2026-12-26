# Defining and Importing Packages

Code: [PackageDemo.java](./PackageDemo.java) and
[Message.java](./packageexample/Message.java)

## आसान समझ

`Message` class `packageexample` package में defined है। `PackageDemo` उसे
`import` करके object बनाता है और उसका public method call करता है। Compile करते
समय दोनों Java files साथ दें।

## Pseudocode

```text
START
    IMPORT Message from packageexample
    CREATE Message object
    CALL getText
    PRINT returned text
END
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Import packageexample.Message]
    B --> C[Create Message object]
    C --> D[Call getText]
    D --> E[Print returned text]
    E --> F([End])
```
