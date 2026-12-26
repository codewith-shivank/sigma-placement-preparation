# Unit 1 · Java fundamentals, arrays और strings

Revision PDF, pp. 17–20 · Lab Module 1, practicals 1–4. नीचे **18–23** PDF के program numbers हैं, lab के serial numbers नहीं।

## Program practice

Output में अलग-अलग lines को यहाँ `→` से अलग दिखाया है; program खुद arrow print नहीं करता।

| PDF | Program | क्या देखना है | Expected output |
|---|---|---|---|
| 18 | [Basic application](../Programs/Revision-PDF/unit1/SimpleJavaProgram.java) | JVM conventional entry point `main` चलाती है। | `Hello, Java!` |
| 19 | [1D और 2D array](../Programs/Revision-PDF/unit1/ArraysDemo.java) | Enhanced `for` पहले तीन values पढ़ता है; फिर `matrix[1][0]`। | `10 20 30 3` |
| 20 | [StringBuffer की पाँच methods](../Programs/Revision-PDF/unit1/StringBufferDemo.java) | हर line नया `"Hello"` लेती है, पिछला result नहीं। | `Hello Java → Hi Hello → Java → llo → olleH` |
| 21 | [Wrapper और command-line argument](../Programs/Revision-PDF/unit1/WrapperArgsDemo.java) | `12` string के रूप में आती है; parse → box → arithmetic में unbox। | argument `12`: `13` |
| 22 | [Armstrong, 1 से 100](../Programs/Revision-PDF/unit1/ArmstrongDemo.java) | हर digit की power = **उस number की digit count**। | `1` से `9`, एक number प्रति line |
| 23 | [Factorial](../Programs/Revision-PDF/unit1/FactorialDemo.java) | Product को 1 से शुरू करके 2 से 5 तक multiply करो। | `120` |

## 1. पहला program: compile और run में फर्क

[Revision-PDF folder](../Programs/Revision-PDF/) में PowerShell खोलें:

```powershell
javac -d out unit1/SimpleJavaProgram.java
java -cp out unit1.SimpleJavaProgram
```

`javac` source से **bytecode** बनाता है। `java` launcher class के नाम से JVM शुरू करता है (run command में `.class` नहीं लिखते)। JVM bytecode interpret कर सकती है और JIT compiler बार-बार चलने वाला code native instructions में बदल सकता है। `public static void main(String[] args)` में `static` का मतलब entry point के लिए object नहीं चाहिए, `void` का मतलब कोई return value नहीं है, और `args` में command-line inputs आते हैं।

**JDK / JRE / JVM:** development के लिए JDK में compiler और runtime tools मिलते हैं। JRE का अर्थ JVM + runtime libraries है। Portable चीज़ bytecode है; JVM का implementation OS/CPU के अनुसार बदलता है।

**Features वाला exam answer:** James Gosling और उनकी team ने Sun Microsystems में Java विकसित की; शुरुआती नाम Oak था। Class-based design reuse में मदद करता है; compatible JVM portability देती है। Bytecode verification और access controls सुरक्षा में, exceptions और automatic memory management robustness में मदद करते हैं। Threads concurrent tasks और networking libraries distributed applications के लिए हैं। Trade-off: compatible runtime चाहिए, JVM memory लेती है और low-level hardware पर direct control कम है।

**OOP को code में पहचानो:** [Class और object](../Programs/Revision-PDF/unit2/ClassAndObjectDemo.java) में `Student` type है, `new Student()` instance बनाता है। Data और methods साथ रखना encapsulation है; [private access](../Programs/Revision-PDF/unit2/AccessModifiersDemo.java) से direct access सीमित करना data hiding है। [Inheritance](../Programs/Revision-PDF/unit3/InheritanceDemo.java) में child को parent का accessible behavior मिलता है। [Shape और Circle](../Programs/Revision-PDF/unit3/AbstractAndFinalDemo.java) में caller केवल `area()` जानता है (abstraction), मगर actual object का implementation चलता है (polymorphism)।

## 2. Tokens, expressions और control

[Types, casts और operators](../Programs/Revision-PDF/unit1/TypesAndOperatorsDemo.java) में `int marks = 17;` देखो: `int` keyword है, `marks` identifier, `=` operator, `17` literal और `;` separator। Java Unicode और case-sensitive है। Name digit से शुरू नहीं कर सकते और keyword को identifier नहीं बना सकते।

