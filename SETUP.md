# 🚀 Quick Setup Guide

## For Anyone Who Wants to Run This App

### Prerequisites
- **Java 11 or higher** installed
- **Maven** installed

### How to Check if You Have Them
```bash
# Check Java version
java -version

# Check Maven version
mvn -version
```

### If You Don't Have Java/Maven:
- **Java**: Download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://adoptium.net/)
- **Maven**: Download from [Maven website](https://maven.apache.org/download.cgi)

## 🎯 **3 Simple Steps to Run**

### 1. Clone the Repository
```bash
   git clone https://github.com/zSat2/even-odd-checker.git
   cd even-odd-checker
```

### 2. Run the Application
```bash
mvn spring-boot:run
```

### 3. Open Your Browser
Go to: `http://localhost:8080`

**That's it!** 🎉

## 🔧 **Alternative Ways to Run**

### Option A: Build and Run JAR
```bash
mvn clean package
java -jar target/even-odd-checker-1.0.0.jar
```

### Option B: Using IDE
- Open in IntelliJ IDEA, Eclipse, or VS Code
- Run the `EvenOddCheckerApplication.java` file

## 🌐 **What You'll See**
- Beautiful web interface
- Input field for numbers
- Instant even/odd results
- Works on any device (desktop, mobile, tablet)

## ❓ **Troubleshooting**

### Port Already in Use?
```bash
# Kill process on port 8080 (Windows)
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Kill process on port 8080 (Mac/Linux)
lsof -ti:8080 | xargs kill -9
```

### Maven Issues?
```bash
mvn clean install
```

### Java Version Issues?
Make sure you have Java 11+ installed and it's in your PATH.

## 📱 **Features**
- ✅ Check if any number is even or odd
- ✅ Beautiful, responsive design
- ✅ Works on all devices
- ✅ No installation required
- ✅ Fast and lightweight

---

**Need help?** Open an issue on GitHub! 🆘
