@echo off
REM --- Run your migration generator JAR ---
java -jar GenerateMigration.jar %*

REM --- Fix any invalid file names containing ":" by replacing them with "-" ---
for /r "src\main\resources\db\changelog\public\modules" %%f in (*:*.sql) do (
  set "old=%%~f"
  setlocal enabledelayedexpansion
  set "new=!old::=-!"
  ren "%%f" "!new!"
  endlocal
)

echo ✅ Migration file name fixed!
pause
