@echo off
echo Setting JAVA_HOME to C:\Program Files\Eclipse Adoptium\jdk-17.0.17.10-hotspot
set "JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.0.17.10-hotspot"
set "PATH=%JAVA_HOME%\bin;%PATH%"

echo ==========================================
echo 1. Compilando el proyecto...
echo ==========================================
call build.bat compile
if %ERRORLEVEL% NEQ 0 (
    echo Error en la compilacion.
    pause
    exit /b %ERRORLEVEL%
)

echo ==========================================
echo 2. Ejecutando Pruebas Unitarias...
echo ==========================================
call build.bat test
if %ERRORLEVEL% NEQ 0 (
    echo Las pruebas fallaron.
    pause
    exit /b %ERRORLEVEL%
)

echo ==========================================
echo 3. Ejecutando Profiler y Exportando CSV...
echo ==========================================
echo Generando archivo 'resultados.csv'...
call build.bat run > resultados.csv
if %ERRORLEVEL% NEQ 0 (
    echo Error al ejecutar el programa.
    pause
    exit /b %ERRORLEVEL%
)

echo.
echo ==========================================
echo EXITO!
echo El archivo 'resultados.csv' ha sido creado.
echo Puede abrirlo en Excel para generar sus graficas.
echo ==========================================
pause
