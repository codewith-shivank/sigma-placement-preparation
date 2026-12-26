# AWT Controls

Code: [AwtControlsDemo.java](./AwtControlsDemo.java)

## आसान समझ

Program AWT `Frame` में controls रखता है। Bold label के साथ single-line name
और multi-line notes लिख सकते हैं। AM/PM में एक ही चुन सकते हैं; Student
checkbox अलग है। Course drop-down और days list दोनों में selection बदलकर देखें।
Submit का यहाँ मकसद सिर्फ Button दिखाना है; click handler के लिए
[EventHandlingDemo.java](./EventHandlingDemo.java) देखें। Window बंद करने पर
`windowClosing` उसे dispose करता है। इसे चलाने के लिए graphical desktop चाहिए।

## Pseudocode

```text
START
    CREATE AWT frame
    ADD labels, text inputs, selection controls, and button
    PACK frame to preferred control sizes
    WHEN window is closing
        DISPOSE the frame
    SHOW the frame
END
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Create AWT frame]
    B --> C[Add text inputs, selections, and button]
    C --> D[Pack and show frame]
    D --> E{Window closing?}
    E -- No --> D
    E -- Yes --> F[Dispose frame]
    F --> G([End])
```
