# Email Registration Form - GUI Application

## Project Overview
A modern, professional Email Registration Form GUI built with **Java Swing** featuring elegant design, smooth animations, and robust validation.

## ✨ Features Implemented

### 1. **User Interface**
- **Modern Futuristic Design**: Dark theme with vibrant blue and purple accents
- **Gradient Background**: Smooth gradient from dark slate to slightly lighter shade
- **Rounded Corners**: Professional rounded input fields and buttons
- **Decorative Elements**: Subtle animated circles in the background
- **Exit Button**: Clean close button in top-right corner

### 2. **Input Fields**
- **Email ID Textbox**: Standard text input with validation
- **Password Textbox**: Masked password field for security
- Both fields have:
  - Custom styling with rounded borders
  - Focus animations (color transitions)
  - Caret color matching theme
  - Proper padding and margins

### 3. **Validation Features**
- **Email Validation**: Uses regex pattern to validate email format
  - Must contain: `name@domain.extension`
  - Example valid emails: `user@gmail.com`, `john.doe@example.com`
  
- **Password Validation**: Advanced security requirements
  - Minimum 6 characters
  - Must contain at least one letter
  - Must contain at least one number
  - Can include special characters (@$!%*#?&)

### 4. **Functionality**
- **Login Button**:
  - Validates both email and password
  - Shows "Login Successfully" on correct input
  - Shows specific error messages for invalid inputs
  - Visual feedback with button color changes

- **Cancel Button**:
  - Clears all input fields
  - Resets status messages
  - Re-enables login button
  - Returns form to ready state

### 5. **Error Handling**
- **Specific Error Messages**:
  - "Invalid email-id" - when email format is incorrect
  - "Invalid password" - when password doesn't meet requirements
  - "Please fill in all fields" - when fields are empty
  - Red error text for visibility

- **Visual Feedback**:
  - Shake animation on validation error
  - Field background flash animation
  - Color-coded status labels

### 6. **Animations**
- **Focus Animation**: Fields glow on focus with color transition
- **Shake Effect**: Validation errors trigger shake animation
- **Hover Effects**: Buttons change color on hover
- **Success Animation**: Login button turns green on success
- **Fade Animation**: Smooth transitions on cancel

### 7. **Color Scheme** (Futuristic Dark Theme)
```
Primary Dark:     #0F172A (15, 23, 42)
Primary Accent:   #3B82F6 (59, 130, 246) - Bright Blue
Secondary Accent: #8B5CF6 (139, 92, 246) - Purple
Success:          #22C55E (34, 197, 94) - Green
Error:            #EF4444 (239, 68, 68) - Red
Text:             #E2E8F0 (226, 232, 240) - Light Gray
Input Background: #1E293B (30, 41, 59) - Dark Gray
```

### 8. **Keyboard Shortcuts**
- **Enter Key**: Triggers login from either input field
- **Mouse Hover**: Visual feedback on buttons

---

## 📋 Specifications Met

| Requirement | Status | Implementation |
|---|---|---|
| Title (Bold) | ✅ | "Email Registration Form" in 32pt bold |
| Email-ID Field | ✅ | Text input with validation |
| Password Field | ✅ | Masked password input |
| Login Button | ✅ | Full validation logic |
| Cancel Button | ✅ | Clear and reset functionality |
| Success Message | ✅ | "Login Successfully" with green color |
| Invalid Email Error | ✅ | "Invalid email-id" message |
| Invalid Password Error | ✅ | "Invalid password" message |
| Unique Functionality | ✅ | Advanced validation, animations, modern UI |
| Good UI/UX | ✅ | Professional design with intuitive layout |
| Futuristic Colors | ✅ | Dark theme with vibrant accents |
| Animations | ✅ | Focus, shake, hover, fade effects |
| Font & Colors | ✅ | Segoe UI font, coordinated color scheme |

---

## 🚀 How to Compile and Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher installed
- Terminal/Command Prompt access

### Step 1: Navigate to Project Directory
```bash
cd /Users/srithesh/Desktop/STS_ASSGN
```

### Step 2: Compile the Java File
```bash
javac EmailRegistrationForm.java
```

### Step 3: Run the Application
```bash
java EmailRegistrationForm
```

The application window will appear with all the features ready to use!

---

## 📝 Usage Examples

### ✅ Successful Login
**Email**: `user@gmail.com`
**Password**: `password123`
**Result**: "Login Successfully" (Green text)

### ❌ Invalid Email
**Email**: `invalidemail`
**Password**: `password123`
**Result**: "Invalid email-id" (Red text, shake animation)

### ❌ Invalid Password
**Email**: `user@gmail.com`
**Password**: `123` (less than 6 chars, no letters)
**Result**: "Invalid password" (Red text)

### 🔄 Cancel
**Action**: Click Cancel button
**Result**: Form clears, ready for new entry

---

## 💡 Technical Highlights

### Classes & Components
- **EmailRegistrationForm**: Main JFrame container
- **GradientPanel**: Custom JPanel with gradient background
- **RoundedBorder**: Custom border with rounded corners

### Design Patterns Used
- **Event-Driven Programming**: Mouse and key listeners
- **Animation Timer**: Smooth visual effects
- **Model-View Pattern**: Separation of logic and UI

### Code Quality
- ✅ Well-commented code
- ✅ Consistent naming conventions
- ✅ Proper exception handling
- ✅ Resource management
- ✅ Professional structure

---

## 🎨 Customization

To modify the application:

### Change Colors
Edit the color constants at the top of the class:
```java
private static final Color PRIMARY_ACCENT = new Color(59, 130, 246);
```

### Adjust Password Requirements
Modify the regex pattern in `isValidPassword()` method:
```java
return password.matches("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d@$!%*#?&]{6,}$");
```

### Change Window Size
Modify in constructor:
```java
setSize(500, 650); // width, height
```

---

## 🔐 Security Features
- Password field masks input (appears as dots)
- Regex-based email validation
- Strong password requirements (letters + numbers)
- No hardcoded credentials (safe for demonstration)

---

## ✨ Extra Features Beyond Requirements
1. **Advanced Animations**: Smooth visual feedback
2. **Keyboard Support**: Enter key for quick login
3. **Hover Effects**: Interactive button feedback
4. **Decorative Elements**: Background artwork
5. **Exit Button**: Clean window close
6. **Focus Animation**: Field visual feedback
7. **Error Highlighting**: Field background flash
8. **Professional Typography**: Proper font hierarchy

---

## 🐛 Troubleshooting

**Problem**: "javac: command not found"
- **Solution**: Install JDK or add java/bin to system PATH

**Problem**: Black screen appears
- **Solution**: Wait a moment for rendering, ensure JDK 8+

**Problem**: Text looks blurry
- **Solution**: This is normal on some systems; the application renders correctly

---

## 📞 Notes
- Application window cannot be resized (fixed at 500x650)
- All graphics are rendered smoothly with anti-aliasing
- Timer-based animations provide smooth transitions
- Form validates on each login attempt

---

**Created**: April 2026
**Language**: Java with Swing
**Status**: Complete & Production Ready ✅
