# Assignment 2 - Setup Guide

## 🎯 Quick Start Guide

This guide will help you set up and submit Assignment 2.

---

## 📦 What's Included

1. **Assignment2_MAD_Submission.docx** - Complete documentation
2. **Java Files** - All 5 activity classes
3. **XML Layouts** - All 5 screen layouts
4. **AndroidManifest.xml** - App configuration
5. **build.gradle** - Dependencies configuration
6. **README.md** - GitHub repository documentation

---

## 🚀 Step-by-Step Setup

### Step 1: Fork Base Repository

1. Visit: https://github.com/Azzzhar7/android-login-app
2. Click "Fork" button (top right)
3. This creates your own copy

### Step 2: Clone Your Fork

```bash
git clone https://github.com/YOUR-USERNAME/android-login-app.git
cd android-login-app
```

### Step 3: Set Up Project in Android Studio

1. Open Android Studio
2. File → Open → Select the cloned folder
3. Wait for Gradle sync

### Step 4: Add New Activity Files

Create these files in `app/src/main/java/com/example/loginapp/`:

- ✅ `RegistrationActivity.java`
- ✅ `ForgotPasswordActivity.java`
- ✅ `ResetPasswordActivity.java`
- ✅ `LandingActivity.java`

Copy the code from provided Java files.

### Step 5: Modify MainActivity.java

Replace the existing `MainActivity.java` with the provided version that includes:
- Navigation to Registration
- Navigation to Forgot Password
- Navigation to Landing page after login

### Step 6: Add Layout Files

Create these files in `app/src/main/res/layout/`:

- ✅ `activity_registration.xml`
- ✅ `activity_forgot_password.xml`
- ✅ `activity_reset_password.xml`
- ✅ `activity_landing.xml`

Modify existing:
- 📝 `activity_main.xml` (replace with provided version)

### Step 7: Update AndroidManifest.xml

Add all new activities to `AndroidManifest.xml`:

```xml
<activity android:name=".RegistrationActivity" />
<activity android:name=".ForgotPasswordActivity" />
<activity android:name=".ResetPasswordActivity" />
<activity android:name=".LandingActivity" />
```

### Step 8: Update build.gradle

Ensure these dependencies are in `app/build.gradle`:

```gradle
implementation 'androidx.appcompat:appcompat:1.6.1'
implementation 'com.google.android.material:material:1.11.0'
implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
implementation 'androidx.cardview:cardview:1.0.0'
```

### Step 9: Sync and Build

1. Click "Sync Now" when prompted
2. Build → Clean Project
3. Build → Rebuild Project

### Step 10: Run and Test

1. Start emulator or connect device
2. Run the app
3. Test all navigation flows:
   - Login → Landing
   - Login → Register → Login
   - Login → Forgot Password → Reset → Login

---

## 📸 Taking Screenshots

### Required Screenshots:

1. **Login Screen**
   - Show the login interface with test credentials hint

2. **Registration Screen**
   - Show the complete registration form

3. **Forgot Password Screen**
   - Show the email input interface

4. **Reset Password Screen**
   - Show the new password fields

5. **Landing Page**
   - Show the welcome dashboard with username

6. **Project Structure**
   - In Android Studio, expand all folders in Project view
   - Take screenshot showing all activities and layouts

7. **GitHub Repository**
   - After pushing, take screenshot of your repository

### How to Take Screenshots:

**On Emulator:**
- Click camera icon in emulator toolbar
- Or use: Ctrl + S (Windows) / Cmd + S (Mac)

**On Physical Device:**
- Use device screenshot function
- Transfer to computer via USB

**Android Studio:**
- Use Windows Snipping Tool / macOS Screenshot
- Or Alt + Print Screen (Windows)

---

## 📤 Pushing to GitHub

### Step 1: Commit Changes

```bash
git add .
git commit -m "Added registration, forgot password, reset password, and landing activities"
```

### Step 2: Push to GitHub

```bash
git push origin main
```

### Step 3: Update README

