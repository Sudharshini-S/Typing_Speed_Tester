TYPING SPEED TESTER:
A web-based Typing Speed Tester application developed using Java, HTML, and CSS that measures a user’s typing speed and accuracy. The system displays random paragraphs for typing practice and calculates Words Per Minute (WPM) and typing accuracy in real time.
The application helps users improve typing efficiency through regular practice and instant performance analysis.

FEATURES:
  Random Paragraph Generation
  Typing Speed Calculation (WPM)
  Accuracy Percentage Calculation
  Start, Submit, and Restart Functionality
  Non-Repeating Paragraph Selection
  Interactive User Interface
  Real-time Typing Practice
  Responsive Web Design

SYSTEM WORKFLOW
1️⃣ Start Test
The user clicks the Start button to begin the typing test.

2️⃣ Paragraph Generation
A random paragraph is displayed for the user to type.

3️⃣ Typing Process
The user types the displayed paragraph inside the input area.

4️⃣ Performance Calculation
The system calculates:
Words Per Minute (WPM)
Typing Accuracy

5️⃣ Restart Test
The user can restart the test to practice with a new paragraph.

PROJECT STRUCTURE
Typing_Speed_Tester
│
├── src
│   └── main
│       ├── java
│       │   └── com/example/typingspeed
│       │       ├── TypingController.java
│       │       └── TypingspeedApplication.java
│       │
│       └── resources
│           ├── static
│           │   └── index.html
│           │
│           └── application.properties
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md

APPLICATION INTERFACE
The application contains:
  Start Button
  Submit Button
  Restart Button
  Typing Text Area
  Typing Results Display

REQUIREMENTS
  Java Version
  Java 17 or above
  Maven
  Apache Maven

DEPENDENCIES
The project uses:
  Spring Boot Starter Web
  Maven

Run the Application
Clone Repository
git clone https://github.com/Sudharshini-S/Typing_Speed_Tester.git

Navigate to Project Folder
cd Typing_Speed_Tester

Run the Application
mvn spring-boot:run

Access the Application
Open browser:
http://localhost:8080

Technologies Used
  Java
  Spring Boot
  HTML
  CSS
  Maven

APPLICATIONS
  Typing Practice Platform
  Student Skill Development
  Productivity Improvement
  Keyboard Typing Training

LEARNING OUTCOMES
This project demonstrates:
  Web Application Development
  Frontend and Backend Integration
  REST API Handling
  Java Programming
  User Interface Design

FUTURE IMPROVEMENTS
Possible future enhancements:
  User Login System
  Leaderboard Feature
  Database Integration
  Timer-based Challenges
  Multiplayer Typing Competition
  Deployment on Cloud Platforms
