# Units 2–3 | Objects से inheritance और streams तक

नीचे **#07–#17** revision PDF के program numbers हैं, lab की numbering नहीं। Unit 2 पहले पढ़ें अगर classes नई हैं। Overloading बनाम overriding के exam answer के लिए **#14 और #08** साथ खोलें।

## Unit 2 · एक class और उसके objects (PDF पृ. 15–16)

| PDF | Program | Run करके क्या देखें? |
|---|---|---|
| पृ. 15 · शुरुआत | [Class और object](../Programs/Revision-PDF/unit2/ClassAndObjectDemo.java) | `Student` blueprint है; `new Student()` से बना object अपने fields पढ़कर `Asha scored 88` दिखाता है। |
| पृ. 15 · #14 | [Method overloading](../Programs/Revision-PDF/unit2/MethodsDemo.java) | `add(4, 6)` → `Sum: 10`; `add(4, 6, 2)` → `Sum: 12`। Name एक है, parameter lists अलग हैं। |
| पृ. 15 · #15 | [Constructor overloading](../Programs/Revision-PDF/unit2/ConstructorOverloadingDemo.java) | `new Book()` → `Unknown`; `new Book("Java")` → `Java`। पहला constructor `this("Unknown")` से दूसरे को काम सौंपता है। |
| पृ. 16 · lab | [Access modifiers](../Programs/Revision-PDF/unit2/AccessModifiersDemo.java) | `public`, `protected`, `package-private`, `private` चार lines में। Private value getter से पढ़ी जाती है। |
| पृ. 16 · lab | [static और this](../Programs/Revision-PDF/unit2/StaticAndThisDemo.java) | Names अलग: `Asha`, `Ravi`; count साझा: `Students created: 2`। |
| पृ. 16 · #16 | [Object pass और return करना](../Programs/Revision-PDF/unit2/ObjectReferenceDemo.java) | `90`, `Same object: false`, `Records created: 2`। Copy के marks समान हैं, पर उसका object नया है। |
| पृ. 16 · #17 | [Inner और static nested class](../Programs/Revision-PDF/unit2/NestedClassDemo.java) | `Inner: Java` फिर `Static nested: no outer object needed`। केवल inner instance को outer object चाहिए। |

**Constructor या method?** Constructor का नाम class जैसा है और उसका कोई return type नहीं, `void` भी नहीं। `new` पर constructor चलता है। Method का return type होता है और उसे call करते हैं। कोई constructor न लिखें तभी compiler default constructor देता है। #15 का no-argument constructor programmer ने लिखा है।

