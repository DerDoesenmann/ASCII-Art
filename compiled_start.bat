@REM @echo off 
@REM :: java -cp ".;jansi-4.7.1.jar" Driver.java mars.jpg
@REM java --enable-native-access=ALL-UNNAMED -cp ".;lib\jansi-4.7.1.jar" Driver.java mars.jpg
@REM pause

@echo off
cd /d "%~dp0"
if not exist bin mkdir bin

echo Compiling...

(for /r src %%f in (*.java) do @echo %%f) > sources.txt

javac -cp "lib\jansi-4.7.1.jar" -d bin @sources.txt

if errorlevel 1 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Starting...
java --enable-native-access=ALL-UNNAMED -cp "bin;lib\jansi-4.7.1.jar" core.Driver "img\makko.jpg" jansi mixed
pause