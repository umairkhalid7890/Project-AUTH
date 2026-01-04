# Login App - Android Assignment 2

## 📱 Project Overview

An extended Android login application featuring complete authentication functionality, user registration, password recovery, and multi-screen navigation using Intents.

**Base Project**: Forked and extended from [android-login-app](https://github.com/Azzzhar7/android-login-app)

## ✨ Features Implemented

### 1. **Login Functionality** ✅
- Username and password authentication
- Hard-coded credentials validation
- Input validation with error handling
- Success/failure feedback via Toast messages

### 2. **Registration Page** ✅
- Complete user registration form
- Fields: Full Name, Email, Username, Password, Confirm Password
- Email format validation using regex
- Password strength validation (min 6 characters)
- Password matching confirmation
- Successful registration redirects to login

### 3. **Forgot Password** ✅
- Email-based password recovery interface
- Email format validation
- Simulated reset link sending
- Navigation to Reset Password screen

### 4. **Reset Password** ✅
- New password input with confirmation
- Password strength validation
- Password matching validation
- Successful reset returns to login screen

### 5. **Landing Page (Home)** ✅
- Personalized welcome message with username
- Dashboard layout with app features
- Logout functionality
- Clean activity stack management

### 6. **Intent-Based Navigation** ✅
- Seamless navigation between all screens
- Data passing via Intent extras
- Proper activity lifecycle management
- Back button handling

---

## 🚀 Navigation Flow

```
Login Screen (MainActivity)
    ├─→ Registration Screen → Login Screen
    ├─→ Forgot Password → Reset Password → Login Screen
    └─→ [Successful Login] → Landing Page
                              └─→ [Logout] → Login Screen
```

### Detailed Navigation Map:

1. **Login Screen** → Entry point
   - Click "Register" → Registration Activity
   - Click "Forgot Password?" → Forgot Password Activity
   - Successful login → Landing Activity (passes username)

2. **Registration Screen**
   - Fill form and register → Login Screen
   - Click "Login" link → Back to Login Screen

3. **Forgot Password Screen**
   - Enter email → Reset Password Activity (passes email)
   - Click "Login" link → Back to Login Screen

4. **Reset Password Screen**
   - Set new password → Login Screen (clears activity stack)

5. **Landing Page**
   - Click "Logout" → Login Screen (clears activity stack)

---

## 🧪 Test Credentials

```
Username: admin
Password: admin123
```

---

## 📂 Project Structure

```
app/
├── src/main/
│   ├── java/com/example/loginapp/
│   │   ├── MainActivity.java              # Login screen
│   │   ├── RegistrationActivity.java      # User registration
│   │   ├── ForgotPasswordActivity.java    # Password recovery
│   │   ├── ResetPasswordActivity.java     # Password reset
│   │   └── LandingActivity.java           # Home/Dashboard
│   ├── res/
│   │   ├── layout/
│   │   │   ├── activity_main.xml
│   │   │   ├── activity_registration.xml
│   │   │   ├── activity_forgot_password.xml
│   │   │   ├── activity_reset_password.xml
│   │   │   └── activity_landing.xml
│   │   ├── values/
│   │   │   ├── strings.xml
│   │   │   ├── colors.xml
│   │   │   └── themes.xml
│   │   └── drawable/
│   └── AndroidManifest.xml
└── build.gradle
```

---

## 🛠️ Technologies Used

- **Language**: Java
- **IDE**: Android Studio
- **UI**: XML Layouts with ConstraintLayout
- **Components**: 
  - Activities (5)
  - Intents for navigation
  - TextInputLayout for material design inputs
  - Toast for user feedback
  - CardView for dashboard
  - Material Design Components

---

## 📋 Installation & Setup

### Prerequisites
- Android Studio (Latest version)
- JDK 8 or higher
- Android SDK API 21+

### Steps

1. **Clone the repository**
   ```bash
   git clone [your-repo-url]
   cd login-app
   ```

2. **Open in Android Studio**
   - File → Open → Select project folder
   - Wait for Gradle sync to complete

3. **Build the project**
   - Build → Make Project (Ctrl+F9)

4. **Run the app**
   - Select emulator or connect physical device
   - Run → Run 'app' (Shift+F10)

---

## 🎨 UI Components Used

| Component | Usage |
|-----------|-------|
| **EditText** | Username, password, email inputs |
| **Button** | Login, Register, Reset, Logout |
| **TextView** | Labels, clickable links, information |
| **ConstraintLayout** | Responsive UI positioning |
| **ScrollView** | Scrollable forms |
| **CardView** | Dashboard card design |
| **TextInputLayout** | Material design input fields |
| **Toast** | User feedback messages |

---

## ✅ Validation Implemented

### Login Validation
- ✓ Empty field check
- ✓ Credential matching
- ✓ User feedback via Toast

### Registration Validation
- ✓ All fields required
- ✓ Email format validation (Patterns.EMAIL_ADDRESS)
- ✓ Password minimum length (6 characters)
- ✓ Password confirmation match
- ✓ Individual error messages

### Password Recovery Validation
- ✓ Email required
- ✓ Email format validation
- ✓ Success confirmation

### Password Reset Validation
- ✓ Both fields required
- ✓ Password minimum length
- ✓ Password confirmation match
- ✓ Success feedback

---

## 🔄 Intent Usage Examples

### Basic Navigation
```java
Intent intent = new Intent(MainActivity.this, RegistrationActivity.class);
startActivity(intent);
```

### Navigation with Data
```java
Intent intent = new Intent(MainActivity.this, LandingActivity.class);
intent.putExtra("USERNAME", username);
startActivity(intent);
```

### Receiving Intent Data
```java
Intent intent = getIntent();
String username = intent.getStringExtra("USERNAME");
```

### Clear Activity Stack (Logout)
```java
Intent intent = new Intent(LandingActivity.this, MainActivity.class);
intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
startActivity(intent);
```

---

## 📸 Screenshots

### 1. Login Screen
![Login Screen](screenshots/login.png)

### 2. Registration Screen
![Registration](screenshots/registration.png)

### 3. Forgot Password
![Forgot Password](screenshots/forgot_password.png)

### 4. Reset Password
![Reset Password](screenshots/reset_password.png)

### 5. Landing Page
![Landing Page](screenshots/landing.png)

*Note: Add actual screenshots in the `screenshots/` folder*

---

## 🐛 Known Issues & Future Enhancements

### Current Limitations
- Hard-coded credentials (not connected to database)
- Email sending is simulated (not actually sent)
- No actual user data storage

### Future Enhancements
- [ ] SQLite database integration for user storage
- [ ] Actual email sending via API
- [ ] Session management with SharedPreferences
- [ ] Password encryption
- [ ] Remember me functionality
- [ ] Social media login integration
- [ ] Profile editing
- [ ] More dashboard features

---

## 📝 Assignment Details

**Course**: Mobile Application Development  
**Assignment**: #2 - Login App Extension  
**Instructor**: Muhammad Azhar  
**Program**: BSSE / BSCS  
**Semester**: 5

---

## 👨‍💻 Development Notes

### Activity Lifecycle Handling
- Proper onCreate() implementation in all activities
- Intent data retrieval and usage
- Activity stack management for logout

### Material Design Implementation
- TextInputLayout for floating labels
- Material buttons with custom colors
- CardView for elevated components
- ConstraintLayout for responsive design

### Code Organization
- Separate activity classes for each screen
- Clear method naming conventions
- Proper resource naming in XML
- Comments for code clarity

---

## 📄 License

This project is created for educational purposes as part of a university assignment.

---

## 🙏 Acknowledgments

- Base project template from [Azzzhar7/android-login-app](https://github.com/Azzzhar7/android-login-app)
- Android Documentation and Guides
- Material Design Guidelines

---

## 📧 Contact

For any queries regarding this project, please contact through the course instructor.

---

**Made with ❤️ for Mobile Application Development Course**
#   P r o j e c t - A U T H  
 