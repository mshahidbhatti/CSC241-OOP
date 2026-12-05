@echo off
setlocal
cd /d "%~dp0" || exit /b 1
set "JDK_BIN=C:\Program Files\BellSoft\LibericaJDK-25-Full\bin"
set "MAIN=GUI04"
if not "%~1"=="" set "MAIN=%~n1"

if not exist "%MAIN%.java" (
    echo Source file "%MAIN%.java" is missing from this folder.
    exit /b 1
)
"%JDK_BIN%\javac.exe" -cp . --add-modules javafx.controls "%MAIN%.java"
if errorlevel 1 exit /b 1
"%JDK_BIN%\java.exe" --add-modules javafx.controls --enable-native-access=javafx.graphics -cp . "%MAIN%"
exit /b %errorlevel%