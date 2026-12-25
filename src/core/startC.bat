@echo off 
java --enable-native-access=ALL-UNNAMED -cp ".;lib\jansi-4.7.1.jar" Driver.java mars.jpg JANSI
pause
