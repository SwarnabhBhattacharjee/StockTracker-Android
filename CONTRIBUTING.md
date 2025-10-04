# Contributing to Stock Tracker Android

Thank you for considering contributing to the Stock Tracker Android app! This document provides guidelines and information for contributors.

## Getting Started

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK API level 24 or higher
- Git for version control
- Knowledge of Kotlin and Android development

### Development Setup

1. **Fork the repository**
   ```bash
   gh repo fork SwarnabhBhattacharjee/StockTracker-Android --clone
   ```

2. **Open in Android Studio**
   - Import the project in Android Studio
   - Sync project with Gradle files
   - Wait for indexing to complete

3. **Set up Google Drive API (optional for development)**
   - Create a project in Google Cloud Console
   - Enable Google Drive API
   - Add your `google-services.json` file to the app directory
   - Or use the template file for basic testing

## How to Contribute

### Reporting Bugs
- Use the GitHub issue tracker
- Include detailed description of the bug
- Provide steps to reproduce
- Include device/OS information
- Add screenshots if applicable

### Suggesting Enhancements
- Check existing issues first
- Provide clear description of the enhancement
- Explain why this enhancement would be useful
- Consider the scope and complexity

### Code Contributions

#### Branch Naming
- `feature/feature-name` for new features
- `bugfix/issue-description` for bug fixes
- `refactor/component-name` for code refactoring
- `docs/update-description` for documentation updates

#### Coding Standards
- Follow Kotlin coding conventions
- Use meaningful variable and function names
- Add comments for complex logic
- Follow MVVM architecture patterns
- Use Repository pattern for data access

#### Pull Request Process
1. **Create a feature branch**
   ```bash
   git checkout -b feature/your-feature-name
   ```

2. **Make your changes**
   - Write clean, readable code
   - Add unit tests for new functionality
   - Update documentation as needed

3. **Test your changes**
   - Ensure the app builds successfully
   - Test on different screen sizes
   - Verify existing functionality works

4. **Commit your changes**
   ```bash
   git add .
   git commit -m "Add feature: descriptive commit message"
   ```

5. **Push to your fork**
   ```bash
   git push origin feature/your-feature-name
   ```

6. **Create Pull Request**
   - Use a clear, descriptive title
   - Explain what your changes do
   - Reference any related issues
   - Include screenshots for UI changes

#### Code Review
- All contributions require code review
- Address feedback constructively
- Update your PR based on review comments
- Maintain discussion in PR comments

## Development Guidelines

### Architecture
- Follow MVVM pattern
- Use Repository pattern for data access
- Implement proper dependency injection
- Separate concerns appropriately

### Database
- Use Room for database operations
- Follow entity relationship best practices
- Add migration scripts for schema changes
- Use proper foreign key constraints

### UI/UX
- Follow Material Design guidelines
- Ensure responsive design
- Test on different screen sizes
- Maintain consistency with existing UI

### Testing
- Write unit tests for business logic
- Add integration tests for database operations
- Test UI components where applicable
- Ensure good test coverage

### Performance
- Optimize database queries
- Use appropriate data structures
- Handle background operations properly
- Implement proper error handling

## Project Structure

```
app/src/main/java/com/stocktracker/app/
├── data/
│   ├── dao/                 # Database access objects
│   ├── database/            # Room database setup
│   ├── entity/              # Database entities
│   └── model/               # Business data models
├── repository/              # Data repository layer
├── service/                 # Business services
├── ui/                      # UI components
│   ├── transactions/        # Transaction management
│   ├── portfolio/           # Portfolio tracking
│   ├── reports/             # Reporting functionality
│   └── settings/            # App settings
└── utils/                   # Utility classes
```

## Feature Development

### Adding New Features
1. **Plan the feature**
   - Define requirements clearly
   - Consider database schema changes
   - Plan UI/UX changes
   - Consider impact on existing features

2. **Database changes**
   - Add new entities if needed
   - Update DAOs for new operations
   - Create migration scripts
   - Update repository layer

3. **Business logic**
   - Implement in repository/service layer
   - Add proper error handling
   - Consider performance implications
   - Write unit tests

4. **UI implementation**
   - Follow existing design patterns
   - Use Material Design components
   - Ensure accessibility
   - Test on different devices

### Code Quality
- Use meaningful names for classes, methods, and variables
- Keep functions small and focused
- Remove unused imports and code
- Format code consistently
- Add KDoc comments for public APIs

## Getting Help

- Join discussions in GitHub issues
- Read the project README thoroughly
- Check existing code for patterns
- Ask questions in pull request comments

## Recognition

Contributors will be recognized in the project's README and release notes. Thank you for making Stock Tracker better!

## License

By contributing to Stock Tracker, you agree that your contributions will be licensed under the MIT License.