# Log Analyzer CLI

## 1. Project Title & Goal
A Java-based command-line tool that analyzes a server log file to extract and summarize error messages.

---

## 2. Setup Instructions

### Prerequisites
- Java JDK 8 or higher
- Terminal / Command Prompt

### Project Structure
```text
LogAnalyzerCLI/
├── src/
│   └── logAnalyzerCLI/
│       └── LogAnalyzer.java
├── server.log
├── README.md
```

### Compile the Code
Run the following command from the project root:

```bash
javac -d out src/logAnalyzerCLI/LogAnalyzer.java
```

This command generates compiled `.class` files inside the `out/` directory.


### Run the Program

```bash
java -cp out logAnalyzerCLI.LogAnalyzer server.log
```
---

## 3. The Logic (How I Thought)

### Why this approach?
- I designed this as a **CLI tool** so the log file name can be passed dynamically using command-line arguments instead of hardcoding it.
- I used **BufferedReader with FileReader** to read the log file line by line, which is memory-efficient and suitable even for large files.
- I kept the implementation in **a single class** because the tool has one clear responsibility: analyzing log files. Adding extra classes would have been unnecessary.

### How the logic works:
1. The program first validates that exactly one command-line argument (log file name) is provided.
2. It reads the log file line by line.
3. Each line is checked to see if it starts with `[ERROR]`.
4. If an error line is found, the error message is extracted and stored.
5. After processing the file, a summary report is printed showing:
   - Total lines processed
   - Total error count
   - List of error messages

### Hardest bug I faced and how I fixed it
Initially, I forgot to stop the program execution when no command-line argument was passed.  
This could cause a runtime error when accessing `args[0]`.  
I fixed this by validating the arguments at the beginning and exiting the program gracefully with a usage message.

---

## 4. Output Screenshots

Below is the terminal output showing successful execution of the program:

![Log Analyzer Output](screenshot.png)

---

## 5. Future Improvements
If I had two more days, I would:
- Add support for filtering logs by severity levels (INFO, WARN, ERROR).
- Allow exporting the analysis report to a JSON file.
- Improve handling of malformed log lines.
- Add basic unit tests (e.g., using JUnit) to validate log parsing behavior.

---