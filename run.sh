#!/bin/bash

# Email Registration Form - Build and Run Script
# Simple script to compile and run the Java application

echo "================================"
echo "Email Registration Form"
echo "Build & Run Script"
echo "================================"
echo ""

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "❌ Error: Java is not installed or not in PATH"
    echo "Please install Java JDK 8 or higher"
    exit 1
fi

# Check if javac is installed
if ! command -v javac &> /dev/null; then
    echo "❌ Error: Java Compiler (javac) is not found"
    echo "Please install Java JDK 8 or higher (JRE is not enough)"
    exit 1
fi

# Display Java version
echo "✅ Java found:"
java -version 2>&1 | head -1
echo ""

# Compile the Java file
echo "🔨 Compiling EmailRegistrationForm.java..."
javac EmailRegistrationForm.java

if [ $? -eq 0 ]; then
    echo "✅ Compilation successful!"
    echo ""
    echo "🚀 Starting Email Registration Form..."
    echo ""
    
    # Run the application
    java EmailRegistrationForm
else
    echo "❌ Compilation failed!"
    echo "Please check the Java file for errors"
    exit 1
fi
