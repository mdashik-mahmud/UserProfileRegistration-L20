📱 User Profile Registration – L20

An Android application for managing user and employee profiles with a clean Material Design interface and local data storage.

📌 Project Overview

User Profile Registration – L20 is an Android application developed using Kotlin. It allows users to create, view, update, delete, and search employee profiles. The app uses MVVM architecture and Room Database for efficient local data management.

This project was developed to practice modern Android development concepts, including CRUD operations, Repository patterns, ViewModel, and RecyclerView.

✨ Features

- ✅ Add new user profiles
- ✅ View complete profile information
- ✅ Edit existing profiles
- ✅ Delete profiles with confirmation
- ✅ Search profiles
- ✅ Display the total number of profiles
- ✅ Store data locally using Room Database
- ✅ Material Design-based user interface
- ✅ RecyclerView for displaying profiles

🛠️ Technologies & Tools

Technology| Usage
Kotlin| Primary programming language
XML| UI design
View Binding| View access
MVVM| Application architecture
Room Database| Local data storage
LiveData| Observable data management
Kotlin Coroutines| Background operations
RecyclerView| Profile list display
Material Components| UI components
ConstraintLayout| Responsive layouts
Gradle| Project build system

🏗️ Application Architecture

The application follows the Model–View–ViewModel (MVVM) architecture.

       Activities / UI
             │
             ▼
         ViewModel
             │
             ▼
         Repository
             │
             ▼
            DAO
             │
             ▼
       Room Database

Architecture Components

- UI: Displays profile information and handles user interactions.
- ViewModel: Manages UI-related data and application logic.
- Repository: Acts as a bridge between the ViewModel and the database.
- DAO: Defines database operations.
- Room Database: Stores profile information locally.

👤 Profile Information

Each profile contains the following information:

- Full Name
- Address
- Phone Number
- Gmail Address
- Date of Birth

📱 Application Screens

1. Welcome Screen

Provides an introduction to the application and a Get Started button.

2. Profile List Screen

Displays saved profiles, the total profile count, a search bar, and an add-profile button.

3. Add Profile Screen

Allows users to enter and save new profile information.

4. Profile Details Screen

Displays complete information about a selected profile.

📂 Project Structure

app/
└── src/
    └── main/
        ├── java/
        │   └── com/example/name_job2_userprofilereg/
        │       ├── data/
        │       │   ├── Note.kt
        │       │   ├── NoteDao.kt
        │       │   ├── NoteRepository.kt
        │       │   └── AppDatabase.kt
        │       ├── NoteViewModel.kt
        │       ├── NoteAdapter.kt
        │       ├── MainActivity.kt
        │       ├── HomeActivity.kt
        │       └── DetailActivity.kt
        │
        └── res/
            ├── layout/
            ├── drawable/
            └── values/

«The structure above represents the main project components. The exact organization may vary according to the current source-code structure.»

🚀 Getting Started

Prerequisites

Before running this project, make sure you have:

- Android Studio installed
- Android SDK configured
- An Android emulator or physical Android device

Installation

1. Clone the repository:
   
   git clone https://github.com/mdashik-mahmud/UserProfileRegistration-L20.git

2. Open the project in Android Studio.

3. Allow Gradle to synchronize the project.

4. Connect an Android device or launch an emulator.

5. Click Run ▶ to build and launch the application.

🎯 Learning Objectives

This project helped me develop practical experience in:

- Android application development using Kotlin
- MVVM architecture
- Room Database implementation
- CRUD operations
- Repository and ViewModel patterns
- RecyclerView and custom adapters
- Material Design UI development
- Local data persistence
- Kotlin Coroutines and LiveData

🔮 Future Improvements

The following improvements may be added in future versions:

- Advanced input validation
- Improved error handling
- Better database management
- StateFlow or Flow implementation
- Automated unit and UI testing
- Advanced filtering and sorting
- Enhanced accessibility
- Improved UI and user experience

👨‍💻 Author

Md. Ashik Mahmud

🔗 GitHub: "@mdashik-mahmud" (https://github.com/mdashik-mahmud)

🔗 Project Repository

"User Profile Registration – L20" (https://github.com/mdashik-mahmud/UserProfileRegistration-L20)

---

⭐ If you find this project helpful, feel free to explore the repository and provide feedback.
