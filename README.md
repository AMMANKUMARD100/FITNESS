# FitTrack Pro - Advanced Fitness Management Application

## Overview
FitTrack Pro is a comprehensive desktop application for fitness tracking and health management. It allows users to log workouts, track calorie intake, monitor water consumption, set fitness goals, and visualize their progress through detailed reports and analytics.

## Features

### Core Features
- **User Authentication**: Secure registration and login with password hashing
- **Dashboard**: Real-time overview of fitness metrics (workouts, calories, BMI, goals)
- **Workout Tracking**: Log workouts with duration and calories burned, with edit/delete functionality
- **Calorie Tracking**: Track daily calorie intake by meal type
- **Water Intake Tracker**: Monitor daily water consumption with visual progress
- **BMI Calculator**: Calculate and track body mass index
- **Fitness Goals**: Set and monitor weight loss or gain goals with progress tracking
- **Reports**: Visual analytics with charts for workouts, calories, and weight trends
- **User Profile Management**: Update personal information and change password securely

### Security Features
- Password hashing using PBKDF2 with salt
- Input validation for all user inputs
- SQL injection prevention with prepared statements
- Secure database connection management
- Externalized configuration (no hardcoded credentials)

### UI/UX Features
- Modern dark theme with gradient panels
- Rounded button design with hover effects
- Responsive layout with CardLayout navigation
- Tabbed interfaces for profile management
- Real-time data updates
- Comprehensive error messages and validation feedback

## Technical Stack

- **Language**: Java 17+
- **GUI**: Swing with FlatLaf theme
- **Database**: MongoDB (local)
- **Charting**: JFreeChart for data visualization
- **Build**: Plain Java project (no build tool required)

## Installation & Setup

### Prerequisites
- Java Development Kit (JDK) 11 or later
- MySQL Server 5.7 or later
- MySQL JDBC Driver (included in lib folder)

### Step 1: Database Setup (MongoDB)

1. Start a local MongoDB server (e.g., `mongod`).
2. Run the initialization script to create DB and indexes:
   ```powershell
   mongo mongo-init.js
   ```
3. The script creates the `fittrack_pro` database and initial collections/indexes.

### Step 2: Configuration

1. Edit `config.properties` in the project root:
   ```properties
   mongo.uri=mongodb://localhost:27017
   ```

2. Save the file

### Step 3: Compile & Run

1. Compile the project:
   ```bash
   javac -d bin -cp "lib/*" src/**/*.java
   ```

2. Run the application:
   ```bash
   java -cp "bin:lib/*" FitTrackProApp
   ```

Or use an IDE like IntelliJ IDEA or Eclipse to import and run the project.

## Usage Guide

### First Time Setup

1. **Register an Account**
   - Click "Don't have an account? Sign up"
   - Fill in all required fields with valid information
   - Passwords must be at least 6 characters
   - Names must be letters only
   - Weight: 20-500 kg, Height: 100-300 cm

2. **Login**
   - Enter username and password
   - Click LOGIN

### Main Dashboard

- **Dashboard Tab**: View overall fitness summary
- **Workouts Tab**: Add, edit, or delete workout records
- **Calories Tab**: Log food and calorie intake
- **BMI Calculator**: Quick BMI calculation tool
- **Water Intake**: Track daily water consumption
- **Goals Tab**: Set and monitor weight goals
- **Reports**: View charts and analytics
- **Profile Tab**: Manage account settings

### Adding a Workout

1. Go to Workouts tab
2. Enter workout name, duration (minutes), and calories burned
3. Click "Add" button
4. View all workouts in the table

### Editing a Workout

1. Select a workout from the table
2. Modify the values in the form fields
3. Click "Update" button
4. Click "Clear" to deselect

### Deleting Data

1. Select the item from the table
2. Click "Delete"
3. Confirm the deletion

### Setting a Fitness Goal

1. Go to Goals tab
2. Enter target weight in kg
3. Click "Set Goal"
4. Monitor progress on Dashboard

