# FitTrack Pro - Quick Start Guide

## 🚀 Getting Started in 5 Minutes

### What You Need
- Java 11 or newer
- MySQL Server
- The project files

### Step 1: Set Up Database (2 minutes)

**Windows:**
```cmd
cd path\to\project
mysql -u root -p < database-init.sql
```

**Mac/Linux:**
```bash
cd path/to/project
mysql -u root -p < database-init.sql
```

### Step 2: Configure Database Connection (1 minute)

1. Open `config.properties` in the project root folder
2. Update these lines with your MySQL credentials:
   ```properties
   db.url=jdbc:mysql://localhost:3306/fittrack_pro?allowPublicKeyRetrieval=true&useSSL=false
   db.user=root
   db.password=your_password_here
   ```
3. Save the file

### Step 3: Run the Application (1 minute)

**Option A: Using IDE (Recommended)**
1. Open the project in IntelliJ IDEA or Eclipse
2. Right-click on `FitTrackProApp.java`
3. Select "Run"

**Option B: Using Command Line**
```bash
# Compile
javac -d bin -cp "lib/*" src/**/*.java

# Run
java -cp "bin:lib/*" FitTrackProApp
```

### Step 4: Create Your Account (1 minute)

1. Click "Don't have an account? Sign up"
2. Fill in the registration form:
   - Username (3-20 characters, letters/numbers/underscore)
   - Password (min 6 characters)
   - Full Name (letters only)
   - Age (13-120)
   - Gender
   - Weight in kg (20-500)
   - Height in cm (100-300)
3. Click "SIGN UP"
4. Login with your credentials

## 📊 Using FitTrack Pro

### Dashboard
View your daily fitness summary at a glance:
- Total workouts completed
- Calories consumed today
- Calories burned today
- Your BMI status
- Progress toward your fitness goal

### Workouts
Track all your physical activities:
1. Enter workout name
2. Set duration (minutes)
3. Input calories burned
4. Click "Add"
5. Edit or delete any entry

### Calories
Log your food intake:
1. Enter food name
2. Input calories
3. Select meal type
4. Click "Add"

### Water Intake
Monitor your daily hydration:
- Click "+" to add a glass
- Click "-" to remove
- Track progress toward 8-glass goal

### Goals
Set and track fitness targets:
1. Enter target weight
2. Click "Set Goal"
3. Watch progress on Dashboard

### Reports
Visualize your progress with charts:
- Weekly workout duration
- Daily calorie consumption
- Weight trend over time

### Profile
Manage your account:
- Update personal information
- Change your password

## ✅ Features Included

✓ Secure user authentication with password hashing
✓ Complete workout management (add/edit/delete)
✓ Calorie tracking by meal type
✓ Water intake monitoring
✓ BMI calculation
✓ Fitness goal setting
✓ Data visualization with charts
✓ User profile management
✓ Input validation with helpful error messages
✓ Responsive dark theme UI

## 🔒 Security

- Passwords are encrypted using PBKDF2 hashing
- All database queries use prepared statements
- Input validation prevents invalid data
- Configuration kept in config.properties (not hardcoded)
- Session management with automatic logout

## 📁 File Structure

After setup, your project folder should look like:
```
fittrack_pro/
├── src/                  (source code)
├── lib/                  (external libraries)
├── config.properties     (database config)
├── database-init.sql     (database schema)
├── README.md            (full documentation)
└── QUICKSTART.md        (this file)
```

## 🐛 Troubleshooting

**"Can't connect to database"**
- Check MySQL is running
- Verify credentials in config.properties
- Ensure database-init.sql was executed

**"Driver not found"**
- Check lib folder has mysql-connector-java JAR
- Verify build includes lib folder in classpath

**"Import errors in IDE"**
- Right-click project → Build Path → Configure Build Path
- Add all JARs from lib folder to classpath
- Rebuild project

## 📞 Support

If you encounter issues:
1. Check that MySQL is running
2. Verify config.properties is correct
3. Ensure all libraries are in lib folder
4. Check Java version is 11 or higher

## 🎯 Next Steps

1. ✓ Start the application
2. ✓ Create your account
3. ✓ Log some workouts
4. ✓ Track your calories
5. ✓ Set fitness goals
6. ✓ Check your progress on the Dashboard

Enjoy FitTrack Pro! 💪