| याद रखो | उदाहरण |
|---|---|
| Primitive vs reference | आठ primitive types: `byte, short, int, long, float, double, char, boolean`। Arrays और class instances को reference से access करते हैं। |
| Widening vs narrowing | `int 17` से `double 17.0` implicit है; `(int) 10.5` का result `10` है। |
| Arithmetic vs comparison | `17 / 5` = 3 (integer division); `17 % 5` = 2। `>=` या `==` boolean देता है। |
| Logical vs bitwise | `&&`, `\|\|`, `!` boolean conditions पर काम करते हैं; integer bits पर AND, OR, XOR या shift कर सकते हैं जैसे `1 << 3` = 8। |
| Update vs choice | `+=` assignment, `++` unary increment और `test ? a : b` conditional expression है। |

Demo का output: `17.0, 10 → 3 remainder 2 → In range → 20 → 8`।

- [Loops और if/else](../Programs/Revision-PDF/unit1/LoopsControlDemo.java): `for` से 1 odd, 2 even, 3 odd आते हैं। `while` 3 से 1 तक countdown करता है। `do-while` 1 और 2 print करता है; इसकी condition body के **बाद** check होती है।
- [Switch, break और continue](../Programs/Revision-PDF/unit1/SwitchAndJumpDemo.java): choices `1, -1, 2, 0, 3` पर output `Add → View`। `continue` ने −1 छोड़ा; `0` पर loop वाला `break` लगा इसलिए 3 नहीं पढ़ा। `case` के अंदर वाला `break` केवल switch से निकलता है।
- [Array](../Programs/Revision-PDF/unit1/ArraysDemo.java): length fixed है, index 0 से `length - 1` तक। 2D array असल में arrays का array है। Array में `scores.length` field है, String में `word.length()` method।

## 3. String, StringBuffer और wrapper

[String operations](../Programs/Revision-PDF/unit1/StringOperationsDemo.java) का output: `4 → JAVA → J → false → av → 0 → Java Lab → Java`। आखिरी दो lines महत्वपूर्ण हैं: `concat` नया String लौटाता है; original `word` अभी भी `"Java"` है। `equals` content देखता है, `==` references। `compareTo` negative/zero/positive देकर lexical order बताता है। `charAt(0)` पहला character है; `substring(1, 3)` indices 1 और 2 लेता है।

इसके विपरीत [StringBuffer](../Programs/Revision-PDF/unit1/StringBufferDemo.java) mutable है और इसकी editing methods synchronized हैं। पाँच exam examples: `append` अंत में जोड़े, `insert` दिए index पर जोड़े, `replace` range बदले, `delete` range हटाए, `reverse` क्रम उलटे। Range में start शामिल, end बाहर है।

[Wrapper example](../Programs/Revision-PDF/unit1/WrapperArgsDemo.java) ऊपर वाले source folder से इस तरह चलाओ:

```powershell
javac -d out unit1/WrapperArgsDemo.java
java -cp out unit1.WrapperArgsDemo 12
```

`Integer.parseInt("12")` primitive `int` लौटाता है; `Integer boxed = number` autoboxing है। `boxed + 1L` में unboxing होती है; `1L` से addition `long` में होता है। `Integer`, `Double`, `Character` और `Boolean` wrapper classes हैं। Program बिना argument usage दिखाता है; `abc` देने पर बताता है कि valid integer चाहिए।

## 4. Loop dry runs

**Armstrong (PYQ Q3c):** 15 में 2 digits हैं: `1² + 5² = 26`, इसलिए 15 print नहीं होता। 7 में 1 digit है: `7¹ = 7`, इसलिए print होता है। 100 पर `1³ + 0³ + 0³ = 1`, इसलिए upper bound जाँचने के बाद भी 100 output में नहीं आता। हर number के लिए sum फिर से 0 करो; digits की working copy घटाओ ताकि original से तुलना कर सको।

**Factorial:** 5 के लिए running product `1 → 2 → 6 → 24 → 120` है। 0 पर loop नहीं चलता, इसलिए `0! = 1` भी मिलता है। इस छोटे example में `number` को **0–20** के बीच रखो: factorial negative integers पर defined नहीं है और `21!` Java `long` में fit नहीं होता।
