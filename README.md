# Word Count & Text Analysis System using Java

## 📌 Project Overview
The Word Count & Text Analysis System is a Java-based mini project that performs text preprocessing and frequency analysis on text files.  
The system reads a text file, removes special symbols and stop words, identifies unique words, calculates word and character frequencies, and displays the most and least frequent words and characters.

This project demonstrates practical implementation of:
- Java File Handling
- Collections Framework
- String Processing
- HashMap & ArrayList
- Sorting Techniques
- Frequency Analysis

---

# 🚀 Features

✅ Read text data from file  
✅ Remove special symbols and punctuation  
✅ Remove stop words  
✅ Generate unique word list  
✅ Calculate word frequency  
✅ Display Top 5 & Bottom 5 frequent words  
✅ Display Top 10 & Bottom 10 words  
✅ Character frequency analysis (A–Z)  
✅ Display most & least frequent characters  
✅ Sorting using Java Collections  

---

# 🛠 Technologies Used

- Java
- File Handling
- ArrayList
- HashMap
- Collections Framework
- String Manipulation
- Sorting Algorithms

---

# 📂 Project Structure

```txt
WordCountAnalyzer
│
├── src
│   ├── Main.java
│   ├── FileOperations.java
│   ├── StopWordManager.java
│   └── FrequencyAnalyzer.java
│
├── input.txt
├── StopWords.txt
├── README.md
└── screenshots
```

---

# ⚙️ How It Works

## Step 1: Read Input File
The system reads text data from a `.txt` file.

## Step 2: Remove Special Characters
Special symbols and punctuation are removed from the text.

## Step 3: Remove Stop Words
Common words like:
```txt
is, the, and, of, to
```

are filtered out.

## Step 4: Extract Unique Words
Duplicate words are removed and only meaningful unique words are stored.

## Step 5: Frequency Analysis
The system calculates:
- Word Frequency
- Character Frequency

## Step 6: Sorting & Display
Results are sorted and displayed as:
- Top frequent words
- Least frequent words
- Top characters
- Least frequent characters

---

# 📊 Sample Output

```txt
===== TOP 5 FREQUENT WORDS =====
java = 25
project = 20
analysis = 18
data = 15
system = 13

===== BOTTOM 5 FREQUENT WORDS =====
simple = 1
logic = 1
array = 1
class = 1
method = 1

===== TOP 5 CHARACTERS =====
a = 120
e = 98
i = 90
o = 88
t = 85
```

---

# ▶️ How to Run

## Step 1
Clone the repository:

```bash
git clone https://github.com/your-username/WordCountAnalyzer.git
```

## Step 2
Open the project in any Java IDE:
- IntelliJ IDEA
- Eclipse
- NetBeans
- VS Code

## Step 3
Compile and run:

```bash
javac Main.java
java Main
```

---

# 🎯 Learning Outcomes

This project helps in understanding:
- Java File Handling
- Collections Framework
- Data Cleaning
- Frequency Analysis
- HashMap Operations
- Sorting Techniques
- Text Processing

---

# 🔮 Future Enhancements

- GUI Interface
- Database Integration
- PDF File Support
- Multiple File Analysis
- Word Cloud Visualization
- NLP Integration

---

# 👨‍💻 Author

Developed as a Java Mini Project for learning Text Processing and Frequency Analysis concepts.
