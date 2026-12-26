# Java OOP: किस सवाल के लिए कौन-सा program?

**Lab practical के लिए** [19 experiments की सूची और compile/run commands](../Programs/README.md) खोलें। **Theory exam के लिए** नीचे PDF की unit चुनें। हर guide में runnable Java file, उसका result और वह बात दी है जिसे exam में समझाना है।

| पढ़ने का क्रम | Revision PDF | Guide | बिना देखे क्या कर पाना चाहिए? |
|---|---|---|---|
| 1. Exceptions, threads और GUI | pp. 3–9 · programs 01–06 | [Unit 4](Unit-4.md) | Invalid input को handle करना, thread शुरू करना और button click को listener तक trace करना |
| 2. Inheritance, interfaces और I/O | pp. 10–14 · programs 07–13 | [Unit 3](Units-2-3.md) | Parent reference से child method चलाना, package import करना और text पढ़ना |
| 3. Classes, methods और objects | pp. 15–16 · programs 14–17 | [Unit 2](Units-2-3.md) | Overloaded constructor चुनना और reference copy को object copy से अलग बताना |
| 4. Fundamentals और loop practice | pp. 17–20 · programs 18–23 | [Unit 1 और practice bank](Unit-1.md) | Compile/run समझाना, strings बदलना और Armstrong व factorial हाथ से trace करना |

**Lab module और theory unit एक चीज़ नहीं हैं।** Lab का Module 1 मुख्यतः theory Units 1–2 से, और lab का Module 2 मुख्यतः theory Units 3–4 से जुड़ता है। ऊपर के numbers **revision PDF के program numbers** हैं, lab की numbering नहीं।

## पिछले paper से practice

पहले दाईं ओर का छोटा सवाल खुद हल करें, फिर guide खोलकर अपना उत्तर मिलाएँ।

| Paper question (PDF p. 23) | क्या लिखें या चलाएँ? |
|---|---|
| Q2(a) · Java features | [Unit 1](Unit-1.md): एक source file दो operating systems पर कैसे चल सकती है? किस हिस्से का platform-specific होना ज़रूरी है? |
| Q2(b) · Overload / override | [Units 2–3](Units-2-3.md): अलग parameters वाले methods का चुनाव कब होता है? Parent reference में child object रखने पर क्या बदलता है? |
| Q2(c), Q5(c) · Exceptions | [Unit 4](Unit-4.md): invalid value पर कौन exception बनाता है, कौन declare करता है और कौन handle करता है? |
| Q2(d), Q6(a,c) · AWT | [Unit 4](Unit-4.md): पाँच layouts का sketch बनाएं; button → event → listener → visible change को trace करें। |
| Q3(a,c) · StringBuffer / Armstrong | [Unit 1](Unit-1.md): हर operation को नए `Hello` से शुरू करें। फिर बताएं कि 9 Armstrong क्यों है और 10 क्यों नहीं। |
| Q3(b), Q4(a,b,c) · OOP | [Units 2–3](Units-2-3.md): constructor overload करें, interface implement करें, access table और `final` के तीन uses लिखें। |
| Q5(a) · Package | [Revision PDF package practical](../Programs/Revision-PDF/unit3/PackageDemo.java): package declare करने वाली file और import करने वाली file दोनों लिखें। Lab syllabus का अलग [PackageDemo](../Programs/Lab-Syllabus/Module-2-Object-Oriented/PackageDemo.md) भी उपलब्ध है। |
| Q5(b), Q6(b) · Threads | [Unit 4](Unit-4.md): `start()` और `run()` का अंतर बताएं; six states लिखें और बताएं कि priority execution order क्यों तय नहीं करती। |

### पुराने paper का अलग सवाल: session tracking

**Q1(h), p. 23 — lab का अनिवार्य practical नहीं।** HTTP की हर request अलग होती है। Session tracking में server अलग-अलग requests को उसी session से जोड़ता है; आम तौर पर browser एक session ID cookie वापस भेजता है। [SessionTrackingDemo.java](../Programs/Revision-PDF/extras/SessionTrackingDemo.java) इसी विचार का छोटा **console model** है, HTTP server नहीं।

तीन requests में ID क्रमशः `A, B, A` है। Map में count **हर ID के लिए अलग** रहता है:

```text
Session A: visit 1
Session B: visit 1
Session A: visit 2
```

## मूल सामग्री

इस repository में course PDFs शामिल नहीं हैं। Lab syllabus (BCAN23251) के 19 topics की सूची [lab programs index](../Programs/README.md) में है। ऊपर दिए गए page numbers 25-page revision PDF के हैं।
