@echo off
setlocal
set SRC=src\main\java
set OUT=out\traffic
if not exist %OUT% mkdir %OUT%

rem Compile
javac -d %OUT% -cp %OUT% %SRC%\org\example\patterns\traffic\**\*.java %SRC%\org\example\patterns\traffic\*.java 2>nul
if errorlevel 1 (
  for /r %SRC% %%f in (*.java) do (
    javac -d %OUT% %%f
    if errorlevel 1 goto :fail
  )
)

rem Run
java -cp %OUT% org.example.patterns.traffic.TrafficDemo
goto :eof

:fail
echo Compile failed
exit /b 1

