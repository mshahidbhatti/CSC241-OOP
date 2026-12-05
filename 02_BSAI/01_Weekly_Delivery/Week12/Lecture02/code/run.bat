set "PATH_TO_FX=C:\JavaFX\lib"
javac --module-path "%PATH_TO_FX%" --add-modules javafx.controls GUI01.java
java --module-path "%PATH_TO_FX%" --add-modules javafx.controls --enable-native-access=javafx.graphics GUI01