1. Copy the provided `README.md` to your project root
2. Update with your repository URL
3. Add screenshots to `screenshots/` folder
4. Commit and push again

```bash
git add README.md screenshots/
git commit -m "Updated README with project documentation"
git push origin main
```

---

## 📝 Completing the Word Document

### Step 1: Open Document

Open `Assignment2_MAD_Submission.docx`

### Step 2: Fill Personal Information

- Add your Registration Number
- Add your Full Name
- Select your Program (BSSE/BSCS)
- Select your Section (A/B/C)

### Step 3: Insert Screenshots

Go to each screenshot section and insert your captured images:
1. Right-click → Insert Image
2. Resize to fit page width
3. Ensure image is clear and readable

### Step 4: Add GitHub URL

Replace `[Your GitHub Repository URL]` with your actual repository link:
```
https://github.com/YOUR-USERNAME/android-login-app
```

### Step 5: Review

- ✅ All personal info filled
- ✅ All screenshots inserted
- ✅ GitHub URL added
- ✅ Document formatted properly

---

## ✅ Submission Checklist

Before submitting, ensure you have:

### Code Files
- [ ] All 5 Java activity files created
- [ ] All 5 XML layout files created
- [ ] AndroidManifest.xml updated
- [ ] build.gradle updated
- [ ] App runs without errors

### GitHub
- [ ] Code pushed to GitHub
- [ ] README.md added
- [ ] Repository is public
- [ ] Screenshots folder created (optional but recommended)

### Documentation
- [ ] Personal information filled in Word doc
- [ ] All 7 screenshots inserted
- [ ] GitHub URL added
- [ ] Document reviewed for completeness

### Testing
- [ ] Login works with credentials (admin/admin123)
- [ ] Registration validation works
- [ ] Forgot password flow complete
- [ ] Reset password flow complete
- [ ] Landing page shows username
- [ ] Logout returns to login
- [ ] All navigation flows tested

---

## 🐛 Common Issues & Solutions

### Issue 1: Gradle Sync Failed
**Solution:**
```
File → Invalidate Caches → Invalidate and Restart
```

### Issue 2: Activity Not Found
**Solution:**
- Check AndroidManifest.xml has all activities declared
- Verify package name matches in all files

### Issue 3: Layout Not Found
**Solution:**
- Ensure XML files are in `res/layout/` folder
- File names must match exactly (case-sensitive)
- Clean and rebuild project

### Issue 4: Import Errors
**Solution:**
- Check all imports at top of Java files
- Ensure Material library is in build.gradle
- Sync Gradle again

### Issue 5: App Crashes on Navigation
**Solution:**
- Check Intent syntax
- Verify activity names in Manifest
- Check Logcat for error messages

---

## 📚 Resources

- **Android Documentation**: https://developer.android.com/docs
- **Material Design**: https://material.io/develop/android
- **Intents Guide**: https://developer.android.com/guide/components/intents-filters
- **GitHub Guide**: https://docs.github.com/en/get-started

---

## 🎓 Learning Objectives Achieved

By completing this assignment, you will have:

✅ Created multiple Android activities  
✅ Implemented Intent-based navigation  
✅ Used Material Design components  
✅ Implemented form validation  
✅ Managed activity lifecycle  
✅ Used Git and GitHub for version control  
✅ Created professional documentation  

---

## 💡 Tips for Success

1. **Test Frequently** - Run app after each major change
2. **Commit Often** - Save your work to GitHub regularly
3. **Read Error Messages** - Logcat provides helpful information
4. **Follow Naming Conventions** - Use camelCase for variables, PascalCase for classes
5. **Comment Your Code** - Explain complex logic
6. **Ask for Help** - Use Stack Overflow, classmates, or instructor

---

## 📞 Need Help?

If you encounter issues:

1. Check this guide first
2. Search error message on Stack Overflow
3. Check Android official documentation
4. Ask classmates or instructor
5. Review provided code files for reference

---

**Good Luck! 🚀**

You've got this! Take it step by step, test thoroughly, and you'll complete the assignment successfully.
