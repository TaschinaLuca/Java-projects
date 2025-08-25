@echo off
java --module-path "%cd%\javafx-sdk-17.0.16\lib" --add-modules javafx.controls,javafx.fxml -cp %cd%\bin App
pause