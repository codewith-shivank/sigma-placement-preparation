# Classes and Objects

Code: [ClassAndObjectDemo.java](./ClassAndObjectDemo.java)

## आसान समझ

`Student` class में `name`, `marks` और details दिखाने वाला method है। `new
Student()` एक object बनाता है। Program उस object में values रखकर method चलाता
है।

## Pseudocode

```text
START
    CREATE a Student object
    SET its name to "Asha"
    SET its marks to 88
    CALL showDetails
    PRINT the student's name and marks
END
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Create Student object]
    B --> C[Set name = Asha]
    C --> D[Set marks = 88]
    D --> E[Call showDetails]
    E --> F[Print name and marks]
    F --> G([End])
```
