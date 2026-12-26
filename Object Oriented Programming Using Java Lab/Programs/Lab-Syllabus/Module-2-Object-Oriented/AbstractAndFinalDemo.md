# Abstract Class and final Keyword

Code: [AbstractAndFinalDemo.java](./AbstractAndFinalDemo.java)

## आसान समझ

`Shape` का abstract `area()` method `Circle` में पूरा किया गया है। `radius`
final है, इसलिए उसकी value बदल नहीं सकती।
`printArea()` final method है: subclass उसे override नहीं कर सकती।
`Circle` final class है: उससे नई subclass नहीं बनाई जा सकती।

## Pseudocode

```text
START
    CREATE Circle with radius 3
    CALCULATE circle area
    PRINT area
END
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Create Circle with radius 3]
    B --> C[Calculate area in Circle]
    C --> D[Print area]
    D --> E([End])
```
