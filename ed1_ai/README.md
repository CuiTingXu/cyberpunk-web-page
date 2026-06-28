# Task Manager // CYBERPUNK EDITION

A Java Swing desktop application with **Cyberpunk/Sci-Fi aesthetic** for managing personal tasks, built using AI-assisted "vibe coding" techniques.

## Project Overview

Task Manager is a feature-rich personal productivity application with a stunning **cyberpunk neon interface**. The application features glowing borders, LED-style fonts, smooth animations, and a dark futuristic theme.

### Features

- **Task Management**: Create, edit, delete, and toggle task completion status
- **Priority System**: Neon color-coded priorities (Red=HIGH, Yellow=MEDIUM, Green=LOW)
- **Category Support**: Organize tasks as Personal, Work, or Study
- **Due Dates**: Set due dates with validation
- **Filtering**: Filter tasks by status, priority, or category
- **Statistics**: Real-time task statistics with cyberpunk styling
- **Data Persistence**: Automatic saving to local file system
- **Export Functionality**: Export tasks to text file
- **Cyberpunk UI**: Neon colors, glowing borders, LED fonts, dark theme
- **Animations**: Smooth fade-in, glitch effects, and cyberpunk transitions

## Setup Instructions

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- A text editor or IDE (IntelliJ IDEA, Eclipse, or VS Code recommended)

### Installation

1. Clone or download the project files
2. Ensure Java is installed and configured in your system PATH
3. Navigate to the project root directory

### Building the Application

**Using Command Line:**

```bash
# Compile all Java files
javac -d out src/com/taskmanager/**/*.java src/com/taskmanager/*.java

# Run the application
java -cp out com.taskmanager.TaskManagerApp
```

**Using IDE:**

1. Import the project into your IDE
2. Set the source folder to `src`
3. Set the output folder to `out`
4. Run `TaskManagerApp.java` as the main class

## Usage Guide

### Main Window

- **Task Table**: Displays all tasks with ID, title, category, priority, due date, and status
- **Navigation Buttons**: Access Add Task, Settings, and About windows from the header
- **Action Buttons**: Edit, Delete, Toggle Complete, and Refresh selected tasks
- **Sidebar**: View statistics and filter tasks by different criteria
- **Double-click**: Double-click a task row to quickly edit it

### Adding a Task

1. Click the "+ New Task" button in the header
2. Fill in the required fields (Title is mandatory)
3. Select priority and category from dropdown menus
4. Optionally enter a due date in format: yyyy-MM-dd HH:mm
5. Click "Add Task" to save

### Editing a Task

1. Select a task from the table
2. Click the "Edit" button or double-click the task
3. Modify the desired fields
4. Click "Save Changes" to update

### Settings

- **Export Tasks**: Save all tasks to a text file
- **Clear All Tasks**: Delete all tasks (requires confirmation)
- **View Statistics**: See current task counts

## Technical Implementation

### Architecture

The application follows a clean MVC (Model-View-Controller) architecture:

- **Model**: `Task.java` and `TaskManager.java` handle data and business logic
- **View**: UI components in the `ui` package provide the user interface
- **Controller**: Event listeners and handlers manage user interactions

### Key Components

1. **Task.java**: Data model for individual tasks with all properties
2. **TaskManager.java**: Singleton class managing task operations and file persistence
3. **ThemeManager.java**: Provides consistent styling and theming across the application
4. **MainWindow.java**: Primary application window with task table and navigation
5. **AddTaskWindow.java**: Dialog for creating new tasks
6. **EditTaskWindow.java**: Dialog for modifying existing tasks
7. **SettingsWindow.java**: Application settings and data management
8. **AboutWindow.java**: Application information and version details
9. **TaskManagerApp.java**: Main entry point launching the application

### Design Patterns Used

- **Singleton Pattern**: TaskManager ensures a single instance for task operations
- **Observer Pattern**: TaskChangeListener interface allows UI components to react to data changes
- **MVC Architecture**: Clear separation between data, presentation, and logic

### Data Persistence

The application uses Java serialization to save and load tasks:

- **File**: `tasks.dat` (binary format)
- **Save**: Automatically triggered after any task modification
- **Load**: Performed at application startup
- **Error Handling**: Graceful handling of file not found, corrupted data, and I/O errors

### UI/UX Design

- **Color Scheme**: Modern blue theme with consistent primary, secondary, and accent colors
- **Typography**: Segoe UI font family with appropriate sizing for different elements
- **Components**: Custom-styled buttons, text fields, and tables
- **Feedback**: Confirmation dialogs and status messages for all user actions
- **Accessibility**: Clear labels, proper tab order, and keyboard navigation support

## File Structure

```
TaskManager/
├── src/
│   └── com/
│       └── taskmanager/
│           ├── model/
│           │   ├── Task.java
│           │   └── TaskManager.java
│           ├── ui/
│           │   ├── ThemeManager.java
│           │   ├── MainWindow.java
│           │   ├── AddTaskWindow.java
│           │   ├── EditTaskWindow.java
│           │   ├── SettingsWindow.java
│           │   └── AboutWindow.java
│           └── TaskManagerApp.java
├── tasks.dat (generated at runtime)
└── README.md
```

## Vibe Coding Process

This project was developed using AI-assisted "vibe coding" techniques. The complete development process, including prompts, iterations, and reflections, is documented in `VIBE_CODING_JOURNAL.md`.

## Future Enhancements

- Search functionality for tasks
- Drag-and-drop reordering
- Recurring tasks
- Notifications and reminders
- Dark mode theme option
- Cloud synchronization
- Mobile companion app

## License

This project is for educational purposes as part of a CS course final project.

## Author

Developed as part of CS Final Project - Java Swing Application with Vibe Coding