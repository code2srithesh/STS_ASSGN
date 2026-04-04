# Email Registration Form - GUI Application

## Project Overview
This project is a modern, professional Email Registration Form GUI.
It is built with **Java Swing** for a native desktop experience.
The application features elegant design, smooth animations, and robust validation.
It provides a secure and user-friendly way to register with email and password.

## ✨ Features Implemented

### 1. **User Interface**
- **Modern Futuristic Design**: Dark theme with vibrant colors.
  - Features blue and purple accents for a contemporary look.
- **Gradient Background**: Smooth gradient from dark slate to lighter shade.
- **Rounded Corners**: Professional rounded input fields and buttons.
- **Decorative Elements**: Subtle animated circles in the background.
- **Exit Button**: Clean close button in the top-right corner.

### 2. **Input Fields**
- **Email ID Textbox**: Standard text input with built-in validation.
- **Password Textbox**: Masked password field for enhanced security.

Both fields include:
- Custom styling with rounded borders
- Focus animations with smooth color transitions
- Caret color that matches the theme
- Proper padding and margins for clean layout

### 3. **Validation Features**
- **Email Validation**: Uses regex pattern to validate email format.
  - Must contain format: `name@domain.extension`
  - Valid examples: `user@gmail.com`, `john.doe@example.com`
  
- **Password Validation**: Advanced security requirements enforced.
  - Minimum length: 6 characters
  - Must contain: at least one letter
  - Must contain: at least one number
  - Optional: special characters (@$!%*#?&)

### 4. **Functionality**
- **Login Button**:
  - Validates both email and password before processing
  - Shows "Login Successfully" message for correct input
  - Shows specific error messages for invalid inputs
  - Provides visual feedback with button color changes

- **Cancel Button**:
  - Clears all input fields completely
  - Resets status messages
  - Re-enables the login button
  - Returns form to ready state for fresh entry

### 5. **Error Handling**
- **Specific Error Messages**:
  - "Invalid email-id" — when email format is incorrect
  - "Invalid password" — when password doesn't meet security requirements
  - "Please fill in all fields" — when any field is empty
  - All error text is displayed in red for visibility

- **Visual Feedback**:
  - Shake animation is triggered on validation error
  - Field background flashes to draw attention
  - Color-coded status labels for quick understanding

### 6. **Animations**
- **Focus Animation**: Fields glow on focus with smooth color transition.
- **Shake Effect**: Validation errors trigger a shake animation.
- **Hover Effects**: Buttons change color when you hover over them.
- **Success Animation**: Login button turns green on successful login.
- **Fade Animation**: Smooth transitions occur when cancel is clicked.

### 7. **Color Scheme** (Futuristic Dark Theme)
The application uses a carefully selected color palette:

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
- **Enter Key**: Triggers login action from either input field.
- **Mouse Hover**: Visual feedback is provided on buttons.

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
- Java Development Kit (JDK) 8 or higher is required.
- Terminal or Command Prompt access is necessary.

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

The application window will appear with all features ready to use!

---

## 📝 Usage Examples

### ✅ Successful Login
- **Email**: `user@gmail.com`
- **Password**: `password123`
- **Result**: "Login Successfully" (Green text)

### ❌ Invalid Email
- **Email**: `invalidemail`
- **Password**: `password123`
- **Result**: "Invalid email-id" (Red text with shake animation)

### ❌ Invalid Password
- **Email**: `user@gmail.com`
- **Password**: `123` (less than 6 characters, no letters)
- **Result**: "Invalid password" (Red text)

### 🔄 Cancel
- **Action**: Click the Cancel button
- **Result**: Form clears and is ready for new entry

---

## 💡 Technical Highlights

### Classes & Components
- **EmailRegistrationForm**: Main JFrame container for the application.
- **GradientPanel**: Custom JPanel with gradient background rendering.
- **RoundedBorder**: Custom border with rounded corners for fields.

### Design Patterns Used
- **Event-Driven Programming**: Mouse and key listeners for user interaction.
- **Animation Timer**: Smooth visual effects and transitions.
- **Model-View Pattern**: Separation of logic and UI components.

### Code Quality
- ✅ Well-commented code for easy understanding
- ✅ Consistent naming conventions throughout
- ✅ Proper exception handling for robustness
- ✅ Efficient resource management
- ✅ Professional code structure and organization

---

## 🎨 Customization

You can modify the application by making these changes:

### Change Colors
Edit the color constants at the top of the class:
```java
private static final Color PRIMARY_ACCENT = new Color(59, 130, 246);
```

### Adjust Password Requirements
Modify the regex pattern in the `isValidPassword()` method:
```java
return password.matches("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d@$!%*#?&]{6,}$");
```

### Change Window Size
Modify the window dimensions in the constructor:
```java
setSize(500, 650); // width, height
```

---

## 🔐 Security Features
- Password field masks input (displays as dots for privacy).
- Regex-based email validation ensures correct format.
- Strong password requirements ensure better security.
- Minimum of letters and numbers are enforced.
- No hardcoded credentials stored (safe for demonstration).

---

## ✨ Extra Features Beyond Requirements
1. **Advanced Animations**: Smooth visual feedback throughout the application.
2. **Keyboard Support**: Enter key enables quick login without using mouse.
3. **Hover Effects**: Interactive button feedback for better user experience.
4. **Decorative Elements**: Background artwork adds to visual appeal.
5. **Exit Button**: Clean window close button in the corner.
6. **Focus Animation**: Field visual feedback when clicked.
7. **Error Highlighting**: Field background flash on validation errors.
8. **Professional Typography**: Proper font hierarchy for readability.

---

## 🐛 Troubleshooting

**Problem**: "javac: command not found"
- Install JDK on your system.
- Add the java/bin directory to your system PATH.

**Problem**: Black screen appears
- Wait a moment for the application to render.
- Ensure you have JDK 8 or higher installed.

**Problem**: Text looks blurry
- This is normal on some systems.
- The application renders correctly despite the appearance.

---

## 📞 Notes
- The application window is fixed at 500x650 and cannot be resized.
- All graphics are rendered smoothly with anti-aliasing enabled.
- Timer-based animations provide smooth transitions throughout.
- Form validates on each login attempt for security.

---

**Created**: April 2026
**Language**: Java with Swing
**Status**: Complete & Production Ready ✅
