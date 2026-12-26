# Unit 4 · Exceptions, threads और AWT

Revision PDF के पेज 3–9 और Programs 01–06। पहले हर example का output सोचें, फिर code चलाकर मिलाएँ। GUI examples को desktop पर चलाएँ; उनका result window में दिखता है।

## 1. Exceptions · पेज 3–4

| PDF program | क्या चलाएँ | क्या देखेंगे |
|---|---|---|
| 01 · पाँच keywords | [ExceptionHandlingDemo.java](../Programs/Revision-PDF/unit4/ExceptionHandlingDemo.java) | `Cannot divide by zero.` फिर `Division example finished.` |
| 02 · अपनी checked exception | [CustomExceptionDemo.java](../Programs/Revision-PDF/unit4/CustomExceptionDemo.java) | 80 valid है, 110 invalid: `Valid marks` फिर `Invalid marks` |

**Flow:** `try` में method call → divisor zero होने पर `throw` → matching `catch` → `finally`। पहले program में denominator को 2 करने पर `5` आएगा; catch skip होगा, लेकिन अंतिम message फिर भी आएगा। `finally` सामान्यतः दोनों paths पर चलता है, JVM के अचानक बंद होने पर इसकी guarantee नहीं है।

**throw vs throws:** `throw new InvalidMarks(...)` method के अंदर **एक object** भेजता है। Signature में `throws InvalidMarks` caller को possible **type** बताता है। `InvalidMarks extends Exception` checked है, इसलिए catch या declare करना ज़रूरी है। `ArithmeticException` और `NullPointerException` unchecked हैं; उनके लिए यह compiler की शर्त नहीं। `Error` अलग branch है (जैसे `OutOfMemoryError`), सामान्य input गलती नहीं।

**Boundary check:** 0 और 100 दोनों valid हैं; केवल `marks < 0 || marks > 100` invalid है।

## 2. Threads · पेज 5–6

| PDF program | तरीका | परिणाम |
|---|---|---|
| 03 · [MultithreadingDemo.java](../Programs/Revision-PDF/unit4/MultithreadingDemo.java) | `extends Thread`; दो named workers अपना `run()` चलाते हैं | `Thread 1` और `Thread 2`, किसी भी क्रम में |
| 04 · [RunnableDemo.java](../Programs/Revision-PDF/unit4/RunnableDemo.java) | `implements Runnable`; task को अलग `Thread` को दें | `Before start: NEW` → `Priority: 8` (सामान्य group में) → `Working: RUNNABLE` → `After join: TERMINATED` |

**क्यों दो तरीके?** Thread subclass खुद worker है। Runnable सिर्फ उसका काम है; task class किसी और class को भी extend कर सकती है। नया thread schedule करने के लिए `start()` एक बार call करें; सीधे `run()` करने पर वही caller thread काम करेगा। Priority 1–10 की scheduling hint है (सामान्य 5); अधिक priority का मतलब पहले finish होना नहीं है।

| Java state | कब? |
|---|---|
| NEW | Thread बनाया, start नहीं किया। |
| RUNNABLE | CPU पर चल रहा है **या** चलने को ready है। अलग official RUNNING state नहीं। |
| BLOCKED | किसी अन्य thread के पास मौजूद intrinsic (`synchronized`) lock का इंतज़ार। |
| WAITING | जैसे बिना timeout `join()`: caller दूसरे thread के खत्म होने का इंतज़ार करता है। |
| TIMED_WAITING | जैसे `Thread.sleep(100)`: सीमित समय का इंतज़ार। |
| TERMINATED | `run()` खत्म; उसी Thread को दोबारा start नहीं कर सकते। |

सामान्य रास्ता **NEW → RUNNABLE → TERMINATED** है। बीच की waiting states वैकल्पिक हैं, अनिवार्य सीढ़ियाँ नहीं। Program 04 में main का `join()` लौटने के बाद worker की अंतिम state पढ़ना विश्वसनीय है।

## 3. AWT hierarchy और controls · पेज 7

[Program 05 · AwtControlsDemo.java](../Programs/Revision-PDF/unit4/AwtControlsDemo.java) में name लिखें, notes की दूसरी line बनाएँ, फिर AM से PM चुनें। AM अपने आप हटता है क्योंकि दोनों का **CheckboxGroup** एक है। Student अलग checkbox है। Course एक drop-down (`Choice`) और days एक visible `List` है। Bold name-label पर `Font` लगा है।

```text
Object
├─ Component
│  ├─ Label, Button, Checkbox, Choice, List
│  ├─ TextComponent → TextField / TextArea
│  └─ Container
│     ├─ Panel
│     └─ Window → Frame / Dialog
└─ MenuComponent
   ├─ MenuBar
   └─ MenuItem → Menu
```

**Exam distinction:** Container दूसरे components रख सकता है। Frame एक top-level window है, Panel केवल grouping के लिए है। CheckboxGroup स्वयं Component नहीं है। AWT controls आम तौर पर operating system के native widgets इस्तेमाल करते हैं।

## 4. पाँच layout managers · पेज 8

[LayoutManagersDemo.java](../Programs/Revision-PDF/unit4/LayoutManagersDemo.java) चलाएँ। यह छोटा example GridLayout में दो buttons दिखाता है।

| Layout | पढ़ने का संकेत | Demo में कहाँ? |
|---|---|---|
| FlowLayout | left-to-right, जगह खत्म तो अगली row; Panel का default | ऊपर Next card toolbar |
| BorderLayout | NORTH, SOUTH, EAST, WEST, CENTER; Frame का default | toolbar NORTH, cards CENTER |
| GridLayout | बराबर आकार की rows और columns | पहले card की 2 × 2 grid |
| CardLayout | एक समय पर एक panel | Next card से दिखाई देने वाला panel बदलता है |
| GridBagLayout | अलग constraints से component placement | दूसरे card में दो buttons दिखते हैं |

## 5. Events और listeners · पेज 9

[Program 06 · EventHandlingDemo.java](../Programs/Revision-PDF/unit4/EventHandlingDemo.java) (`unit4.ButtonClickDemo`): **Click** दबाते ही console में `Button Clicked` दिखता है। यही **event delegation model** है: **Button (source) → ActionEvent (क्या हुआ) → registered ActionListener → actionPerformed (response)**। Listener register न हो तो अपना callback नहीं चलेगा।

[MouseKeyboardEventsDemo.java](../Programs/Revision-PDF/unit4/MouseKeyboardEventsDemo.java) (`unit4.MouseKeyboardEventsApp`) में ये क्रियाएँ करें:

| क्रिया | Listener / callback | Console output |
|---|---|---|
| Frame के अंदर click | MouseListener / mouseClicked | `Mouse Clicked` |
| Frame पर focus होने पर key दबाएँ | KeyListener / keyPressed | `Key Pressed` |

MouseListener के अन्य callbacks pressed/released/entered/exited हैं; key events pressed/released/typed होते हैं। Adapter का लाभ: सभी callbacks लिखने के बजाय सिर्फ ज़रूरी method override करें।
