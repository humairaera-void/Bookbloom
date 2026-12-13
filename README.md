# Bookbloom
A Java Swing-based personal book reading tracker with mood-based and seasonal recommendations.
# 📚 BookBloom – Personal Book Reading Tracker

**Read. Track. Discover. Bloom. 🌸**

BookBloom is a Java Swing-based desktop application designed to help readers organize their personal bookshelf, track reading progress, discover books based on their moods and seasons, and preserve their reading memories.

It provides a colorful and user-friendly interface where readers can manage their book collections and build a more personalized reading experience.

## ✨ Features

### 📖 1. Book Management
- Add new books with title, author, and genre.
- View all books in an organized JTable.
- Update and delete existing books.
- Search books by title or author.
- Filter books by genre and reading status.

### 📊 2. Reading Progress Tracker
Track your reading journey using four reading statuses:
- Want to Read
- Currently Reading
- Completed
- Did Not Finish (DNF)

Also, record reading start dates and completion dates.

### 🎭 3. Mood-Based Recommendations
Find books that match your current mood.

Examples:
- Comfort → Feel-good Fiction
- Mystery → Mystery / Thriller
- Adventure → Adventure / Fantasy
- Emotional → Literary Fiction

### 🍂 4. Seasonal Recommendations
Discover reading suggestions based on different seasons.

- Winter → Cozy Mystery
- Summer → Adventure
- Autumn → Psychological Thriller
- Spring → Feel-good Fiction

Recommendations use predefined mood and seasonal tags with Java conditional statements.

### 📝 5. Personal Reading Journal
Keep your personal reading memories:
- Write book reviews.
- Save favourite quotes.
- Record favourite characters.
- Rate books out of 5 stars.

### 📈 6. Reading Dashboard
Monitor your reading activities through:
- Total books in your collection.
- Currently reading books.
- Completed books.
- Want-to-read collection.
- Monthly and yearly completion statistics.
- Genre-wise book distribution.
- Custom yearly reading goals.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Swing | Graphical User Interface |
| JTable | Displaying book collections |
| ArrayList | Runtime data storage |
| OOP | Object-oriented application design |

## 🧩 Object-Oriented Programming Concepts

BookBloom demonstrates all four fundamental OOP pillars:

- **Encapsulation:** Private attributes with public getters and setters.
- **Inheritance:** `Book` inherits from the abstract `LibraryItem` class.
- **Abstraction:** `LibraryItem` defines common properties and an abstract method.
- **Polymorphism:** `Book` overrides the `getDisplayInfo()` method.

## 📂 Project Structure

```text
BookBloom/
│
└── src/
    └── bookbloom/
        │
        ├── Main.java
        │
        ├── model/
        │   ├── LibraryItem.java
        │   └── Book.java
        │
        ├── service/
        │   └── BookManager.java
        │
        └── ui/
            └── BookBloomFrame.java
```

## 🚀 How to Run the Project

**Requirements:**
- Java 8 or newer
- Eclipse IDE

**Steps:**

1. Clone or download this repository.
2. Open Eclipse IDE.
3. Select File → Import → Existing Projects into Workspace.
4. Select the extracted BookBloom project folder.
5. Open `Main.java`.
6. Right-click and select Run As → Java Application.

## 💾 Data Storage

This project currently uses Java `ArrayList` for temporary runtime storage. Book information is maintained while the application is running and resets when the application is closed.

## 🔮 Future Improvements

- Database integration for permanent book storage.
- Advanced reading analytics.
- Reading streak tracking.
- Exportable reading reports.
- More personalized recommendation features.

---

**BookBloom – Because every book deserves a place in your story. 🌷**
