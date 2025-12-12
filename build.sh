#!/bin/bash

# Car Rental System Build Script
# This script compiles and runs the Car Rental Management System

# Colors for output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

echo -e "${BLUE}Car Rental Management System - Build & Run${NC}"
echo "=============================================="

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "Error: Java is not installed. Please install Java 11 or higher."
    exit 1
fi

# Check Java version
JAVA_VERSION=$(java -version 2>&1 | head -n 1 | cut -d'"' -f2)
echo -e "${GREEN}Found Java Version: $JAVA_VERSION${NC}"

# Create directories
echo "Creating output directories..."
mkdir -p out
mkdir -p lib

# Download SQLite JDBC driver if not present
if [ ! -f "lib/sqlite-jdbc-3.41.2.2.jar" ]; then
    echo "Downloading SQLite JDBC driver..."
    wget -q https://github.com/xerial/sqlite-jdbc/releases/download/3.41.2.2/sqlite-jdbc-3.41.2.2.jar -O lib/sqlite-jdbc-3.41.2.2.jar
fi

# Compile the project
echo "Compiling project..."
javac -d out \
    -cp "lib/*" \
    src/main/java/com/carental/*.java \
    src/main/java/com/carental/database/*.java \
    src/main/java/com/carental/models/*.java \
    src/main/java/com/carental/dao/*.java \
    src/main/java/com/carental/ui/*.java \
    src/main/java/com/carental/config/*.java

if [ $? -eq 0 ]; then
    echo -e "${GREEN}Compilation successful!${NC}"
else
    echo "Compilation failed!"
    exit 1
fi

# Run the application
echo "Starting Car Rental Management System..."
java -cp "out:lib/*" com.carental.Main
