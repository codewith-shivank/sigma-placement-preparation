# Message Package Class

Code: [Message.java](./Message.java)

## आसान समझ

यह class `packageexample` package में है। इसका public `getText()` method एक
String लौटाता है। [PackageDemo](../PackageDemo.java) इस class को import करके
method चलाता है।

## Pseudocode

```text
START
    WHEN getText is called
        RETURN the package message
END
```

## Flowchart

```mermaid
flowchart TD
    A([getText called]) --> B[Return package message]
    B --> C([Return to caller])
```
