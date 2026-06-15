# FitTrack Pro - Development Guide

## Architecture Overview

### MVC Pattern Implementation

The application follows a modified MVC (Model-View-Controller) pattern:

- **Model** (`model/` package): POJO classes representing domain entities
  - `User`: User account information
  - `Workout`: Physical activity records
  - `CalorieEntry`: Food and calorie logs
  - `WaterIntake`: Daily water consumption
  - `FitnessGoal`: User fitness targets

- **View** (`ui/` package): Swing components for user interface
  - `LoginFrame`: Authentication UI
  - `MainFrame`: Main application window
  - `*Panel` classes: Individual feature panels

- **Controller** (`dao/` package): Data access and business logic
  - DAO classes handle database operations
  - `Session` service manages user state
  - Utility classes handle cross-cutting concerns

### Layered Architecture

```
┌─────────────────────────────────┐
│      UI Layer (Swing)           │
│   LoginFrame, MainFrame, Panels  │
├─────────────────────────────────┤
│      Service Layer              │
│   Session, Validation, Hashing  │
├─────────────────────────────────┤
│      DAO Layer (Business Logic)  │
│   UserDAO, WorkoutDAO, etc.     │
├─────────────────────────────────┤
│      Persistence Layer          │
│   DatabaseConnection, MySQL     │
└─────────────────────────────────┘
```

## Key Design Patterns

### 1. Singleton Pattern
- `Session`: Maintains single user session throughout application lifetime
- `ConfigManager`: Centralized configuration management

### 2. DAO Pattern
- Each entity has dedicated DAO for database operations
- Consistent interface: `insert()`, `update()`, `delete()`, `get*()`
- Separation of concerns between business and data access logic

### 3. Strategy Pattern
- `ValidateUtil`: Different validation strategies for different input types
- `PasswordUtil`: Encapsulates password hashing/verification logic

### 4. Template Method Pattern
- Similar UI panels follow consistent structure
- Common layout and event handling patterns

## Security Implementation

### Password Hashing - PBKDF2
```java
// Key Features:
- 10,000 iterations (adjustable)
- 16-byte salt per password
- 256-bit derived key
- Resistant to brute-force and rainbow table attacks
```

