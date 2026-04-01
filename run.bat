@echo off
REM Email Registration Form - Build and Run Script (Windows)
REM Simple script to compile and run the Java application

echo ================================
echo Email Registration Form
echo Build ^& Run Script (Windows)
echo ================================
echo.

REM Check if Java is installed
where java >nul 2>nul
if %errorlevel% neq 0 (
    echo Error: Java is not installed or not in PATH
    echo Please install Java JDK 8 or higher
    pause
    exit /b 1
)

REM Check if javac is installed
where javac >nul 2>nul
if %errorlevel% neq 0 (
    echo Error: Java Compiler (javac) is not found
    echo Please install Java JDK 8 or higher
    pause
    exit /b 1
)

REM Display Java version
echo Java found:
java -version 2>&1
echo.

REM Compile the Java file
echo Compiling EmailRegistrationForm.java...
javac EmailRegistrationForm.java

if %errorlevel% equ 0 (
    echo Compilation successful!
    echo.
    echo Starting Email Registration Form...
    echo.
    
    REM Run the application
    java EmailRegistrationForm
) else (
    echo Compilation failed!
    echo Please check the Java file for errors
    pause
    exit /b 1
)

pause
