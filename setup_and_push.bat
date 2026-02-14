@echo off
echo ==========================================
echo Configurando y subiendo a GitHub...
echo ==========================================

REM Inicializar si no existe
if not exist .git (
    echo Inicializando repositorio git...
    git init
) else (
    echo Repositorio ya inicializado.
)

REM Renombrar rama a main
git branch -M main

REM Configurar remoto
echo Configurando remoto...
git remote remove origin >nul 2>&1
git remote add origin https://github.com/PJOS17/Ordenamientos-Hoja-de-trabajo-3.git

REM Agregar archivos
echo Agregando archivos...
git add .

REM Commit
echo Creando commit...
git commit -m "Commit inicial o actualizacion automatica"

REM Push
echo Subiendo a GitHub...
git push -u origin main

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ==========================================
    echo ERROR: La subida fallo.
    echo Por favor verifica:
    echo 1. Tu conexion a internet.
    echo 2. Que tienes permisos en el repositorio.
    echo 3. Que el repositorio remoto existe.
    echo ==========================================
    pause
    exit /b %ERRORLEVEL%
)

echo.
echo ==========================================
echo EXITO! Proyecto subido correctamente.
echo ==========================================
pause
