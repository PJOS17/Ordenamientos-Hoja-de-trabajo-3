@echo off
echo Setting JAVA_HOME to C:\Program Files\Eclipse Adoptium\jdk-17.0.17.10-hotspot
set "JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.0.17.10-hotspot"
set "PATH=%JAVA_HOME%\bin;%PATH%"

echo Compiling...
call build.bat compile
if %ERRORLEVEL% NEQ 0 (
    echo Compilation failed!
    pause
    exit /b %ERRORLEVEL%
)

echo Running Tests...
call build.bat test
if %ERRORLEVEL% NEQ 0 (
    echo Tests failed!
    pause
    exit /b %ERRORLEVEL%
)

echo Running Profiler...
call build.bat run
pause
