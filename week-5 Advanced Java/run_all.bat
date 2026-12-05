@echo off
title Week 5 Java Assignment Runner
:menu
cls
echo ====================================================
echo          WEEK 5: ADVANCED JAVA ASSIGNMENT
echo ====================================================
echo 1. Compile All Tasks
echo 2. Run Task 1 (Packages - studentmanagement.Student)
echo 3. Run Task 2 (Interface - Payment System)
echo 4. Run Task 3 (Abstract Classes - Shape Calculator)
echo 5. Run Task 4 (File Handling - Student Records)
echo 6. Run Task 5 (Multithreading Basics)
echo 7. Exit
echo ====================================================
set /p choice="Choose an option [1-7]: "

if "%choice%"=="1" goto compile
if "%choice%"=="2" goto run1
if "%choice%"=="3" goto run2
if "%choice%"=="4" goto run3
if "%choice%"=="5" goto run4
if "%choice%"=="6" goto run5
if "%choice%"=="7" exit

:compile
cls
echo Compiling all Week 5 tasks...
javac studentmanagement\Student.java Task1.java Task2.java Task3.java Task4.java Task5.java
if %errorlevel% equ 0 (
    echo [SUCCESS] All Week 5 tasks compiled with 0 errors!
) else (
    echo [ERROR] Compilation failed. Please inspect error messages above.
)
pause
goto menu

:run1
cls
java Task1
echo.
pause
goto menu

:run2
cls
java Task2
echo.
pause
goto menu

:run3
cls
java Task3
echo.
pause
goto menu

:run4
cls
java Task4
echo.
pause
goto menu

:run5
cls
java Task5
echo.
pause
goto menu
