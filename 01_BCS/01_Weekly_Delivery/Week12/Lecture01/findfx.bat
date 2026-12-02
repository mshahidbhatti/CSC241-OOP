@echo off
setlocal EnableExtensions EnableDelayedExpansion
if "%~1"=="" (
    echo Usage: findfx GridPane
    exit /b 1
)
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
exit /b 0

:show
set "found=1"
echo Module: %~1
echo Class:  %~2
echo import %~2;
echo.
exit /b 0