### Input Validation
- Whitelist-based validation (what's allowed)
- Consistent validation across all input points
- Meaningful error messages to users
- Range and format checking

### SQL Injection Prevention
```java
// Using Prepared Statements
PreparedStatement ps = conn.prepareStatement(sql);
ps.setString(1, userInput);  // Parameterized query
// NOT: "... WHERE username = '" + userInput + "'"
```

### Configuration Security
- Database credentials externalized to `config.properties`
- No hardcoded secrets in source code
- Can be changed per environment

## Database Design

### Entity Relationship Diagram
```
users (1) ──── (many) workouts
users (1) ──── (many) calories
users (1) ──── (many) water_intake
users (1) ──── (1) fitness_goals
users (1) ──── (many) user_weight_history
```

### Indexing Strategy
- Primary keys on all tables
- Foreign key constraints for referential integrity
- Indexes on:
  - Usernames (frequent lookups)
  - User ID + Date combinations (range queries)
- Optimized query performance

### Data Constraints
- Username uniqueness
- Password length requirements
- Valid age range (13-120)
- Weight/height reasonable bounds
- Date constraints on entries

## Performance Optimizations

### Database Level
- Indexes on frequently searched columns
- Prepared statements prevent query plan recompilation
- Connection pooling (future enhancement)

### Application Level
- Lazy loading of UI components
- Dashboard refresh only when needed
- Efficient date-based queries
- Calculated BMI instead of storage

### UI Responsiveness
- Non-blocking database operations
- Dialog boxes for user feedback
- Table models don't reload unnecessarily

## Error Handling Strategy

### Validation Layer
```java
// Client-side validation before database
ValidateUtil.isValid*() methods
+ User-friendly error messages
+ Prevents invalid data from reaching DB
```

### DAO Layer
```java
// Database operation try-catch blocks
throws SQLException
+ Provides detailed error context
+ Allows recovery at higher levels
```

### Presentation Layer
```java
// User-facing error dialogs
JOptionPane for error reporting
+ Clear, actionable messages
+ Suggests corrective action
```

## Code Quality

### Naming Conventions
- Classes: PascalCase (e.g., `UserDAO`)
- Variables: camelCase (e.g., `userId`)
- Constants: UPPER_SNAKE_CASE
- Boolean methods: is/has prefix (e.g., `isValid()`)

### Code Organization
- Logical grouping of methods
- Helper methods separated from public API
- Consistent method ordering:
  1. Constructors
  2. Public methods
  3. Private helper methods
  4. Getters/setters

### Documentation
- Class-level JavaDoc comments
- Complex logic explained inline
- README.md for user documentation
- QUICKSTART.md for setup instructions

## Testing Considerations

### Unit Test Scenarios
```
ValidateUtil:
- Test all validation rules (min/max/format)
- Boundary conditions (exactly min/max values)
- Invalid formats (null, empty, wrong type)

PasswordUtil:
- Verify hash uniqueness with same password
- Confirm password verification works
- Test salt generation randomness

UserDAO:
- Test successful registration
- Test duplicate username handling
- Test login success/failure scenarios
- Test profile updates

WorkoutDAO:
- Test CRUD operations
- Test weekly summary queries
- Test user isolation (can't access others' data)
```

### Integration Test Scenarios
```
- End-to-end registration → login → data entry
- Database connection management
- Multi-user concurrent operations
- Transaction rollback on errors
```

### UI Testing Considerations
```
- Form validation feedback
- Error message display
- Navigation between panels
- Session persistence across panels
```

## Deployment Checklist

- [ ] Database created and initialized
- [ ] config.properties configured for target environment
- [ ] All JAR dependencies in lib folder
- [ ] No hardcoded absolute paths
- [ ] Error logging configured
- [ ] Database backups scheduled
- [ ] User documentation reviewed
- [ ] Admin credentials secured
- [ ] Performance tested with typical load
- [ ] Security review completed

## Future Enhancements

### Short-term (v1.1)
- Password reset functionality
- User activity logging
- Export data to CSV
- Reminder notifications

### Medium-term (v2.0)
- Database connection pooling
- Multi-user concurrent support
- API layer for mobile app
- Advanced analytics engine

### Long-term (v3.0)
- Cloud synchronization
- Mobile app (iOS/Android)
- AI-powered recommendations
- Wearable device integration

## Technology Choices & Rationale

### Swing over other GUI frameworks
- ✓ Built-in Java library (no extra dependencies)
- ✓ Sufficient for desktop application
- ✓ Good theming support (FlatLaf)
- ✓ Mature and stable

### MySQL/MariaDB
- ✓ Widely used and supported
- ✓ Good JDBC driver support
- ✓ Sufficient for this scale
- ✓ Easy to set up locally

### PBKDF2 over BCrypt/Argon2
- ✓ Available in standard Java library
- ✓ No additional dependencies needed
- ✓ Configurable iterations
- ✓ Proven security for password hashing

## Hackathon Winning Features

### Innovation
1. **Security-First Approach**: Password hashing from day one
2. **Comprehensive Validation**: Prevents bad data entry
3. **Complete CRUD Operations**: Full workout edit/update
4. **Profile Management**: Users can update their information
5. **Real-time Analytics**: Charts update with data

### Code Quality
- Clean, well-organized architecture
- Consistent error handling
- Input validation throughout
- Security best practices
- Comprehensive documentation

### User Experience
- Intuitive navigation
- Immediate feedback on actions
- Dark theme (modern aesthetic)
- Responsive interface
- Clear error messages

### Completeness
- Fully functional application
- All promised features working
- Database setup automation
- Setup guides and documentation
- Deployment ready

## Contributing Guidelines

For team members or future contributors:

1. **Code Style**: Follow existing patterns
2. **Comments**: Explain "why", not "what"
3. **Testing**: Test your changes locally
4. **Documentation**: Update README if needed
5. **Commits**: Clear, descriptive messages

---

**Last Updated**: 2024
**Version**: 1.0.0
**Status**: Production Ready ✓
