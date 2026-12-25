@echo off 
:: java -cp ".;jansi-4.7.1.jar" Driver.java mars.jpg
java --enable-native-access=ALL-UNNAMED -cp ".;lib\jansi-4.7.1.jar" Driver.java mars.jpg
pause
