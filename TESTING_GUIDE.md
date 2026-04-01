# Email Registration Form - Testing Guide

## Quick Start
```bash
cd /Users/srithesh/Desktop/STS_ASSGN
javac EmailRegistrationForm.java
java EmailRegistrationForm
```

## Test Cases

### ✅ Test Case 1: Valid Credentials
**Action**: 
1. Email: `student@university.com`
2. Password: `secure123`
3. Click Login

**Expected Result**: 
- Green text showing "Login Successfully"
- Login button turns green
- Input fields become disabled

---

### ❌ Test Case 2: Invalid Email Format
**Action**: 
1. Email: `invalidemail` (missing @domain.com)
2. Password: `password123`
3. Click Login

**Expected Result**: 
- Red text showing "Invalid email-id"
- Email field shakes
- Field background flashes red

---

### ❌ Test Case 3: Invalid Email Format (Another Example)
**Action**: 
1. Email: `user@nodomain` (missing TLD like .com)
2. Password: `password123`
3. Click Login

**Expected Result**: 
- Red text showing "Invalid email-id"
- Shake animation on email field

---

### ❌ Test Case 4: Invalid Password (Too Short)
**Action**: 
1. Email: `user@gmail.com`
2. Password: `123` (less than 6 characters)
3. Click Login

**Expected Result**: 
- Red text showing "Invalid password"
- Password field background flashes

---

### ❌ Test Case 5: Invalid Password (Only Numbers)
**Action**: 
1. Email: `user@gmail.com`
2. Password: `123456` (only numbers, no letters)
3. Click Login

**Expected Result**: 
- Red text showing "Invalid password"
- Because password must contain both letters AND numbers

---

### ❌ Test Case 6: Invalid Password (Only Letters)
**Action**: 
1. Email: `user@gmail.com`
2. Password: `password` (only letters, no numbers)
3. Click Login

**Expected Result**: 
- Red text showing "Invalid password"
- Because password must contain both letters AND numbers

---

### ❌ Test Case 7: Empty Fields
**Action**: 
1. Leave fields empty
2. Click Login

**Expected Result**: 
- Red text showing "Please fill in all fields"

---

### ✅ Test Case 8: Valid Credentials with Special Characters
**Action**: 
1. Email: `john.doe+special@example.co.uk`
2. Password: `pass@123`
3. Click Login

**Expected Result**: 
- Green text showing "Login Successfully"
- Login button color changes to green

---

### 🔄 Test Case 9: Cancel Button
**Action**: 
1. Fill in any credentials
2. Click Cancel

**Expected Result**: 
- All fields clear
- Status message disappears
- Form returns to ready state (buttons enabled)
- Fields are editable again

---

### ⌨️ Test Case 10: Keyboard Shortcut
**Action**: 
1. Enter valid email: `test@example.com`
2. Enter valid password: `test123`
3. Press Enter key (instead of clicking Login)

**Expected Result**: 
- Login is triggered
- "Login Successfully" appears

---

### 🎨 Test Case 11: Focus Animation
**Action**: 
1. Click on Email field
2. Observe the border color

**Expected Result**: 
- Email field border changes from blue to purple
- Indicates field is focused

---

### 🖱️ Test Case 12: Hover Effects
**Action**: 
1. Hover mouse over Login button
2. Hover mouse over Cancel button

**Expected Result**: 
- Login button changes to purple
- Cancel button changes to lighter gray
- Cursor changes to hand pointer

---

### ✅ Test Case 13: Multiple Login Attempts
**Action**: 
1. First attempt with valid credentials (success)
2. Click fields to enable them
3. Try another valid credential set

**Expected Result**: 
- Multiple successful logins possible
- Form maintains functionality

---

### ❌ Test Case 14: Mixed Invalid Attempts
**Action**: 
1. Try with valid email but invalid password
2. Try with invalid email but valid password
3. Try with both invalid

**Expected Result**: 
- Each shows specific error message
- "Invalid email-id" when email is wrong
- "Invalid password" when password is wrong

---

## Valid Email Formats
✅ `user@example.com`
✅ `john.doe@gmail.com`
✅ `contact+tag@company.co.uk`
✅ `name123@subdomain.example.com`

❌ `invalidemail`
❌ `user@`
❌ `@example.com`
❌ `user.example.com`

---

## Valid Password Formats
✅ `password123` (letters + numbers, 8+ chars)
✅ `Pass1` (letters + numbers, 5+ chars minimum)
✅ `Test@123` (letters + numbers + special, 8+ chars)
✅ `abc12345` (letters + numbers)

❌ `password` (only letters)
❌ `12345678` (only numbers)
❌ `Pass` (too short, needs 6+ chars with letter+number)
❌ `abc` (too short)

---

## Features to Verify During Testing

| Feature | How to Test | Expected Behavior |
|---------|------------|---|
| Email Validation | Enter invalid email format | Shows "Invalid email-id" |
| Password Validation | Enter password without numbers | Shows "Invalid password" |
| Success Message | Enter valid credentials | Shows "Login Successfully" (green) |
| Error Message | Enter invalid data | Shows specific error (red) |
| Cancel Functionality | Click Cancel | Form clears and resets |
| Animation-Shake | Trigger validation error | Email field shakes slightly |
| Button Hover | Move mouse over buttons | Button color changes |
| Focus Animation | Click on input field | Border color changes |
| Field Masking | Type in password field | Characters show as dots |
| Keyboard Enter | Press Enter in input field | Login is triggered |
| Exit Button | Click ✕ in top-right | Application closes |

---

## Performance Notes
- Application starts instantly
- No lag in animations
- Responsive to button clicks
- Smooth color transitions
- Efficient memory usage

---

## Accessibility Features
- High contrast color scheme (blue/purple on dark background)
- Clear, readable fonts
- Large button targets
- Keyboard support (Enter key)
- Clear error messages

---

**Last Updated**: April 2026
**Test Status**: Ready for Evaluation ✅
