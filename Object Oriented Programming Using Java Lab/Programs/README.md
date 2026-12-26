# Java Lab Programs

Programs are kept separate by source:

- **[Lab-Syllabus](Lab-Syllabus/)**: the 19 practicals required by the official lab syllabus.
- **[Revision-PDF](Revision-PDF/)**: additional examples from the revision PDF (programs 01–23), organized by unit.

Start with [Lab-Syllabus/README.md](Lab-Syllabus/README.md) for lab practicals or
[Revision-PDF/README.md](Revision-PDF/README.md) for PDF examples. The
[topic-wise revision notes](../Notes/README.md) explain the PDF material.

## Compile all programs

Run these commands in PowerShell **from the Java lab folder** (the folder
containing `Programs` and `Notes`). Compiling together handles the
two-file package example as well:

```powershell
$classes = New-Item -ItemType Directory -Force build/classes
$sources = Get-ChildItem -LiteralPath Programs\Lab-Syllabus -Recurse -Filter *.java
javac -encoding UTF-8 -d $classes.FullName $sources.FullName
```

Run a program by its class name:

```powershell
java -cp build/classes LoopsControlDemo
```

The AWT examples need a graphical desktop. For GUI examples, the expected
result is what you see or do in the window, not necessarily console output.

## Module 1: Java basics

1. [Simple Java program](Lab-Syllabus/Module-1-Basics/SimpleJavaProgram.java) · [Pseudo + flowchart](Lab-Syllabus/Module-1-Basics/SimpleJavaProgram.md)
2. [Control structures and loops](Lab-Syllabus/Module-1-Basics/LoopsControlDemo.java) · [Pseudo + flowchart](Lab-Syllabus/Module-1-Basics/LoopsControlDemo.md)
3. [Single and multidimensional arrays](Lab-Syllabus/Module-1-Basics/ArraysDemo.java) · [Pseudo + flowchart](Lab-Syllabus/Module-1-Basics/ArraysDemo.md)
4. [String class and operations](Lab-Syllabus/Module-1-Basics/StringOperationsDemo.java) · [Pseudo + flowchart](Lab-Syllabus/Module-1-Basics/StringOperationsDemo.md)
5. [Classes and objects](Lab-Syllabus/Module-1-Basics/ClassAndObjectDemo.java) · [Pseudo + flowchart](Lab-Syllabus/Module-1-Basics/ClassAndObjectDemo.md)
6. [Methods](Lab-Syllabus/Module-1-Basics/MethodsDemo.java) · [Pseudo + flowchart](Lab-Syllabus/Module-1-Basics/MethodsDemo.md)
7. [Constructor overloading](Lab-Syllabus/Module-1-Basics/ConstructorOverloadingDemo.java) · [Pseudo + flowchart](Lab-Syllabus/Module-1-Basics/ConstructorOverloadingDemo.md)
8. [Access modifiers](Lab-Syllabus/Module-1-Basics/AccessModifiersDemo.java) · [Pseudo + flowchart](Lab-Syllabus/Module-1-Basics/AccessModifiersDemo.md)
9. [static and this keywords](Lab-Syllabus/Module-1-Basics/StaticAndThisDemo.java) · [Pseudo + flowchart](Lab-Syllabus/Module-1-Basics/StaticAndThisDemo.md)

## Module 2: Object-oriented and advanced Java

1. [Inheritance](Lab-Syllabus/Module-2-Object-Oriented/InheritanceDemo.java) · [Pseudo + flowchart](Lab-Syllabus/Module-2-Object-Oriented/InheritanceDemo.md)
2. [super keyword](Lab-Syllabus/Module-2-Object-Oriented/SuperKeywordDemo.java) · [Pseudo + flowchart](Lab-Syllabus/Module-2-Object-Oriented/SuperKeywordDemo.md)
3. [Abstract class and final keyword](Lab-Syllabus/Module-2-Object-Oriented/AbstractAndFinalDemo.java) · [Pseudo + flowchart](Lab-Syllabus/Module-2-Object-Oriented/AbstractAndFinalDemo.md)
4. [Defining and importing packages](Lab-Syllabus/Module-2-Object-Oriented/PackageDemo.java) · [Pseudo + flowchart](Lab-Syllabus/Module-2-Object-Oriented/PackageDemo.md)
5. [Interface](Lab-Syllabus/Module-2-Object-Oriented/InterfaceDemo.java) · [Pseudo + flowchart](Lab-Syllabus/Module-2-Object-Oriented/InterfaceDemo.md)
6. [I/O streams](Lab-Syllabus/Module-2-Object-Oriented/IOStreamDemo.java) · [Pseudo + flowchart](Lab-Syllabus/Module-2-Object-Oriented/IOStreamDemo.md)
7. [Exception handling](Lab-Syllabus/Module-2-Object-Oriented/ExceptionHandlingDemo.java) · [Pseudo + flowchart](Lab-Syllabus/Module-2-Object-Oriented/ExceptionHandlingDemo.md)
8. [Multiple threads](Lab-Syllabus/Module-2-Object-Oriented/MultithreadingDemo.java) · [Pseudo + flowchart](Lab-Syllabus/Module-2-Object-Oriented/MultithreadingDemo.md)
9. [AWT controls](Lab-Syllabus/Module-2-Object-Oriented/AwtControlsDemo.java) · [Pseudo + flowchart](Lab-Syllabus/Module-2-Object-Oriented/AwtControlsDemo.md)
10. [Event handling](Lab-Syllabus/Module-2-Object-Oriented/EventHandlingDemo.java) · [Pseudo + flowchart](Lab-Syllabus/Module-2-Object-Oriented/EventHandlingDemo.md)
