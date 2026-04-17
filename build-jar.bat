@echo off
setlocal

cd /d "%~dp0"

if not exist "mvnw.cmd" (
  echo Error: mvnw.cmd was not found in %cd%
  echo Place this file in the Maven project root, where mvnw.cmd and pom.xml exist.
  exit /b 1
)

if not exist "pom.xml" (
  echo Error: pom.xml was not found in %cd%
  echo Place this file in the Maven project root, where mvnw.cmd and pom.xml exist.
  exit /b 1
)

call mvnw.cmd clean package
if errorlevel 1 exit /b %errorlevel%

echo.
echo Build finished. Generated JARs should be in:
echo %cd%\target

endlocal
