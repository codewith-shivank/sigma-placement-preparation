# Inheritance

Code: [InheritanceDemo.java](./InheritanceDemo.java)

## आसान समझ

`Dog` class, `Animal` class को extend करती है। इसलिए Dog object inherited
`eat()` method और अपना `bark()` method दोनों चला सकता है।
फिर `Puppy` अपने parent `Dog` से `bark()` लेता है (multilevel), और `Cat`
उसी `Animal` parent से `eat()` लेती है (hierarchical)।

## Pseudocode

```text
START
    CREATE a Dog object
    CALL inherited eat method
    CALL bark method
    CALL bark on a Puppy
    CALL eat on a Cat
END
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Create Dog object]
    B --> C[Call inherited eat method]
    C --> D[Call bark method]
    D --> E[Call inherited bark on Puppy]
    E --> F[Call inherited eat on Cat]
    F --> G([End])
```
