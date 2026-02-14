## Opción 1: Ejecución Automática (Recomendada)
Esta opción compila, prueba y ejecuta el profiler automáticamente, generando el archivo `resultados.csv`.

1.  **Abra una terminal** en la carpeta del proyecto.
2.  Ejecute el siguiente comando:
    ```cmd
    run_and_export.bat
    ```
3.  Al finalizar, busque el archivo `resultados.csv` en la carpeta y ábralo con Excel.


- **Ejecutar pruebas unitarias:**
  ```cmd
  mvn test
  ```
- **Compilar:**
  ```cmd
  mvn compile
  ```
- **Ejecutar Main:**
  ```cmd
  mvn exec:java -Dexec.mainClass="com.template.Main"
  ```