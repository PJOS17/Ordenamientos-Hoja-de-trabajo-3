@echo off
echo ==========================================
echo Subiendo cambios a GitHub...
echo ==========================================

echo 1. Verificando estado...
git status

echo.
echo 2. Subiendo cambios...
git push

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo OCURRIO UN ERROR AL SUBIR.
    echo Posibles causas:
    echo  - No tienes internet.
    echo  - No has configurado tus credenciales de GitHub.
    echo  - El repositorio remoto no esta configurado correctamente.
    echo.
    echo Intenta ejecutar 'git push' manualmente para ver mas detalles.
    pause
    exit /b %ERRORLEVEL%
)

echo.
echo ==========================================
echo EXITO! Cambios subidos correctamente.
echo ==========================================
pause
