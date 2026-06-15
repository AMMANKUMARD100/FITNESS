// MongoDB initialization script for FitTrack Pro

db = db.getSiblingDB('fittrack_pro');

// Users collection
db.createCollection('users');
db.users.createIndex({ username: 1 }, { unique: true });

// Workouts
db.createCollection('workouts');
db.workouts.createIndex({ userId: 1, workoutDate: 1 });

// Calories
db.createCollection('calories');
db.calories.createIndex({ userId: 1, entryDate: 1 });

// Water intake
db.createCollection('water_intake');
db.water_intake.createIndex({ userId: 1, intakeDate: 1 }, { unique: true });

// Fitness goals
db.createCollection('fitness_goals');

// User weight history
db.createCollection('user_weight_history');

// Sample admin user (password hashed placeholder - update via app)
db.users.insertOne({ username: 'admin', fullName: 'Administrator', age: 30, gender: 'Other', weight: 70, height: 175, createdAt: new Date() });

print('MongoDB init complete for fittrack_pro');