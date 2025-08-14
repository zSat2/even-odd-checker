# Even/Odd Number Checker - Web Application

A beautiful web application built with Spring Boot that allows users to check whether a number is even or odd through a modern web interface.

## Features

- 🎨 **Beautiful Modern UI** - Clean, responsive design with gradients and animations
- 🌐 **Web Interface** - No need for terminal, runs in any web browser
- 📱 **Mobile Friendly** - Responsive design that works on all devices
- ⚡ **Fast & Lightweight** - Built with Spring Boot for optimal performance
- 🎯 **Simple & Intuitive** - Just enter a number and get instant results

## Screenshots

The application features:
- Gradient background with a clean white card design
- Large, easy-to-use input field
- Beautiful result display with different colors for even/odd
- Smooth animations and hover effects
- Error handling for invalid inputs

## Requirements

- Java 11 or higher
- Maven 3.6 or higher

## How to Run

### 🚀 **Quick Start (3 Steps)**

1. **Clone & Navigate**
   ```bash
   git clone https://github.com/zSat2/even-odd-checker.git
   cd even-odd-checker
   ```

2. **Start the Application**
   ```bash
   mvn spring-boot:run
   ```

3. **Open Your Browser**
   Navigate to: `http://localhost:8080`

### 🎯 **Use the Application**
- Enter any integer in the input field
- Click "Check Number" button
- See the result displayed beautifully!

### 📖 **Detailed Setup Guide**
See [SETUP.md](SETUP.md) for complete instructions and troubleshooting.

## Alternative Run Methods

### Build and Run JAR
```bash
# Build the project
mvn clean package

# Run the JAR file
java -jar target/even-odd-checker-1.0.0.jar
```

### Development Mode
```bash
# Run with auto-reload for development
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Dspring.devtools.restart.enabled=true"
```

## Project Structure

```
even-odd-checker/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           ├── EvenOddCheckerApplication.java    # Main Spring Boot app
│   │   │           └── EvenOddController.java            # Web controller
│   │   └── resources/
│   │       └── templates/
│   │           └── index.html                            # Beautiful web interface
├── pom.xml                                               # Maven configuration
└── README.md                                             # This file
```

## Technology Stack

- **Backend**: Spring Boot 2.7.14
- **Frontend**: HTML5, CSS3, Thymeleaf templates
- **Build Tool**: Maven
- **Java Version**: 11+

## Features in Detail

### Web Interface
- **Responsive Design**: Works on desktop, tablet, and mobile
- **Modern UI**: Gradient backgrounds, shadows, and smooth animations
- **User Experience**: Clear input fields, instant feedback, and error handling

### Backend Logic
- **Spring Boot**: Fast, lightweight web framework
- **Controller**: Handles HTTP requests and responses
- **Validation**: Input validation and error handling
- **Even/Odd Logic**: Simple modulo operation for number checking

### Styling
- **CSS3**: Modern styling with gradients, shadows, and animations
- **Responsive**: Mobile-first design approach
- **Animations**: Smooth fade-in effects and hover states
- **Color Coding**: Different colors for even (blue) and odd (pink) results

## Usage Examples

1. **Even Number**: Enter `42` → Result: "42 is EVEN" (blue background)
2. **Odd Number**: Enter `17` → Result: "17 is ODD" (pink background)
3. **Invalid Input**: Enter `abc` → Error message displayed

## Development

### Adding New Features
- **Controller**: Add new endpoints in `EvenOddController.java`
- **Frontend**: Modify `index.html` for UI changes
- **Styling**: Update CSS in the `<style>` section

### Running Tests
```bash
mvn test
```

### Building for Production
```bash
mvn clean package -Pprod
```

## Deployment

The application can be deployed to:
- **Local Development**: `mvn spring-boot:run`
- **Cloud Platforms**: Heroku, AWS, Google Cloud
- **Docker**: Containerized deployment
- **Traditional Servers**: Tomcat, JBoss, etc.

## Troubleshooting

### Common Issues
1. **Port Already in Use**: Change port in `application.properties`
2. **Java Version**: Ensure Java 11+ is installed
3. **Maven Issues**: Run `mvn clean install` to reset dependencies

### Logs
Check console output for detailed error messages and application status.

---

**Enjoy using your new Even/Odd Number Checker web application!** 🎉 