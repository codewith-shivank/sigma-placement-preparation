# static and this Keywords

Code: [StaticAndThisDemo.java](./StaticAndThisDemo.java)

## आसान समझ

हर `Student` object का अपना `name` है। `this.name` current object का name set
और दिखाता है। `studentCount` static है, इसलिए दोनों objects के बीच साझा रहता
है और हर constructor call पर बढ़ता है।

## Pseudocode

```text
START
    CREATE Student "Asha"
        SET this object's name
        INCREASE shared studentCount
    CREATE Student "Ravi"
        SET this object's name
        INCREASE shared studentCount
    DISPLAY both names
    DISPLAY studentCount
END
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Create Student Asha]
    B --> C[Set this.name and increase shared count]
    C --> D[Create Student Ravi]
    D --> E[Set this.name and increase shared count]
    E --> F[Display both students]
    F --> G[Display shared count]
    G --> H([End])
```
