# StudentManagementSystem

# 🎓 Student Management System (SMS)

A desktop-based Student Management System built using Java Swing and SQLite.
This project allows schools to manage student data, results, and records efficiently in an offline environment.

---

## 🚀 Features

* 👨‍🎓 Add Student Details (Name, Father Name, Class, Section)
* 📝 Enter and Manage Student Results
* ➕ Dynamic Subject Row Addition
* 💾 Data stored locally using SQLite database
* 🔐 Simple session handling
* 🎨 Clean and user-friendly UI (Java Swing)
* ⚡ Fast and lightweight (offline system)

---

## 🛠️ Technologies Used

* Java (Swing for UI)
* SQLite (Database)
* JDBC (Database Connectivity)

---

## 📂 Project Structure

```
com.sms
│── db
│   └── DBConnection.java
│
│── ui
│   ├── common
│   │   └── SplashScreen.java
│   │
│   ├── user
│   │   └── result
│   │       └── ResultForm.java
│
│── utils
│   └── Session.java
```

---

## 🧾 Result Form Details

The Result Form includes:

* Student Name
* Father Name
* Class
* Section
* Multiple Subjects with Marks
* Add Row Button for dynamic subjects

All data is saved into SQLite database.

---

## 🖥️ How to Run

1. Clone the repository:

```
git clone https://github.com/your-username/student-management-system.git
```

2. Open in any Java IDE (IntelliJ / Eclipse / NetBeans)

3. Run the main file:

```
SplashScreen.java
```

---

## 💡 Future Improvements

* Login System (Admin/Teacher)
* Report Card PDF Export
* Search & Filter Students
* Online Database Support
* Dashboard Analytics

---

## 📸 Screenshots

(Add your UI screenshots here)

---

## 🤝 Contribution

Feel free to fork this repo and contribute!

---

## 📄 License

This project is open-source and free to use.

---

## 👨‍💻 Author

Miraj Ali
