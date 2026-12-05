@echo off
setlocal EnableExtensions EnableDelayedExpansion
if "%~1"=="" goto :usage
set "mode=%~2"
if not defined mode set "mode=all"
if /I not "%mode%"=="all" if /I not "%mode%"=="constructors" if /I not "%mode%"=="methods" goto :usage
if not defined PATH_TO_FX (
    echo ERROR: PATH_TO_FX is not set.
    exit /b 1
)
if not exist "%PATH_TO_FX%\*.jar" (
    echo ERROR: No JAR files found in "%PATH_TO_FX%".
    exit /b 1
)
set "target=%~1"
for %%N in ("!target:.=\!") do set "simple=%%~nxN"
set "found="
set "failed="
for %%J in ("%PATH_TO_FX%\*.jar") do (
    for /f "delims=" %%C in ('jar tf "%%~fJ" ^| findstr /B /L /C:"javafx/" ^| findstr /I /L /E /C:"/%simple%.class"') do (
        set "name=%%C"
        set "name=!name:/=.!"
        set "name=!name:~0,-6!"
        if /I "!target!"=="!simple!" (
            call :show "%%~nJ" "!name!"
        ) else if /I "!target!"=="!name!" (
            call :show "%%~nJ" "!name!"
        )
    )
)
if not defined found (
    echo Class not found: %~1
    exit /b 1
)
if defined failed exit /b 1
exit /b 0

:show
set "found=1"
set "out=%TEMP%\methodsfx_%RANDOM%_%RANDOM%.txt"
javap --module-path "%PATH_TO_FX%" --module "%~1" -public "%~2" > "%out%"
if errorlevel 1 (
    set "failed=1"
    del "%out%" 2>nul
    exit /b 1
)
echo ============================================================
echo Class:  %~2
echo Module: %~1
echo ============================================================
findstr /B /L /C:"public " /C:"class " /C:"interface " "%out%"
if /I not "%mode%"=="methods" (
    echo.
    echo --- PUBLIC CONSTRUCTORS ---
    findstr /L /C:"%~2(" "%out%"
    if errorlevel 1 echo   No public constructors declared.
)
if /I not "%mode%"=="constructors" (
    echo.
    echo --- PUBLIC METHODS DECLARED IN THIS CLASS ---
    findstr /L /C:"(" "%out%" | findstr /V /L /C:"%~2("
    if errorlevel 1 echo   No public methods declared.
)
echo.
del "%out%" 2>nul
exit /b 0

:usage
echo Usage: methodsfx ClassName [all ^| constructors ^| methods]
echo Example: methodsfx GridPane
echo Example: methodsfx TextField constructors
echo Example: methodsfx Button methods
exit /b 1
