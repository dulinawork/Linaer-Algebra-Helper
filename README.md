# Linear Algebra Helper

A menu-driven Java program that solves Linear Algebra problems with step-by-step working. It covers Weeks 1 to 8 (Weeks 9 and 10 are placeholders).

There are two ways to use it:

- **Terminal version:** entry point `Main`
- **GUI version:** entry point `LinearAlgebraGUI` (a simple Swing window that wraps the same program)

Both versions run the same calculation code. Nothing in the Week classes is different between them.

## Requirements

- Java JDK 8 or newer (the JDK, not just the JRE, because `javac` is needed)
- For Method 2: Visual Studio Code with the **Extension Pack for Java**

Check your installation:

```
java -version
javac -version
```

## Project files

| File | Purpose |
| --- | --- |
| `Main.java` | Main menu (terminal entry point) |
| `LinearAlgebraGUI.java` | Swing window (GUI entry point) |
| `Week1.java`, `ComplexNumbers.java` | Week 1: complex numbers |
| `Week2.java` | Week 2: polar form, powers and roots |
| `Week3.java` | Week 3: vectors |
| `Week4.java` | Week 4: cross product and matrices |
| `Week5.java` | Week 5: Gaussian elimination and rank |
| `Week6.java` | Week 6: homogeneous systems, RREF, inverse |
| `Week7.java`, `Determinant.java` | Week 7: determinants |
| `Week8.java` | Week 8: lines and planes |
| `Matrix.java`, `AugmentedMatrix.java`, `IdentityMatrix.java`, `HomogeneousSystem.java`, `Vector.java` | Helper classes |

---

## Method 1: Compile with `javac` and run with `java` (terminal)

Run these commands from the project folder (the one that contains all the `.java` files).

### 1. Compile everything into a separate `out` folder

**Windows (Command Prompt or PowerShell):**

```
mkdir out
javac -d out *.java
```

**macOS / Linux:**

```
mkdir -p out
javac -d out *.java
```

The `-d out` option tells `javac` to put all the compiled `.class` files in the `out` folder, so your source folder stays clean.

> If PowerShell does not expand `*.java`, use: `javac -d out (Get-ChildItem *.java).Name`

### 2. Run the terminal version

```
java -cp out Main
```

`-cp out` (class path) tells Java to look for the compiled classes in the `out` folder. Everything runs in the terminal, and you choose a week from the main menu. Enter `0` to exit.

### 3. Run the GUI version (optional)

```
java -cp out LinearAlgebraGUI
```

### Re-compiling after a change

Run the `javac -d out *.java` command again. It overwrites the old `.class` files.

---

## Method 2: Run the GUI with Ctrl + F5 in VS Code

1. Install the **Extension Pack for Java** in VS Code.
2. Open the project folder with **File > Open Folder**. Open the folder itself, not a single file.
3. Open `LinearAlgebraGUI.java` in the editor. Make sure this file is the active tab, because VS Code runs the file that is open.
4. Press **Ctrl + F5** (Run Without Debugging).

The "Linear Algebra Helper" window opens:

- The large area shows the program output, exactly as it would appear in the terminal.
- Type your answer in the box at the bottom, then press **Enter** or click **Send**.
- **Clear** empties the output area.
- Enter `0` in the main menu to finish. The window shows "Program finished" and the input box is disabled. Close the window to exit.

> If you press Ctrl + F5 while `Main.java` is the active tab, VS Code runs the terminal version instead, in the integrated terminal.

---

## Using the program

1. Choose a week from the main menu (1 to 10).
2. Choose an option from that week's sub-menu.
3. Enter the values when asked, one prompt at a time.
4. Read the step-by-step working and the final `>>> ANSWER`.
5. Enter `0` in a sub-menu to return to the main menu, and `0` in the main menu to exit.

Weeks 1, 2 and 3 accept fractions and square roots as input, for example `1/2`, `-2.5` or `sqrt(3)`.

## Notes

- **Errors end the session:** some options throw an exception on invalid input (for example the cross product with non-3D vectors, or a singular matrix). This stops the program in both versions. In the GUI, the stack trace is shown in the output area, followed by "Program finished". Restart the program to continue.
- **Weeks 9 and 10** are not implemented yet and only print a placeholder line.
- **GUI display:** the terminal bold codes are removed in the GUI, so headings appear as plain text.
- **No restart button:** the classes keep static scanners, so restart the GUI by closing the window and running it again.

## Troubleshooting

| Problem | Fix |
| --- | --- |
| `'javac' is not recognized` | Install a JDK and add its `bin` folder to your PATH |
| `Error: Could not find or load main class Main` | Run from the project folder and include `-cp out` |
| `javac` reports `cannot find symbol` | Compile all files together with `javac -d out *.java`, not one at a time |
| Ctrl + F5 runs the wrong program | Click the `LinearAlgebraGUI.java` tab first, then press Ctrl + F5 |
| Nothing happens after typing in the GUI | Click the input box, then press Enter or Send |
