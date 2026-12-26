# Event Handling

Code: [EventHandlingDemo.java](./EventHandlingDemo.java)

## आसान समझ

Button के साथ `ActionListener` register किया गया है। Click होने पर
`actionPerformed` चलता है और label का text बदलता है। Window closing event
frame को बंद करता है। इसे चलाने के लिए graphical desktop चाहिए।

## Pseudocode

```text
START
    CREATE frame, label, and button
    REGISTER button click listener
    WHEN button is clicked
        CHANGE label text
    WHEN window is closing
        DISPOSE the frame
    SHOW the frame
END
```

## Flowchart

```mermaid
flowchart TD
    A([Start]) --> B[Create frame, label, and button]
    B --> C[Register click listener]
    C --> D[Show frame and wait for event]
    D --> E{Which event happened?}
    E -- Button clicked --> F[Change label text]
    F --> D
    E -- Window closing --> G[Dispose frame]
    G --> H([End])
```
