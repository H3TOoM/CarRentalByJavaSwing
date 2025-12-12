@echo off
REM Car Rental System Build & Run Script for Windows

echo.
echo Car Rental Management System - Build ^& Run
echo ===============================================
echo.

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo Error: Java is not installed. Please install Java 11 or higher.
    pause
    exit /b 1
)

echo Found Java Version:
java -version

REM Create directories
if not exist "out" mkdir out
if not exist "lib" mkdir lib

REM Download SQLite JDBC driver if not present
if not exist "lib\sqlite-jdbc-3.41.2.2.jar" (
    echo.
    echo Downloading SQLite JDBC driver...
    powershell -Command "(New-Object Net.WebClient).DownloadFile('https://github.com/xerial/sqlite-jdbc/releases/download/3.41.2.2/sqlite-jdbc-3.41.2.2.jar', 'lib/sqlite-jdbc-3.41.2.2.jar')"
)

REM Compile the project
echo.
echo Compiling project...
javac -d out ^
    -cp "lib\*" ^
    src\main\java\com\carental\*.java ^
    src\main\java\com\carental\database\*.java ^
    src\main\java\com\carental\models\*.java ^
    src\main\java\com\carental\dao\*.java ^
    src\main\java\com\carental\ui\*.java ^
    src\main\java\com\carental\config\*.java

if errorlevel 1 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo.
echo Compilation successful!
echo.
echo Starting Car Rental Management System...
echo.

REM Run the application
java -cp "out;lib\*" com.carental.Main

pause
