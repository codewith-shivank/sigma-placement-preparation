# Methods

Code: [MethodsDemo.java](./MethodsDemo.java)

## आसान समझ

`add` के दो versions हैं। Compiler arguments की संख्या देखकर सही method चुनता है:
दो numbers पर `10`, तीन पर `12`। केवल return type बदलना overloading नहीं है।

## Pseudocode

```text
START
    CALL add(4, 6)
    PRINT returned sum
    CALL add(4, 6, 2)
    PRINT returned sum
END

add(first, second):
    RETURN first + second
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Call add with 4 and 6]
    B --> C[Return and print sum]
    C --> D[Call three-argument add and print 12]
    D --> E([End])
```