**Reference की छोटी जाँच (#16):** `duplicate = original` लिखने पर दोनों references एक ही object की ओर होते। लेकिन `copy()` में `new` होने से दूसरा object बनता है। Java argument को **by value** देता है: object argument में reference की value copy होती है, पूरा object नहीं। `this` current object है; static method में implicit `this` नहीं होता।

**Visibility (कौन member सीधे पढ़ सकता है?)**

| Modifier | अपनी class | उसी package की दूसरी class | दूसरे package की subclass | दूसरे package की unrelated class |
|---|:---:|:---:|:---:|:---:|
| `private` | ✓ | — | — | — |
| कोई keyword नहीं (package-private) | ✓ | ✓ | — | — |
| `protected` | ✓ | ✓ | ✓* | — |
| `public` | ✓ | ✓ | ✓ | ✓ |

\* दूसरे package की subclass inherited instance member को अपने या अपनी subtype के reference से access कर सकती है; किसी भी parent object से नहीं। Table अलग top-level classes के लिए है; enclosing class और उसकी nested classes आपस के private members देख सकती हैं। Top-level class केवल public या package-private हो सकती है।

**Resource cleanup:** `finalize()` पुराना, deprecated mechanism है; कब या कभी चलेगा भी, इसकी guarantee नहीं। File बंद करने के लिए #13 का try-with-resources देखें। यह `final` keyword या `finally` block नहीं है।

## Unit 3 · Inheritance, polymorphism और interfaces (PDF पृ. 10–12)

| PDF | Program | Run करके क्या देखें? |
|---|---|---|
| पृ. 10 · #07 | [Inheritance के तीन रूप](../Programs/Revision-PDF/unit3/InheritanceDemo.java) | Dog पर `eat()` → `The animal is eating.`, फिर `bark()` → `The dog is barking.`; Puppy को वही bark और Cat को वही eat मिलता है। |
| पृ. 11 · #08 | [Overriding, dynamic dispatch, super](../Programs/Revision-PDF/unit3/SuperKeywordDemo.java) | Reference `Parent` का, object `Child` का। इसलिए child override चलता है; वह `super.showMessage()` से पहले `Parent message`, फिर `Child message` दिखाता है। |
| पृ. 11–12 · #09 | [Abstract class और final के तीन uses](../Programs/Revision-PDF/unit3/AbstractAndFinalDemo.java) | `Shape` area माँगता है, `Circle` formula देता है। Radius 3 → `28.274333882308138`। |
| पृ. 12 · #10 | [Interface define, extend और implement](../Programs/Revision-PDF/unit3/InterfaceDemo.java) | `Document` दो contracts लेता है; `Report` दोनों पूरे करता है। Output: `Printing the report.`, फिर `Lab report`। |

**Inheritance कैसे पहचानें?** Link की दिशा यहाँ parent → child है। `Animal → Dog` single; `Animal → Dog → Puppy` multilevel; `Animal → Dog` और `Animal → Cat` hierarchical। Java class के एक ही direct superclass हो सकता है। Class inheritance को कई interface contracts के साथ जोड़ सकते हैं। Constructors inherit नहीं होते। `super(...)` parent constructor को, `this(...)` उसी class के दूसरे constructor को call करता है। अगर parent और child fields का नाम एक हो तो `super.field` parent वाला और `this.field` current object वाला नाम चुनता है।

| फर्क | Overload (#14) | Override (#08) |
|---|---|---|
| क्या बदलता है? | उसी नाम के parameters की संख्या या types | Subclass inherited instance method का implementation देती है |
| चुनाव कब? | Compile time: arguments/declared types से | Runtime: actual object से |
| आम गलती | केवल return type बदलना पर्याप्त नहीं | Visibility कम नहीं कर सकते; static method hide होता है, override नहीं |

**तीन final rules (#09):** final variable एक बार assign होता है; final method override नहीं होता; final class extend नहीं होती। Final reference का अर्थ immutable object नहीं है। `abstract` class का direct object नहीं बना सकते; उसमें fields, constructor, abstract **और** concrete methods हो सकते हैं। Interface instance state या constructor नहीं देता; उसके fields constants होते हैं। Interface method का public contract implement करते समय method भी public रखें। Interface में default/static और आधुनिक Java में private helper methods भी हो सकते हैं।

## Unit 3 · Packages और I/O (PDF पृ. 13–14)

**#11 · Package और import: दो files:** [Message: package बनाना](../Programs/Revision-PDF/unit3/packageexample/Message.java) → [PackageDemo: import करके इस्तेमाल करना](../Programs/Revision-PDF/unit3/PackageDemo.java)। यहाँ `unit3.PackageDemo` दूसरे package की `unit3.packageexample.Message` class import करता है। Package namespace है; import से class का छोटा नाम इस्तेमाल होता है, code copy नहीं होता। `java.lang` स्वतः उपलब्ध है, पर दूसरे package का private member import से public नहीं होता।

केवल इस example को चलाने के लिए [Revision-PDF folder](../Programs/Revision-PDF/) में terminal खोलें:

```powershell
javac -d out unit3/packageexample/Message.java unit3/PackageDemo.java
java -cp out unit3.PackageDemo
```

Output: `This class is in the packageexample package.`। `-d` compiled classes का root बताता है; package वाली class उसके अंदर अपने package के folder में रहती है।

| PDF | Program | Input → output और मुख्य बात |
|---|---|---|
| पृ. 14 · #12 | [Console input](../Programs/Revision-PDF/unit3/ConsoleInputDemo.java) | Terminal में `5` देकर Enter → `Number: 5`। `Scanner` standard input को integer में पढ़ता है; गलत token हो तो `System.err` पर message आता है। |
| पृ. 14 · #13 | [File में text लिखना और पढ़ना](../Programs/Revision-PDF/unit3/CharacterFileDemo.java) | Writer से `Java` लिखें → writer बंद करें → Reader से `-1` (end of stream) तक पढ़ें → output `Java`। Program अपनी temporary file हटाता है। |
| पृ. 14 · lab | [Byte stream](../Programs/Revision-PDF/unit3/IOStreamDemo.java) | Memory में raw byte `65` लिखकर वापस पढ़ता है; character के रूप में output `A`। |

**Stream चुनने का नियम:** image या अन्य raw data के लिए `InputStream/OutputStream`; text के लिए `Reader/Writer` और सही encoding। #13 UTF-8 इस्तेमाल करता है। `System.in` byte input stream है; `System.out` और `System.err` सामान्य output और error के लिए अलग print streams हैं।