### Changing Password

1. Go to Profile tab
2. Click "Change Password" tab
3. Enter current and new password
4. Click "Change Password"

## Project Structure

```
fittrack_pro/
├── src/
│   ├── FitTrackProApp.java          # Entry point
│   ├── database/
│   │   └── DatabaseConnection.java   # DB connection manager
│   ├── model/                        # Data models
│   │   ├── User.java
│   │   ├── Workout.java
│   │   ├── CalorieEntry.java
│   │   ├── WaterIntake.java
│   │   └── FitnessGoal.java
│   ├── dao/                          # Data Access Objects
│   │   ├── UserDAO.java
│   │   ├── WorkoutDAO.java
│   │   ├── CalorieDAO.java
│   │   ├── WaterIntakeDAO.java
│   │   └── GoalDAO.java
│   ├── ui/                           # User Interface
│   │   ├── LoginFrame.java
│   │   ├── MainFrame.java
│   │   ├── DashboardPanel.java
│   │   ├── WorkoutPanel.java
│   │   ├── CaloriePanel.java
│   │   ├── BMIPanel.java
│   │   ├── WaterPanel.java
│   │   ├── GoalPanel.java
│   │   ├── ProfilePanel.java
│   │   ├── ReportPanel.java
│   │   ├── RoundedButton.java
│   │   └── GradientPanel.java
│   ├── service/
│   │   └── Session.java              # Session management
│   └── utils/
│       ├── PasswordUtil.java         # Password hashing
│       ├── ValidateUtil.java         # Input validation
│       └── ConfigManager.java        # Configuration management
├── lib/                              # External libraries
├── config.properties                 # Application configuration
├── database-init.sql                 # Database schema
└── README.md                         # This file
```

## Input Validation Rules

- **Username**: 3-20 characters, alphanumeric + underscore only
- **Password**: Minimum 6 characters
- **Full Name**: 2-50 characters, letters only
- **Age**: 13-120 years
- **Weight**: 20-500 kg
- **Height**: 100-300 cm
- **Calories**: 0-10000 kcal
- **Duration**: 1-1440 minutes

## Security Considerations

1. **Password Hashing**: All passwords are hashed using PBKDF2 with 10,000 iterations
2. **Input Validation**: All inputs are validated before database operations
3. **Prepared Statements**: SQL injection is prevented using PreparedStatements
4. **Configuration Files**: Database credentials are externalized in config.properties
5. **Session Management**: Sessions are stored in memory and cleared on logout

### Troubleshooting

### MongoDB Connection Error
- Verify MongoDB server is running (`mongod`).
- Check `config.properties` for the correct `mongo.uri`.
- Run `mongo mongo-init.js` to ensure collections and indexes exist.

### Driver Issues
- Ensure `mongodb-driver-sync` JAR is present in `lib/` (use `fetch-libs.ps1`).

### Password Hashing Errors
- Ensure Java version supports PBKDF2
- Check that PasswordUtil class is compiled correctly

### UI Issues
- Ensure FlatLaf library is in the classpath
- On Linux/Mac, you may need to adjust display settings

## Performance Optimization

- Database indexes created on frequently queried columns
- Connection pooling for better resource management
- Lazy loading of dashboard data
- Efficient query design for weekly/monthly reports

## Future Enhancements

- Export reports to PDF/Excel
- Mobile app version
- Cloud synchronization
- Advanced analytics and machine learning predictions
- Social features (friend leaderboards)
- Integration with fitness devices
- Meal planning suggestions
- Workout recommendations

## Contributing

To contribute improvements:
1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## License

This project is open-source and available under the MIT License.

## Support

For issues, questions, or suggestions, please create an issue in the project repository or contact the development team.

## Version History

### v1.0.0 (Current)
- Initial release
- Core fitness tracking features
- User authentication with password hashing
- Dashboard with real-time metrics
- Comprehensive reporting system
- Profile management
- Input validation and error handling

---

**FitTrack Pro** - Your Personal Fitness Companion
